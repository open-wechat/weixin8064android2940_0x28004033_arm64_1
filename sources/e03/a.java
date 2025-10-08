package e03;

import bv4.n0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import h94.b0;
import org.json.JSONObject;
import sb0.e3;
import tb0.u0;
import wa0.u;
import wq4.ja6;
import xa0.z;

/* loaded from: classes.dex */
public class a extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        m2.j("LiteAppJsApiDoGoToRecVideoList", "doGoToRecVideoList", null);
        try {
            ((u) ((z) n0.c(z.class))).getClass();
            ja6 ja6VarP = b0.p(jSONObject);
            ((e3) ((u0) n0.c(u0.class))).da(a3.f181960a, ja6VarP, 1);
        } catch (Exception e16) {
            m2.n("LiteAppJsApiDoGoToRecVideoList", e16, "doGoToRecVideoList", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
