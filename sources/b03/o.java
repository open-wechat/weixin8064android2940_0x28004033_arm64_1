package b03;

import b32.a1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes.dex */
public class o extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        try {
            String string = jSONObject.toString();
            ((f5) n0.c(f5.class)).getClass();
            a1.f11528a.s(c(), string, 3, new n(this));
            this.f134947f.b();
        } catch (Exception e16) {
            m2.n("LiteAppJsApiOpenFinderPostView", e16, "openFinderPostView fail", new Object[0]);
            this.f134947f.a("fail");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
