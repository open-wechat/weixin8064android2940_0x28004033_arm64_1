package xo;

import android.graphics.Point;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final long f425683a;

    /* renamed from: b, reason: collision with root package name */
    public final Point f425684b;

    /* renamed from: c, reason: collision with root package name */
    public final int f425685c;

    /* renamed from: d, reason: collision with root package name */
    public float f425686d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f425687e = 0.0f;

    public m(long j16, Point point, int i16) {
        this.f425683a = j16;
        this.f425684b = point;
        this.f425685c = i16;
    }

    public String toString() {
        return "TouchPoint{mTime=" + this.f425683a + ", mTargetLeft=" + this.f425686d + ", mTargetTop=" + this.f425687e + ", mPoint=" + this.f425684b + ", mDistanceOfError=" + this.f425685c + '}';
    }
}
