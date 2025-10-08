package s72;

import android.view.View;
import android.view.animation.AnimationSet;

/* loaded from: classes2.dex */
public final class f4 {

    /* renamed from: a, reason: collision with root package name */
    public final View f352942a;

    /* renamed from: b, reason: collision with root package name */
    public final AnimationSet f352943b;

    /* renamed from: c, reason: collision with root package name */
    public final AnimationSet f352944c;

    /* renamed from: d, reason: collision with root package name */
    public final long f352945d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f352946e;

    public f4(View view, AnimationSet inAnim, AnimationSet outAnim, long j16, di5.l lVar) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(inAnim, "inAnim");
        kotlin.jvm.internal.o.g(outAnim, "outAnim");
        this.f352942a = view;
        this.f352943b = inAnim;
        this.f352944c = outAnim;
        this.f352945d = j16;
        this.f352946e = lVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f4) && kotlin.jvm.internal.o.b(((f4) obj).f352942a, this.f352942a);
    }

    public int hashCode() {
        return this.f352942a.hashCode();
    }

    public String toString() {
        return "Config(view=" + this.f352942a + ", inAnim=" + this.f352943b + ", outAnim=" + this.f352944c + ", stayDuration=" + this.f352945d + ", afterToastOut=" + this.f352946e + ')';
    }
}
