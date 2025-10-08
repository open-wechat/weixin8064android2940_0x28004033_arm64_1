package e03;

import android.content.Intent;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import k94.d;
import oq4.l;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wa0.w;
import xa0.e0;

/* loaded from: classes.dex */
public class c extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        try {
            String string = jSONObject.has("openId") ? jSONObject.getString("openId") : null;
            String string2 = jSONObject.has("userName") ? jSONObject.getString("userName") : null;
            if (string2 != null) {
                Intent intent = new Intent();
                intent.putExtra("Contact_User", string2);
                intent.putExtra("Contact_Scene", 3);
                l.j(a3.f181960a, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                this.f134947f.b();
                return;
            }
            if (string == null) {
                this.f134947f.a("openId or userName is required");
                return;
            }
            ((w) ((e0) n0.c(e0.class))).getClass();
            d dVar = new d(string);
            j1.d().a(2830, new b(this, dVar));
            j1.d().g(dVar);
        } catch (JSONException e16) {
            m2.n("LiteAppJsApiOpenProfileWithOpenId", e16, "get openId", new Object[0]);
            this.f134947f.a("get openId exception");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
