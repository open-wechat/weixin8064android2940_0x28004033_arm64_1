package p55;

import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes12.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public int f324472a;

    public int a(l overScroll, View child, int i16) {
        kotlin.jvm.internal.o.g(overScroll, "overScroll");
        kotlin.jvm.internal.o.g(child, "child");
        return (i16 == 2 || i16 == 8) ? child.getHeight() / 10 : (-child.getHeight()) / 10;
    }

    public int b(l overScroll, View child, int i16) {
        kotlin.jvm.internal.o.g(overScroll, "overScroll");
        kotlin.jvm.internal.o.g(child, "child");
        if (this.f324472a <= 0) {
            this.f324472a = ViewConfiguration.get(child.getContext()).getScaledMinimumFlingVelocity() * 15;
        }
        return this.f324472a;
    }
}
