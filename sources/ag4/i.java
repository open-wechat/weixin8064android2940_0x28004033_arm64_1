package ag4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.tn4;
import wq4.un4;

/* loaded from: classes4.dex */
public class i extends n1 implements l0 {

    /* renamed from: d */
    public u0 f3195d;

    /* renamed from: e */
    public final o f3196e;

    /* renamed from: f */
    public un4 f3197f;

    /* renamed from: g */
    public int f3198g = 0;

    /* renamed from: h */
    public String f3199h = "";

    public i(String str, String str2, int i16, String str3) {
        l lVar = new l();
        lVar.f66574a = new tn4();
        lVar.f66575b = new un4();
        lVar.f66577d = 1958;
        lVar.f66576c = "/cgi-bin/mmpay-bin/openecardauth";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f3196e = oVarA;
        tn4 tn4Var = (tn4) oVarA.f66620a.f66594a;
        tn4Var.f410886d = str;
        tn4Var.f410887e = str2;
        tn4Var.f410888f = i16;
        tn4Var.f410889g = str3;
        m2.j("MicroMsg.NetSceneOpenECardAuth", "cardType: %s, scene: %d, token: %s, wxp_passwd_enc==null: %s", str, Integer.valueOf(i16), str3, Boolean.valueOf(x8.K0(str2)));
        m2.j("MicroMsg.NetSceneOpenECardAuth", "cardType: %s, scene: %d", str, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f3195d = u0Var;
        return dispatch(sVar, this.f3196e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1958;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneOpenECardAuth", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        un4 un4Var = (un4) ((o) v0Var).f66621b.f66604a;
        this.f3197f = un4Var;
        Integer numValueOf = Integer.valueOf(un4Var.f411795d);
        un4 un4Var2 = this.f3197f;
        m2.j("MicroMsg.NetSceneOpenECardAuth", "ret_code: %d, ret_msg: %s, is_token_invalid: %s", numValueOf, un4Var2.f411796e, Boolean.valueOf(un4Var2.f411800i));
        if (!x8.K0(this.f3197f.f411797f)) {
            String str2 = this.f3197f.f411797f;
            try {
                JSONObject jSONObject = new JSONObject(this.f3197f.f411797f);
                this.f3198g = jSONObject.optInt("retcode", 0);
                this.f3199h = jSONObject.optString("retmsg", "");
            } catch (JSONException e16) {
                m2.n("MicroMsg.NetSceneOpenECardAuth", e16, "", new Object[0]);
            }
        }
        u0 u0Var = this.f3195d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
