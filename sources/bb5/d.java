package bb5;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d implements db5.d {

    /* renamed from: c, reason: collision with root package name */
    public static final d f14100c;

    /* renamed from: d, reason: collision with root package name */
    public static final d f14101d;

    /* renamed from: a, reason: collision with root package name */
    public final int f14102a;

    /* renamed from: b, reason: collision with root package name */
    public final Interpolator f14103b;

    static {
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        f14100c = new d(300, accelerateDecelerateInterpolator);
        f14101d = new d(0, accelerateDecelerateInterpolator);
    }

    public d(int i16, Interpolator interpolator) {
        o.g(interpolator, "interpolator");
        this.f14102a = i16;
        this.f14103b = interpolator;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f14102a == dVar.f14102a && o.b(this.f14103b, dVar.f14103b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f14102a) * 31) + this.f14103b.hashCode();
    }

    public String toString() {
        return "ZoomAnimationSpec(durationMillis=" + this.f14102a + ", interpolator=" + this.f14103b + ')';
    }
}
