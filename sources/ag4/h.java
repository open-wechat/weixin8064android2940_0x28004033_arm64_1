package ag4;

import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vn4;
import wq4.wn4;

/* loaded from: classes10.dex */
public class h extends d1 {

    /* renamed from: d */
    public u0 f3187d;

    /* renamed from: e */
    public final o f3188e;

    /* renamed from: f */
    public wn4 f3189f;

    /* renamed from: g */
    public final String f3190g;

    /* renamed from: h */
    public final String f3191h;

    /* renamed from: i */
    public final String f3192i;

    /* renamed from: m */
    public int f3193m;

    /* renamed from: n */
    public String f3194n;

    public h(String str, String str2, String str3, String str4, String str5, int i16, boolean z16, boolean z17, int i17, String str6) {
        this(str, str2, str3, str4, str5, i16, z16, false, z17, i17, str6);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f3187d = u0Var;
        return dispatch(sVar, this.f3188e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return Exif.PARSE_EXIF_ERROR_CORRUPT;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneOpenECard", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        wn4 wn4Var = (wn4) ((o) v0Var).f66621b.f66604a;
        this.f3189f = wn4Var;
        m2.j("MicroMsg.NetSceneOpenECard", "ret_code: %d, ret_msg: %s", Integer.valueOf(wn4Var.f413563d), this.f3189f.f413564e);
        if (!x8.K0(this.f3189f.f413565f)) {
            String str2 = this.f3189f.f413565f;
            try {
                JSONObject jSONObject = new JSONObject(this.f3189f.f413565f);
                this.f3193m = jSONObject.optInt("retcode", 0);
                this.f3194n = jSONObject.optString("retmsg", "");
            } catch (JSONException e16) {
                m2.n("MicroMsg.NetSceneOpenECard", e16, "", new Object[0]);
            }
        }
        u0 u0Var = this.f3187d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public h(String str, String str2, String str3, String str4, String str5, int i16, boolean z16, boolean z17, boolean z18, int i17, String str6) {
        this.f3193m = 0;
        this.f3194n = "";
        l lVar = new l();
        lVar.f66574a = new vn4();
        lVar.f66575b = new wn4();
        lVar.f66577d = Exif.PARSE_EXIF_ERROR_CORRUPT;
        lVar.f66576c = "/cgi-bin/mmpay-bin/openecard";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f3188e = oVarA;
        vn4 vn4Var = (vn4) oVarA.f66620a.f66594a;
        vn4Var.f412669d = str;
        vn4Var.f412670e = str2;
        oVarA.setIsUserCmd(true);
        if (z16) {
            vn4Var.f412671f = str3;
        } else {
            vn4Var.f412672g = str3;
        }
        if (z17) {
            vn4Var.f412676n = 1;
        } else {
            vn4Var.f412676n = 0;
        }
        vn4Var.f412673h = str4;
        vn4Var.f412674i = str5;
        vn4Var.f412675m = i16;
        vn4Var.f412677o = z18;
        vn4Var.f412678p = i17;
        vn4Var.f412679q = str6;
        this.f3190g = str3;
        this.f3191h = str4;
        this.f3192i = str5;
        m2.j("MicroMsg.NetSceneOpenECard", "cardType: %s, reqSerial: %s, openScene: %s, mobileNo: %s, bankType: %s, bankCardInfo: %s, fromScene: %s", str, str2, Integer.valueOf(i16), str4, str5, str6, Integer.valueOf(i17));
    }

    public h(String str, String str2, int i16) {
        this.f3193m = 0;
        this.f3194n = "";
        l lVar = new l();
        lVar.f66574a = new vn4();
        lVar.f66575b = new wn4();
        lVar.f66577d = Exif.PARSE_EXIF_ERROR_CORRUPT;
        lVar.f66576c = "/cgi-bin/mmpay-bin/openecard";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f3188e = oVarA;
        vn4 vn4Var = (vn4) oVarA.f66620a.f66594a;
        vn4Var.f412669d = str;
        vn4Var.f412670e = str2;
        oVarA.setIsUserCmd(true);
        vn4Var.f412676n = 0;
        vn4Var.f412675m = i16;
        vn4Var.f412678p = 1;
        vn4Var.f412677o = true;
        m2.j("MicroMsg.NetSceneOpenECard", "create NetSceneOpenECard with reuse exist card, cardType: %s, reqSerial: %s, openScene: %s", str, str2, Integer.valueOf(i16));
    }
}
