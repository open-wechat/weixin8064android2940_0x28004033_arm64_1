package g9;

import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import t8.p0;

/* loaded from: classes15.dex */
public class b extends e {

    /* renamed from: g, reason: collision with root package name */
    public final h9.e f236803g;

    /* renamed from: h, reason: collision with root package name */
    public final int f236804h;

    /* renamed from: i, reason: collision with root package name */
    public final long f236805i;

    /* renamed from: j, reason: collision with root package name */
    public final long f236806j;

    /* renamed from: k, reason: collision with root package name */
    public final float f236807k;

    /* renamed from: l, reason: collision with root package name */
    public int f236808l;

    /* renamed from: m, reason: collision with root package name */
    public int f236809m;

    public b(p0 p0Var, int[] iArr, h9.e eVar, int i16, long j16, long j17, long j18, float f16) {
        super(p0Var, iArr);
        this.f236803g = eVar;
        this.f236804h = i16;
        this.f236805i = j16 * 1000;
        this.f236806j = j17 * 1000;
        this.f236807k = f16;
        this.f236808l = g(Long.MIN_VALUE);
        this.f236809m = 1;
    }

    @Override // g9.m
    public void a(long j16) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i16 = this.f236808l;
        int iG = g(jElapsedRealtime);
        this.f236808l = iG;
        if (iG == i16) {
            return;
        }
        if (!f(i16, jElapsedRealtime)) {
            Format[] formatArr = this.f236813d;
            Format format = formatArr[i16];
            int i17 = formatArr[this.f236808l].f25705e;
            int i18 = format.f25705e;
            if (i17 > i18 && j16 < this.f236805i) {
                this.f236808l = i16;
            } else if (i17 < i18 && j16 >= this.f236806j) {
                this.f236808l = i16;
            }
        }
        if (this.f236808l != i16) {
            this.f236809m = 3;
        }
    }

    @Override // g9.m
    public Object b() {
        return null;
    }

    @Override // g9.m
    public int c() {
        return this.f236809m;
    }

    public final int g(long j16) {
        long jC = this.f236803g.c();
        long j17 = jC == -1 ? this.f236804h : (long) (jC * this.f236807k);
        int i16 = 0;
        for (int i17 = 0; i17 < this.f236811b; i17++) {
            if (j16 == Long.MIN_VALUE || !f(i17, j16)) {
                if (this.f236813d[i17].f25705e <= j17) {
                    return i17;
                }
                i16 = i17;
            }
        }
        return i16;
    }

    @Override // g9.m
    public int getSelectedIndex() {
        return this.f236808l;
    }
}
