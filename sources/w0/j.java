package w0;

/* loaded from: classes12.dex */
public abstract class j {
    public static final v1.t a(v1.t tVar, k border, a2.a1 shape) {
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(border, "border");
        kotlin.jvm.internal.o.g(shape, "shape");
        return b(tVar, border.f387947a, border.f387948b, shape);
    }

    public static final v1.t b(v1.t border, float f16, a2.r brush, a2.a1 shape) {
        kotlin.jvm.internal.o.g(border, "$this$border");
        kotlin.jvm.internal.o.g(brush, "brush");
        kotlin.jvm.internal.o.g(shape, "shape");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return v1.m.a(border, androidx.compose.ui.platform.e3.f6234d, new e(f16, shape, brush));
    }

    public static final long c(long j16, float f16) {
        return z1.b.a(Math.max(0.0f, z1.a.b(j16) - f16), Math.max(0.0f, z1.a.c(j16) - f16));
    }
}
