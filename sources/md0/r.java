package md0;

import io.flutter.embedding.engine.renderer.RenderSurface;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f303916a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f303917b;

    /* renamed from: c, reason: collision with root package name */
    public final RenderSurface f303918c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f303919d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f303920e;

    public r(int i16, WeakReference engine, RenderSurface renderSurface, boolean z16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 8) != 0 ? false : z16;
        z17 = (i17 & 16) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(engine, "engine");
        this.f303916a = i16;
        this.f303917b = engine;
        this.f303918c = renderSurface;
        this.f303919d = z16;
        this.f303920e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f303916a == rVar.f303916a && kotlin.jvm.internal.o.b(this.f303917b, rVar.f303917b) && kotlin.jvm.internal.o.b(this.f303918c, rVar.f303918c) && this.f303919d == rVar.f303919d && this.f303920e == rVar.f303920e;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f303916a) * 31) + this.f303917b.hashCode()) * 31;
        RenderSurface renderSurface = this.f303918c;
        return ((((iHashCode + (renderSurface == null ? 0 : renderSurface.hashCode())) * 31) + Boolean.hashCode(this.f303919d)) * 31) + Boolean.hashCode(this.f303920e);
    }

    public String toString() {
        return "ViewStackData(hash=" + this.f303916a + ", engine=" + this.f303917b + ", renderSurface=" + this.f303918c + ", finishing=" + this.f303919d + ", isActive=" + this.f303920e + ')';
    }
}
