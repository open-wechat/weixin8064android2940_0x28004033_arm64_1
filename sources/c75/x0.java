package c75;

/* loaded from: classes2.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final c f20472a;

    /* renamed from: b, reason: collision with root package name */
    public final long f20473b;

    /* renamed from: c, reason: collision with root package name */
    public int f20474c;

    public x0(c convertData, long j16, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 2) != 0 ? fp.d.a() : j16;
        kotlin.jvm.internal.o.g(convertData, "convertData");
        this.f20472a = convertData;
        this.f20473b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return kotlin.jvm.internal.o.b(this.f20472a, x0Var.f20472a) && this.f20473b == x0Var.f20473b;
    }

    public int hashCode() {
        return (this.f20472a.hashCode() * 31) + Long.hashCode(this.f20473b);
    }

    public String toString() {
        return "WxRVDataItem(convertData=" + this.f20472a + ", exposeTimestamp=" + this.f20473b + ')';
    }
}
