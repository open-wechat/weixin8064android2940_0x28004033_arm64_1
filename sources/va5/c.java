package va5;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f380701a;

    /* renamed from: b, reason: collision with root package name */
    public final String f380702b;

    /* renamed from: c, reason: collision with root package name */
    public final int f380703c;

    /* renamed from: d, reason: collision with root package name */
    public final int f380704d;

    public c(long j16, String mimeType, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(mimeType, "mimeType");
        this.f380701a = j16;
        this.f380702b = mimeType;
        int i16 = wa5.g.f390239c;
        this.f380703c = (int) (j16 >> 32);
        this.f380704d = wa5.g.b(j16);
    }

    public final String a() {
        return "(" + this.f380703c + 'x' + this.f380704d + ",'" + this.f380702b + "')";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return wa5.g.a(this.f380701a, cVar.f380701a) && kotlin.jvm.internal.o.b(this.f380702b, cVar.f380702b);
    }

    public int hashCode() {
        int i16 = wa5.g.f390239c;
        return (Long.hashCode(this.f380701a) * 31) + this.f380702b.hashCode();
    }

    public String toString() {
        return "ImageInfo(size=" + this.f380703c + 'x' + this.f380704d + ", mimeType='" + this.f380702b + "')";
    }
}
