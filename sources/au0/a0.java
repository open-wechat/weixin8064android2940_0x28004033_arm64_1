package au0;

/* loaded from: classes10.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f9183a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9184b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9185c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9186d;

    public a0(int i16, long j16, String threadName, int i17) {
        kotlin.jvm.internal.o.g(threadName, "threadName");
        this.f9183a = i16;
        this.f9184b = j16;
        this.f9185c = threadName;
        this.f9186d = i17;
    }

    public String toString() {
        return z.a(h0.f9208f, this.f9184b, "yyyy-MM-dd HH:mm:ss.SSSSSS") + ", " + this.f9183a + " @" + this.f9185c + '[' + this.f9186d + ']';
    }
}
