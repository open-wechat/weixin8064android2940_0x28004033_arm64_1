package pf4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.e1;
import com.tencent.mm.wallet_core.model.z0;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tenpay.android.wechat.TenpayUtil;
import java.util.HashMap;
import org.json.JSONObject;
import rf4.h0;
import rf4.y0;
import wq4.nh5;
import wq4.x76;
import wq4.y76;

/* loaded from: classes10.dex */
public class g extends z0 {

    /* renamed from: d */
    public String f326930d;

    /* renamed from: e */
    public boolean f326931e;

    /* renamed from: f */
    public boolean f326932f;

    /* renamed from: g */
    public long f326933g;

    /* renamed from: h */
    public String f326934h;

    /* renamed from: i */
    public String f326935i;

    /* renamed from: m */
    public String f326936m;

    /* renamed from: n */
    public y0 f326937n;

    /* renamed from: o */
    public h0 f326938o;

    /* renamed from: p */
    public String f326939p;

    /* renamed from: q */
    public String f326940q;

    /* renamed from: r */
    public String f326941r;

    public g(String str, String str2, int i16) {
        HashMap map = new HashMap();
        map.put("flag", "1");
        map.put("true_name", str);
        map.put("identify_card", str2);
        map.put("cre_type", "1");
        map.put("realname_scene", i16 + "");
        m2.j("MicroMsg.NetSceneRealNameVerify", "realname_scene=%d", Integer.valueOf(i16));
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void configRequest(boolean z16, boolean z17) {
        com.tencent.mm.modelbase.o commReqResp = getCommReqResp();
        if (commReqResp == null) {
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new x76();
            lVar.f66575b = new y76();
            lVar.f66576c = "/cgi-bin/mmpay-bin/tenpay/realnameauthen";
            lVar.f66577d = 1616;
            lVar.f66578e = 185;
            lVar.f66579f = 1000000185;
            commReqResp = lVar.a();
            commReqResp.setIsUserCmd(true);
        }
        x76 x76Var = (x76) commReqResp.f66620a.f66594a;
        if (z17) {
            x76Var.f414077e = 1;
        }
        setCommReqResp(commReqResp);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.callback = u0Var;
        return dispatch(sVar, this.f200683rr, this);
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public String getEncryptUrl(String str) {
        return TenpayUtil.signWith3Des(str);
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public int getPayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public e1 getRetModel(com.tencent.mm.modelbase.o oVar) {
        y76 y76Var = (y76) oVar.f66621b.f66604a;
        e1 e1Var = new e1();
        int i16 = y76Var.f414985g;
        e1Var.f200533c = y76Var.f414984f;
        e1Var.f200532b = y76Var.f414983e;
        e1Var.f200531a = y76Var.f414982d;
        e1Var.f200535e = y76Var.f414987i;
        e1Var.f200534d = y76Var.f414986h;
        return e1Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1616;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        h0 h0Var;
        if (i16 == 0) {
            this.f326930d = jSONObject.optString("token");
            this.f326931e = jSONObject.optBoolean("is_need_bind");
            this.f326932f = jSONObject.optBoolean("is_need_face");
            jSONObject.optBoolean("is_need_Laund");
            jSONObject.optString("laundh5");
            this.f326933g = jSONObject.optLong(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            this.f326934h = jSONObject.optString("package", "");
            this.f326935i = jSONObject.optString("packagesign", "");
            this.f326936m = jSONObject.optString("addbankword");
            this.f326941r = this.f326930d;
            this.f326937n = y0.b(jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("under_age_mid_dialog");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                String strOptString2 = jSONObjectOptJSONObject.optString("wording");
                kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                String strOptString3 = jSONObjectOptJSONObject.optString("btn_cancel");
                kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
                String strOptString4 = jSONObjectOptJSONObject.optString("btn_confirm");
                kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
                h0Var = new h0(strOptString, strOptString2, strOptString3, strOptString4);
            } else {
                h0Var = null;
            }
            this.f326938o = h0Var;
            this.f326939p = jSONObject.optString("under_age_session_id");
            this.f326940q = jSONObject.optString("underage_msg_preview");
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public String parseErrDialogCancelBtnText(JSONObject jSONObject) {
        return jSONObject.optString("error_btn_cancel");
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public String parseErrDialogOkBtnText(JSONObject jSONObject) {
        return jSONObject.optString("error_btn_confirm");
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void putToReqText(com.tencent.mm.modelbase.o oVar, nh5 nh5Var) {
        ((x76) oVar.f66620a.f66594a).f414078f = nh5Var;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void putToWXReqText(com.tencent.mm.modelbase.o oVar, nh5 nh5Var) {
        ((x76) oVar.f66620a.f66594a).f414079g = nh5Var;
    }

    public g(String str, String str2, int i16, int i17, Profession profession, String str3, String str4, String str5, String str6, long j16, String str7, String str8, String str9, String str10, String str11, String str12, boolean z16, String str13, int i18, String str14) {
        HashMap map = new HashMap();
        map.put("flag", "1");
        map.put("true_name", str);
        map.put("identify_card", str2);
        map.put("realname_scene", i16 + "");
        map.put("cre_type", String.valueOf(i17));
        if (profession != null) {
            map.put("profession_name", profession.f169402d);
            map.put("profession_type", String.valueOf(profession.f169403e));
        }
        map.put("user_country", str3);
        map.put("user_province", str4);
        map.put("user_city", str5);
        map.put("cre_expire_date", str6);
        map.put("creid_renewal", String.valueOf(j16));
        map.put("birth_date", str7);
        map.put("nationality", str8);
        map.put("session_id", str9);
        map.put("cre_effect_date", str10);
        map.put("cre_effective_date", str10);
        map.put("entry_scene", String.valueOf(i18));
        map.put("detail_address", str11);
        map.put("sex", str12);
        if (z16) {
            map.put("is_close_marketing", "true");
        }
        map.put("cre_expire_date_plain", str13);
        if (!x8.K0(str14)) {
            map.put("cre_begin_date", str14);
        }
        m2.j("MicroMsg.NetSceneRealNameVerify", "realname_scene=%d", Integer.valueOf(i18));
        setRequestData(map);
    }
}
