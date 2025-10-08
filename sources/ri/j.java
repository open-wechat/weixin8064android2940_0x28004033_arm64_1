package ri;

import android.os.SystemClock;
import android.view.FrameMetrics;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class j {

    /* renamed from: d, reason: collision with root package name */
    public float f346045d;

    /* renamed from: e, reason: collision with root package name */
    public float f346046e;

    /* renamed from: f, reason: collision with root package name */
    public float f346047f;

    /* renamed from: g, reason: collision with root package name */
    public long f346048g;

    /* renamed from: h, reason: collision with root package name */
    public String f346049h;

    /* renamed from: j, reason: collision with root package name */
    public final qi.e f346051j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ m f346052k;

    /* renamed from: a, reason: collision with root package name */
    public final long[] f346042a = new long[i.values().length];

    /* renamed from: b, reason: collision with root package name */
    public final int[] f346043b = new int[h.values().length];

    /* renamed from: c, reason: collision with root package name */
    public final int[] f346044c = new int[h.values().length];

    /* renamed from: i, reason: collision with root package name */
    public int f346050i = 0;

    public j(m mVar, qi.e eVar) {
        this.f346052k = mVar;
        this.f346051j = eVar;
    }

    public void a(String str, FrameMetrics frameMetrics, float f16, float f17) {
        long[] jArr;
        String str2 = this.f346049h;
        if (str2 != null && !str2.equals(str)) {
            b();
        }
        if (!(this.f346051j.b() && frameMetrics.getMetric(9) == 1) && f16 >= (f17 / 60.0f) * r3.d()) {
            if (this.f346050i == 0) {
                this.f346048g = SystemClock.uptimeMillis();
            }
            int i16 = 0;
            while (true) {
                jArr = this.f346042a;
                if (i16 > 8) {
                    break;
                }
                jArr[i16] = jArr[i16] + frameMetrics.getMetric(i.f346040e[i16]);
                i16++;
            }
            if (m.f346062w >= 31) {
                jArr[9] = jArr[9] + frameMetrics.getMetric(12);
            }
            this.f346045d += f16;
            int iRound = Math.round(f16);
            long j16 = iRound;
            m mVar = this.f346052k;
            long j17 = mVar.f346070n;
            int[] iArr = this.f346044c;
            int[] iArr2 = this.f346043b;
            if (j16 >= j17) {
                iArr2[4] = iArr2[4] + 1;
                iArr[4] = iArr[4] + iRound;
            } else if (j16 >= mVar.f346071o) {
                iArr2[3] = iArr2[3] + 1;
                iArr[3] = iArr[3] + iRound;
            } else if (j16 >= mVar.f346072p) {
                iArr2[2] = iArr2[2] + 1;
                iArr[2] = iArr[2] + iRound;
            } else if (j16 >= mVar.f346073q) {
                iArr2[1] = iArr2[1] + 1;
                iArr[1] = iArr[1] + iRound;
            } else {
                iArr2[0] = iArr2[0] + 1;
                iArr[0] = iArr[0] + Math.max(iRound, 0);
            }
            this.f346046e += f17;
            this.f346047f += Math.max(frameMetrics.getMetric(8), 1.0E9f / f17);
            this.f346050i++;
            this.f346049h = str;
            if (SystemClock.uptimeMillis() - this.f346048g >= r3.c()) {
                b();
            }
        }
    }

    public void b() {
        long[] jArr;
        int i16 = this.f346050i;
        if (i16 > 0) {
            this.f346045d /= i16;
            this.f346046e /= i16;
            this.f346047f /= i16;
            int i17 = 0;
            while (true) {
                jArr = this.f346042a;
                if (i17 >= jArr.length) {
                    break;
                }
                jArr[i17] = jArr[i17] / this.f346050i;
                i17++;
            }
            this.f346051j.a(this.f346049h, jArr, this.f346043b, this.f346044c, this.f346045d, this.f346046e, 1.0E9f / this.f346047f);
        }
        this.f346045d = 0.0f;
        this.f346046e = 0.0f;
        this.f346047f = 0.0f;
        this.f346050i = 0;
        Arrays.fill(this.f346042a, 0L);
        Arrays.fill(this.f346043b, 0);
        Arrays.fill(this.f346044c, 0);
    }
}
