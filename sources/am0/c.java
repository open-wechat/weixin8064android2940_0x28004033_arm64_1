package am0;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f4294a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4295b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4296c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4297d;

    public c(int i16, int i17, int i18, e eVar, f fVar, boolean z16, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 1) != 0 ? -1 : i16;
        i17 = (i19 & 2) != 0 ? 30 : i17;
        i18 = (i19 & 4) != 0 ? -1 : i18;
        z16 = (i19 & 32) != 0 ? true : z16;
        this.f4294a = i16;
        this.f4295b = i17;
        this.f4296c = i18;
        this.f4297d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f4294a == cVar.f4294a && this.f4295b == cVar.f4295b && this.f4296c == cVar.f4296c && o.b(null, null) && o.b(null, null) && this.f4297d == cVar.f4297d;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f4294a) * 31) + Integer.hashCode(this.f4295b)) * 31) + Integer.hashCode(this.f4296c)) * 31) + 0) * 31) + 0) * 31) + Boolean.hashCode(this.f4297d);
    }

    public String toString() {
        return "CameraKitCommonSetting(instanceVersion=" + this.f4294a + ", cameraFrameRate=" + this.f4295b + ", previewLimit=" + this.f4296c + ", pictureSetting=null, renderSetting=null, useBackCamera=" + this.f4297d + ')';
    }
}
