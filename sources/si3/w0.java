package si3;

/* loaded from: classes5.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public int f356646a;

    /* renamed from: b, reason: collision with root package name */
    public int f356647b;

    /* renamed from: c, reason: collision with root package name */
    public int f356648c;

    /* renamed from: d, reason: collision with root package name */
    public int f356649d;

    public w0(int i16, int i17, int i18, int i19, int i26, kotlin.jvm.internal.i iVar) {
        i16 = (i26 & 1) != 0 ? 0 : i16;
        i17 = (i26 & 2) != 0 ? 0 : i17;
        i18 = (i26 & 4) != 0 ? 0 : i18;
        i19 = (i26 & 8) != 0 ? 0 : i19;
        this.f356646a = i16;
        this.f356647b = i17;
        this.f356648c = i18;
        this.f356649d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f356646a == w0Var.f356646a && this.f356647b == w0Var.f356647b && this.f356648c == w0Var.f356648c && this.f356649d == w0Var.f356649d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f356646a) * 31) + Integer.hashCode(this.f356647b)) * 31) + Integer.hashCode(this.f356648c)) * 31) + Integer.hashCode(this.f356649d);
    }

    public String toString() {
        return "VideoFrameInfo(width=" + this.f356646a + ", height=" + this.f356647b + ", rowStride=" + this.f356648c + ", pixelStride=" + this.f356649d + ')';
    }
}
