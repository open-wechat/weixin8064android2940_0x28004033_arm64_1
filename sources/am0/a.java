package am0;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f4286a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4287b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4288c;

    public a(int i16, boolean z16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 0 : i16;
        z16 = (i17 & 2) != 0 ? true : z16;
        z17 = (i17 & 4) != 0 ? true : z17;
        this.f4286a = i16;
        this.f4287b = z16;
        this.f4288c = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f4286a == aVar.f4286a && this.f4287b == aVar.f4287b && this.f4288c == aVar.f4288c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f4286a) * 31) + Boolean.hashCode(this.f4287b)) * 31) + Boolean.hashCode(this.f4288c);
    }

    public String toString() {
        return "CameraDeviceInfo(cameraCount=" + this.f4286a + ", hasBackCamera=" + this.f4287b + ", hasFrontCamera=" + this.f4288c + ')';
    }
}
