package uu1;

import kotlin.jvm.internal.i;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f375665a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f375666b;

    /* renamed from: c, reason: collision with root package name */
    public int f375667c;

    /* renamed from: d, reason: collision with root package name */
    public int f375668d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f375669e;

    public a(int i16, boolean z16, int i17, int i18, boolean z17, int i19, i iVar) {
        i16 = (i19 & 1) != 0 ? 1080 : i16;
        z16 = (i19 & 2) != 0 ? false : z16;
        i17 = (i19 & 4) != 0 ? 640 : i17;
        i18 = (i19 & 8) != 0 ? 1 : i18;
        z17 = (i19 & 16) != 0 ? false : z17;
        this.f375665a = i16;
        this.f375666b = z16;
        this.f375667c = i17;
        this.f375668d = i18;
        this.f375669e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f375665a == aVar.f375665a && this.f375666b == aVar.f375666b && this.f375667c == aVar.f375667c && this.f375668d == aVar.f375668d && this.f375669e == aVar.f375669e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f375665a) * 31) + Boolean.hashCode(this.f375666b)) * 31) + Integer.hashCode(this.f375667c)) * 31) + Integer.hashCode(this.f375668d)) * 31) + Boolean.hashCode(this.f375669e);
    }

    public String toString() {
        return "CameraPreviewConfig(resolution=" + this.f375665a + ", useCpuCrop=" + this.f375666b + ", previewSize=" + this.f375667c + ", stickerSampleSize=" + this.f375668d + ", useCameraApi2=" + this.f375669e + ')';
    }
}
