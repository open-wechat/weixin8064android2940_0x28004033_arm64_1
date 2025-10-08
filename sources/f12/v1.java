package f12;

import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f225606a;

    /* renamed from: b, reason: collision with root package name */
    public long f225607b;

    /* renamed from: c, reason: collision with root package name */
    public long f225608c;

    /* renamed from: d, reason: collision with root package name */
    public long f225609d;

    /* renamed from: e, reason: collision with root package name */
    public long f225610e;

    /* renamed from: f, reason: collision with root package name */
    public int f225611f;

    /* renamed from: g, reason: collision with root package name */
    public int f225612g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f225613h = new int[5];

    /* renamed from: i, reason: collision with root package name */
    public final int[] f225614i = new int[5];

    /* renamed from: j, reason: collision with root package name */
    public final long f225615j;

    public v1(int i16) {
        this.f225606a = i16;
        int i17 = 1000 / i16;
        this.f225615j = TimeUnit.SECONDS.toNanos(1L) / i16;
    }

    public final void a(int i16) {
        int[] iArr = this.f225614i;
        int[] iArr2 = this.f225613h;
        if (i16 >= 42) {
            iArr2[4] = iArr2[4] + 1;
            iArr[4] = iArr[4] + i16;
            return;
        }
        if (i16 >= 24) {
            iArr2[3] = iArr2[3] + 1;
            iArr[3] = iArr[3] + i16;
            return;
        }
        if (i16 >= 9) {
            iArr2[2] = iArr2[2] + 1;
            iArr[2] = iArr[2] + i16;
        } else {
            if (i16 >= 2) {
                iArr2[1] = iArr2[1] + 1;
                iArr[1] = iArr[1] + i16;
                return;
            }
            iArr2[0] = iArr2[0] + 1;
            int i17 = iArr[0];
            if (i16 < 0) {
                i16 = 0;
            }
            iArr[0] = i17 + i16;
        }
    }

    public final int b() {
        long millis = TimeUnit.NANOSECONDS.toMillis(this.f225609d - this.f225610e);
        int iB = fi5.d.b(millis > 0 ? (this.f225611f * 1000.0f) / millis : 0.0f);
        int i16 = this.f225606a;
        return i16 > iB ? iB : i16;
    }
}
