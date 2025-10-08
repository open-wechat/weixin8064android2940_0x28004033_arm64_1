package x1;

import a2.a1;
import a2.d0;
import a2.f0;
import a2.v0;
import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import v1.t;

/* loaded from: classes12.dex */
public abstract class s {
    public static t a(t shadow, float f16, a1 a1Var, boolean z16, long j16, long j17, int i16, Object obj) {
        a1 shape = (i16 & 2) != 0 ? v0.f747a : a1Var;
        boolean z17 = (i16 & 4) != 0 ? Float.compare(f16, (float) 0) > 0 : z16;
        long j18 = (i16 & 8) != 0 ? f0.f711a : j16;
        long j19 = (i16 & 16) != 0 ? f0.f711a : j17;
        kotlin.jvm.internal.o.g(shadow, "$this$shadow");
        kotlin.jvm.internal.o.g(shape, "shape");
        if (Float.compare(f16, 0) <= 0 && !z17) {
            return shadow;
        }
        boolean z18 = f3.f6243a;
        e3 e3Var = e3.f6234d;
        int i17 = t.f377779a1;
        return f3.a(shadow, e3Var, d0.a(v1.p.f377778d, new r(f16, shape, z17, j18, j19)));
    }
}
