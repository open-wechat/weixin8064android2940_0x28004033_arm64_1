package mh4;

import com.tencent.mm.autogen.events.WebSearchConfigEvent;
import dl.l20;
import gl.d4;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.tx6;

/* loaded from: classes8.dex */
public class g2 implements com.tencent.mm.modelbase.u0 {
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        h2 h2Var;
        h2 h2Var2 = h2.Valid;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchConfigLogic", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof s1) {
            rg0.j1.d().s(1948, i2.f305179f);
            WebSearchConfigEvent webSearchConfigEvent = new WebSearchConfigEvent();
            l20 l20Var = webSearchConfigEvent.f52326g;
            if (i16 == 0 && i17 == 0) {
                s1 s1Var = (s1) n1Var;
                tx6 tx6Var = s1Var.f305289g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchConfigLogic", "getWebSearchConfig onSceneEnd %s", tx6Var.f411145d);
                String str2 = s1Var.f305288f.f410272f;
                try {
                    JSONObject jSONObject = new JSONObject(tx6Var.f411145d);
                    jSONObject.put(d4.COL_UPDATETIME, System.currentTimeMillis());
                    String string = jSONObject.toString();
                    rg0.j1.u().d().x(i2.b(str2), string);
                    try {
                        ((HashMap) i2.f305175b).put(string, new JSONObject(string));
                    } catch (JSONException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.WebSearchConfigLogic", e16, "", new Object[0]);
                    }
                    h2Var = h2Var2;
                } catch (JSONException unused) {
                    h2Var = h2.Invalid;
                }
                if (h2Var == h2Var2) {
                    l20Var.getClass();
                } else {
                    l20Var.getClass();
                }
            } else {
                l20Var.getClass();
            }
            webSearchConfigEvent.e();
        }
    }
}
