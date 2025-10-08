package w0;

import android.view.View;
import android.widget.Magnifier;

/* loaded from: classes12.dex */
public final class w2 implements s2 {

    /* renamed from: a, reason: collision with root package name */
    public static final w2 f388083a = new w2();

    @Override // w0.s2
    public boolean a() {
        return true;
    }

    @Override // w0.s2
    public r2 b(j2 style, View view, i3.f density, float f16) {
        kotlin.jvm.internal.o.g(style, "style");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(density, "density");
        if (kotlin.jvm.internal.o.b(style, j2.f387943d)) {
            return new v2(new Magnifier(view));
        }
        long jA = density.A(style.f387945b);
        float fQ = density.Q(Float.NaN);
        float fQ2 = density.Q(Float.NaN);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jA != z1.k.f441026c) {
            builder.setSize(fi5.d.b(z1.k.d(jA)), fi5.d.b(z1.k.b(jA)));
        }
        if (!Float.isNaN(fQ)) {
            builder.setCornerRadius(fQ);
        }
        if (!Float.isNaN(fQ2)) {
            builder.setElevation(fQ2);
        }
        if (!Float.isNaN(f16)) {
            builder.setInitialZoom(f16);
        }
        builder.setClippingEnabled(true);
        Magnifier magnifierBuild = builder.build();
        kotlin.jvm.internal.o.f(magnifierBuild, "Builder(view).run {\n    \u2026    build()\n            }");
        return new v2(magnifierBuild);
    }
}
