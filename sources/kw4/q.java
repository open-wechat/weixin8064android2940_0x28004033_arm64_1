package kw4;

import android.view.animation.Interpolator;

/* loaded from: classes10.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f294430a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f294431b;

    public q(di5.l slideX, di5.l slideY, Interpolator interpolator, int i16, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(slideX, "slideX");
        kotlin.jvm.internal.o.g(slideY, "slideY");
        this.f294430a = slideX;
        this.f294431b = slideY;
    }

    public String toString() {
        return "SlideData@" + hashCode();
    }
}
