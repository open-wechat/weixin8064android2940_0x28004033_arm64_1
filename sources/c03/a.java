package c03;

import bu2.i0;
import bu2.j0;
import bv4.n0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class a extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("LiteAppJsApiChatRoomAtMember", "Invoke chatRoomAtMember", null);
        if (jSONObject == null) {
            this.f134947f.a("fail: data is null");
            return;
        }
        String strOptString = jSONObject.optString("chatRoomName");
        String strOptString2 = jSONObject.optString("userName");
        String strOptString3 = jSONObject.optString("nickName");
        if (x8.K0(strOptString) || x8.K0(strOptString2) || x8.K0(strOptString3)) {
            this.f134947f.a("invalid_params");
            return;
        }
        j0 j0Var = (j0) ((cu2.f) n0.c(cu2.f.class));
        j0Var.getClass();
        ((bu2.d) ((du2.g) n0.c(du2.g.class))).aa(strOptString2, new i0(j0Var, strOptString2, strOptString));
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
