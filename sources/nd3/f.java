package nd3;

import com.hilive.mediasdk.SdkInfo;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import com.tencent.mm.wallet_core.ui.r1;
import org.json.JSONObject;
import rf4.g0;
import wq4.pm4;
import wq4.qm4;

/* loaded from: classes4.dex */
public class f extends d1 {

    /* renamed from: d */
    public u0 f310283d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f310284e;

    /* renamed from: f */
    public String f310285f = "";

    /* renamed from: g */
    public int f310286g = -1;

    /* renamed from: h */
    public int f310287h = -1;

    /* renamed from: i */
    public String f310288i = "";

    /* renamed from: m */
    public final int f310289m;

    /* renamed from: n */
    public RealnameGuideHelper f310290n;

    /* renamed from: o */
    public String f310291o;

    /* renamed from: p */
    public String f310292p;

    /* renamed from: q */
    public String f310293q;

    /* renamed from: r */
    public String f310294r;

    /* renamed from: s */
    public String f310295s;

    public f(int i16, String str, String str2, String str3) {
        this.f310289m = 1;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pm4();
        lVar.f66575b = new qm4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/offlinepayconfirm";
        lVar.f66577d = SdkInfo.ErrCode.kErrCodeFormatUnSupport;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        r1.L(str3);
        lVar.f66581h = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f310284e = oVarA;
        pm4 pm4Var = (pm4) oVarA.f66620a.f66594a;
        pm4Var.f407498d = i16;
        pm4Var.f407499e = str;
        pm4Var.f407500f = str2;
        pm4Var.f407501g = g0.b();
        this.f310289m = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f310283d = u0Var;
        return dispatch(sVar, this.f310284e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return SdkInfo.ErrCode.kErrCodeFormatUnSupport;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        if (i17 != 0) {
            m2.e("MicroMsg.NetSceneOfflinePayConfirm", "Cmd : 609, errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        }
        qm4 qm4Var = (qm4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            try {
                if (qm4Var.f408392d != null) {
                    JSONObject jSONObject = new JSONObject(qm4Var.f408392d);
                    this.f310285f = jSONObject.optString(oa.b.TRANSACTION_ID);
                    this.f310286g = jSONObject.optInt("retcode");
                    jSONObject.optString("retmsg");
                    this.f310287h = jSONObject.optInt("wx_error_type");
                    this.f310288i = jSONObject.optString("wx_error_msg");
                    jSONObject.toString();
                    if (jSONObject.has("real_name_info")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("real_name_info");
                        this.f310291o = jSONObjectOptJSONObject.optString("guide_flag");
                        this.f310292p = jSONObjectOptJSONObject.optString("guide_wording");
                        this.f310293q = jSONObjectOptJSONObject.optString("left_button_wording");
                        this.f310294r = jSONObjectOptJSONObject.optString("right_button_wording");
                        this.f310295s = jSONObjectOptJSONObject.optString("upload_credit_url");
                        if ("1".equals(this.f310291o) || "2".equals(this.f310291o)) {
                            RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
                            this.f310290n = realnameGuideHelper;
                            realnameGuideHelper.d(this.f310291o, this.f310292p, this.f310293q, this.f310294r, this.f310295s, 0);
                        }
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.NetSceneOfflinePayConfirm", e16, "", new Object[0]);
                str = a3.f181960a.getString(R.string.kkk);
                i17 = 1000;
                i18 = 2;
            }
        }
        u0 u0Var = this.f310283d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
