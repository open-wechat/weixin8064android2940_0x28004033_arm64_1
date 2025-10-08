package am0;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final a f4298a;

    /* renamed from: b, reason: collision with root package name */
    public k f4299b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4300c;

    /* renamed from: d, reason: collision with root package name */
    public int f4301d;

    /* renamed from: e, reason: collision with root package name */
    public int f4302e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4303f;

    /* renamed from: g, reason: collision with root package name */
    public int f4304g;

    public d(a aVar, k kVar, boolean z16, int i16, int i17, boolean z17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        a deviceInfo = (i19 & 1) != 0 ? new a(0, false, false, 7, null) : aVar;
        k sizeParameter = (i19 & 2) != 0 ? new k(null, null, null, 0, false, 31, null) : kVar;
        boolean z18 = (i19 & 4) != 0 ? true : z16;
        int i26 = (i19 & 8) != 0 ? -1 : i16;
        int i27 = (i19 & 16) != 0 ? 0 : i17;
        boolean z19 = (i19 & 32) != 0 ? false : z17;
        int i28 = (i19 & 64) == 0 ? i18 : 0;
        o.g(deviceInfo, "deviceInfo");
        o.g(sizeParameter, "sizeParameter");
        this.f4298a = deviceInfo;
        this.f4299b = sizeParameter;
        this.f4300c = z18;
        this.f4301d = i26;
        this.f4302e = i27;
        this.f4303f = z19;
        this.f4304g = i28;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f4298a, dVar.f4298a) && o.b(this.f4299b, dVar.f4299b) && this.f4300c == dVar.f4300c && this.f4301d == dVar.f4301d && this.f4302e == dVar.f4302e && this.f4303f == dVar.f4303f && this.f4304g == dVar.f4304g;
    }

    public int hashCode() {
        return (((((((((((this.f4298a.hashCode() * 31) + this.f4299b.hashCode()) * 31) + Boolean.hashCode(this.f4300c)) * 31) + Integer.hashCode(this.f4301d)) * 31) + Integer.hashCode(this.f4302e)) * 31) + Boolean.hashCode(this.f4303f)) * 31) + Integer.hashCode(this.f4304g);
    }

    public String toString() {
        return "CameraKitInfo(deviceInfo=" + this.f4298a + ", sizeParameter=" + this.f4299b + ", isBackCamera=" + this.f4300c + ", cameraId=" + this.f4301d + ", rotate=" + this.f4302e + ", isPreviewing=" + this.f4303f + ", frameRate=" + this.f4304g + ')';
    }
}
