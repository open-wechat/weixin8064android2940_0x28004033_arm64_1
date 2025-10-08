package r35;

import android.view.SurfaceView;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final SurfaceView f341844a;

    /* renamed from: b, reason: collision with root package name */
    public final int f341845b;

    /* renamed from: c, reason: collision with root package name */
    public final int f341846c;

    public h(SurfaceView surfaceView, int i16, int i17) {
        o.g(surfaceView, "surfaceView");
        this.f341844a = surfaceView;
        this.f341845b = i16;
        this.f341846c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f341844a, hVar.f341844a) && this.f341845b == hVar.f341845b && this.f341846c == hVar.f341846c;
    }

    public int hashCode() {
        return (((this.f341844a.hashCode() * 31) + Integer.hashCode(this.f341845b)) * 31) + Integer.hashCode(this.f341846c);
    }

    public String toString() {
        return "InnerSurfaceViewWrapper(surfaceView=" + this.f341844a + ", left=" + this.f341845b + ", top=" + this.f341846c + ')';
    }
}
