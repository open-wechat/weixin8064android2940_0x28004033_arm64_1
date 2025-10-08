package vh0;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f381676a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f381677b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f381678c;

    /* renamed from: d, reason: collision with root package name */
    public final int f381679d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f381680e;

    public f(boolean z16, boolean z17, boolean z18, int i16, boolean z19, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 1) != 0 ? false : z16;
        z17 = (i17 & 2) != 0 ? true : z17;
        z18 = (i17 & 4) != 0 ? false : z18;
        i16 = (i17 & 8) != 0 ? 1080 : i16;
        z19 = (i17 & 16) != 0 ? true : z19;
        this.f381676a = z16;
        this.f381677b = z17;
        this.f381678c = z18;
        this.f381679d = i16;
        this.f381680e = z19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f381676a == fVar.f381676a && this.f381677b == fVar.f381677b && this.f381678c == fVar.f381678c && this.f381679d == fVar.f381679d && this.f381680e == fVar.f381680e;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f381676a) * 31) + Boolean.hashCode(this.f381677b)) * 31) + Boolean.hashCode(this.f381678c)) * 31) + Integer.hashCode(this.f381679d)) * 31) + Boolean.hashCode(this.f381680e);
    }

    public String toString() {
        return "LiveRenderModel(useCamera2=" + this.f381676a + ", defaultFrontCamera=" + this.f381677b + ", useCPUCrop=" + this.f381678c + ", resolution=" + this.f381679d + ", frontMirror=" + this.f381680e + ')';
    }
}
