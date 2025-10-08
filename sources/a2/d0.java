package a2;

import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;

/* loaded from: classes12.dex */
public abstract class d0 {
    public static final v1.t a(v1.t tVar, di5.l block) {
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(block, "block");
        boolean z16 = f3.f6243a;
        return tVar.p(new p(block, e3.f6234d));
    }

    public static v1.t b(v1.t graphicsLayer, float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29, float f36, float f37, long j16, a1 a1Var, boolean z16, w0 w0Var, long j17, long j18, int i16, Object obj) {
        long j19;
        float f38 = (i16 & 1) != 0 ? 1.0f : f16;
        float f39 = (i16 & 2) != 0 ? 1.0f : f17;
        float f46 = (i16 & 4) != 0 ? 1.0f : f18;
        float f47 = (i16 & 8) != 0 ? 0.0f : f19;
        float f48 = (i16 & 16) != 0 ? 0.0f : f26;
        float f49 = (i16 & 32) != 0 ? 0.0f : f27;
        float f56 = (i16 & 64) != 0 ? 0.0f : f28;
        float f57 = (i16 & 128) != 0 ? 0.0f : f29;
        float f58 = (i16 & 256) != 0 ? 0.0f : f36;
        float f59 = (i16 & 512) != 0 ? 8.0f : f37;
        if ((i16 & 1024) != 0) {
            int i17 = i1.f731c;
            j19 = i1.f730b;
        } else {
            j19 = j16;
        }
        a1 shape = (i16 & 2048) != 0 ? v0.f747a : a1Var;
        boolean z17 = (i16 & 4096) != 0 ? false : z16;
        w0 w0Var2 = (i16 & 8192) != 0 ? null : w0Var;
        long j26 = (i16 & 16384) != 0 ? f0.f711a : j17;
        long j27 = (i16 & 32768) != 0 ? f0.f711a : j18;
        kotlin.jvm.internal.o.g(graphicsLayer, "$this$graphicsLayer");
        kotlin.jvm.internal.o.g(shape, "shape");
        boolean z18 = f3.f6243a;
        return graphicsLayer.p(new d1(f38, f39, f46, f47, f48, f49, f56, f57, f58, f59, j19, shape, z17, w0Var2, j26, j27, e3.f6234d, null));
    }
}
