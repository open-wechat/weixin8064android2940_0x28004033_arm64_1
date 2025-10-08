package p55;

import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes12.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public int f324480a;

    public boolean a(l overScroll, View child, int i16) {
        kotlin.jvm.internal.o.g(overScroll, "overScroll");
        kotlin.jvm.internal.o.g(child, "child");
        return true;
    }

    public int b(l overScroll, View child, int i16) {
        kotlin.jvm.internal.o.g(overScroll, "overScroll");
        kotlin.jvm.internal.o.g(child, "child");
        return (i16 == 2 || i16 == 8) ? child.getWidth() / 10 : (-child.getWidth()) / 10;
    }

    public int c(l overScroll, View child, int i16) {
        kotlin.jvm.internal.o.g(overScroll, "overScroll");
        kotlin.jvm.internal.o.g(child, "child");
        if (this.f324480a <= 0) {
            this.f324480a = ViewConfiguration.get(child.getContext()).getScaledMinimumFlingVelocity() * 15;
        }
        return this.f324480a;
    }
}
