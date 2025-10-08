package om1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.x74;
import wq4.y74;

/* loaded from: classes4.dex */
public class d extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f320853d;

    /* renamed from: e */
    public u0 f320854e;

    /* renamed from: f */
    public String f320855f;

    /* renamed from: g */
    public int f320856g = 0;

    /* renamed from: h */
    public String f320857h;

    /* renamed from: i */
    public int f320858i;

    /* renamed from: m */
    public String f320859m;

    /* renamed from: n */
    public final String f320860n;

    public d(String str, int i16, int i17, int i18) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x74();
        lVar.f66575b = new y74();
        lVar.f66576c = "/cgi-bin/micromsg-bin/marksharecard";
        lVar.f66577d = 1078;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f320853d = oVarA;
        x74 x74Var = (x74) oVarA.f66620a.f66594a;
        x74Var.f414068d = str;
        x74Var.f414070f = i17;
        x74Var.f414069e = i16;
        x74Var.f414071g = i18;
        this.f320860n = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f320854e = u0Var;
        return dispatch(sVar, this.f320853d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1078;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneMarkShareCard", "onGYNetEnd, cmdType = %d, errType = %d, errCode = %d", 1078, Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            y74 y74Var = (y74) this.f320853d.f66621b.f66604a;
            m2.j("MicroMsg.NetSceneMarkShareCard", "json_ret:" + y74Var.f414981g, null);
            String str2 = y74Var.f414981g;
            if (TextUtils.isEmpty(str2)) {
                m2.e("MicroMsg.NetSceneMarkShareCard", "parseJson json_ret is empty!", null);
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    this.f320855f = jSONObject.optString("mark_user");
                    this.f320856g = jSONObject.optInt("mark_succ", 0);
                    this.f320857h = jSONObject.optString("mark_card_id");
                    this.f320858i = jSONObject.optInt("expire_time", 0);
                    this.f320859m = jSONObject.optString("pay_qrcode_wording");
                } catch (JSONException e16) {
                    m2.n("MicroMsg.NetSceneMarkShareCard", e16, "", new Object[0]);
                }
            }
        }
        this.f320854e.onSceneEnd(i17, i18, str, this);
    }
}
