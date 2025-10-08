package y23;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.h0;
import l23.x;
import l23.z;
import oh5.f0;

/* loaded from: classes.dex */
public final class i extends b0 {
    @Override // l23.c0
    public String f() {
        return "stopCpuProfile";
    }

    @Override // l23.b0
    public void s(a0 data) {
        f0 f0Var;
        o.g(data, "data");
        boolean zA = vs4.c.a();
        z zVar = x.f295369c;
        if (!zA) {
            m2.e("MicroMsg.JsApiStopCpuProfile", "hy: no debug environment! please check", null);
            r().invoke(i(zVar));
            return;
        }
        String strOptString = data.optString("token");
        h0 h0Var = (h0) this.f295323a;
        if (h0Var != null) {
            h0Var.D(";(function(profiler) {return JSON.stringify(profiler.stopCpuProfiling());})(__debug_v8_profiler);", new h(this, strOptString));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.JsApiStopCpuProfile", "hy: context not server type. not valid", null);
            r().invoke(i(zVar));
        }
    }
}
