package androidx.exifinterface.media;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f6864a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6865b;

    public e(double d16) {
        this((long) (d16 * 10000.0d), 10000L);
    }

    public String toString() {
        return this.f6864a + "/" + this.f6865b;
    }

    public e(long j16, long j17) {
        if (j17 == 0) {
            this.f6864a = 0L;
            this.f6865b = 1L;
        } else {
            this.f6864a = j16;
            this.f6865b = j17;
        }
    }
}
