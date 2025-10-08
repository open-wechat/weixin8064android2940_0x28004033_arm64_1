package x31;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c extends b {
    public static final int CTRL_INDEX = 1433;
    public static final String NAME = "createInferenceSessionPrivate";

    @Override // x31.b
    public r6 D(l env, JSONObject jSONObject) {
        o.g(env, "env");
        boolean z16 = false;
        if (jSONObject != null && jSONObject.has("modelPath")) {
            z16 = true;
        }
        if (z16) {
            e0 e0Var = (e0) n0.c(e0.class);
            String strOptString = jSONObject.optString("modelPath");
            o.f(strOptString, "optString(...)");
            String strGa = ((r0) e0Var).ga(strOptString);
            if (strGa != null) {
                return new r6(z7.a(strGa));
            }
        }
        return super.D(env, jSONObject);
    }
}
