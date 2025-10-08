package q03;

import android.view.SurfaceView;

/* loaded from: classes5.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final SurfaceView f332083a;

    /* renamed from: b, reason: collision with root package name */
    public final int f332084b;

    /* renamed from: c, reason: collision with root package name */
    public final int f332085c;

    public t(SurfaceView surfaceView, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceView, "surfaceView");
        this.f332083a = surfaceView;
        this.f332084b = i16;
        this.f332085c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.o.b(this.f332083a, tVar.f332083a) && this.f332084b == tVar.f332084b && this.f332085c == tVar.f332085c;
    }

    public int hashCode() {
        return (((this.f332083a.hashCode() * 31) + Integer.hashCode(this.f332084b)) * 31) + Integer.hashCode(this.f332085c);
    }

    public String toString() {
        return "InnerSurfaceViewWrapper(surfaceView=" + this.f332083a + ", left=" + this.f332084b + ", top=" + this.f332085c + ')';
    }
}
