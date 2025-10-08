package w0;

/* loaded from: classes12.dex */
public abstract class b {
    public static v1.t a(v1.t tVar, a2.r brush, a2.a1 a1Var, float f16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            a1Var = a2.v0.f747a;
        }
        a2.a1 shape = a1Var;
        if ((i16 & 4) != 0) {
            f16 = 1.0f;
        }
        float f17 = f16;
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(brush, "brush");
        kotlin.jvm.internal.o.g(shape, "shape");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return tVar.p(new a(null, brush, f17, shape, androidx.compose.ui.platform.e3.f6234d, 1, null));
    }

    public static final v1.t b(v1.t background, long j16, a2.a1 shape) {
        kotlin.jvm.internal.o.g(background, "$this$background");
        kotlin.jvm.internal.o.g(shape, "shape");
        a2.y yVar = new a2.y(j16);
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return background.p(new a(yVar, null, 0.0f, shape, androidx.compose.ui.platform.e3.f6234d, 6, null));
    }

    public static /* synthetic */ v1.t c(v1.t tVar, long j16, a2.a1 a1Var, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            a1Var = a2.v0.f747a;
        }
        return b(tVar, j16, a1Var);
    }
}
