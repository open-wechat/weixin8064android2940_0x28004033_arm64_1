package w0;

import android.view.View;
import android.widget.Magnifier;

/* loaded from: classes12.dex */
public final class u2 implements s2 {

    /* renamed from: a, reason: collision with root package name */
    public static final u2 f388064a = new u2();

    @Override // w0.s2
    public boolean a() {
        return false;
    }

    @Override // w0.s2
    public r2 b(j2 style, View view, i3.f density, float f16) {
        kotlin.jvm.internal.o.g(style, "style");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(density, "density");
        return new t2(new Magnifier(view));
    }
}
