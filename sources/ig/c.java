package ig;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f269865a;

    /* renamed from: b, reason: collision with root package name */
    public final int f269866b;

    /* renamed from: c, reason: collision with root package name */
    public SurfaceTexture f269867c;

    /* renamed from: d, reason: collision with root package name */
    public final Surface f269868d;

    /* renamed from: e, reason: collision with root package name */
    public final l f269869e;

    /* renamed from: f, reason: collision with root package name */
    public final l f269870f;

    public c(int i16, int i17, SurfaceTexture surfaceTexture, Surface surface, l callback, l lVar) {
        o.g(callback, "callback");
        this.f269865a = i16;
        this.f269866b = i17;
        this.f269867c = surfaceTexture;
        this.f269868d = surface;
        this.f269869e = callback;
        this.f269870f = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f269865a == cVar.f269865a && this.f269866b == cVar.f269866b && o.b(this.f269867c, cVar.f269867c) && o.b(this.f269868d, cVar.f269868d) && o.b(this.f269869e, cVar.f269869e) && o.b(this.f269870f, cVar.f269870f);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f269865a) * 31) + Integer.hashCode(this.f269866b)) * 31;
        SurfaceTexture surfaceTexture = this.f269867c;
        int iHashCode2 = (iHashCode + (surfaceTexture == null ? 0 : surfaceTexture.hashCode())) * 31;
        Surface surface = this.f269868d;
        int iHashCode3 = (((iHashCode2 + (surface == null ? 0 : surface.hashCode())) * 31) + this.f269869e.hashCode()) * 31;
        l lVar = this.f269870f;
        return iHashCode3 + (lVar != null ? lVar.hashCode() : 0);
    }

    public String toString() {
        return "SurfaceRegisterParams(width=" + this.f269865a + ", height=" + this.f269866b + ", surfaceTexture=" + this.f269867c + ", surface=" + this.f269868d + ", callback=" + this.f269869e + ", frameCallback=" + this.f269870f + ')';
    }
}
