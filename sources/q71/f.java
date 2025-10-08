package q71;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import t8.p0;

/* loaded from: classes15.dex */
public final class f extends g9.e {

    /* renamed from: g, reason: collision with root package name */
    public final h9.e f333565g;

    /* renamed from: h, reason: collision with root package name */
    public final int f333566h;

    /* renamed from: i, reason: collision with root package name */
    public final float f333567i;

    /* renamed from: j, reason: collision with root package name */
    public final long f333568j;

    /* renamed from: k, reason: collision with root package name */
    public final long f333569k;

    /* renamed from: l, reason: collision with root package name */
    public int f333570l;

    /* renamed from: m, reason: collision with root package name */
    public int f333571m;

    /* renamed from: n, reason: collision with root package name */
    public volatile double f333572n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(p0 group, int[] tracks, h9.e bandwidthMeter, int i16, long j16, long j17, long j18, float f16) {
        super(group, Arrays.copyOf(tracks, tracks.length));
        o.g(group, "group");
        o.g(tracks, "tracks");
        o.g(bandwidthMeter, "bandwidthMeter");
        this.f333565g = bandwidthMeter;
        this.f333566h = i16;
        this.f333567i = f16;
        this.f333572n = -1.0d;
        this.f333568j = j16 * 1000;
        this.f333569k = j17 * 1000;
        a aVar = bandwidthMeter instanceof a ? (a) bandwidthMeter : null;
        if (aVar != null) {
            aVar.f333545g = -1L;
        }
        this.f333570l = g(-1L);
        this.f333571m = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    @Override // g9.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r10) {
        /*
            r9 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            int r2 = r9.f333570l
            int r3 = r9.g(r0)
            r9.f333570l = r3
            r4 = 0
            java.lang.String r5 = "MicroMsg.AdavanceTrackSelection"
            if (r3 == r2) goto L7b
            boolean r0 = r9.f(r2, r0)
            if (r0 != 0) goto L74
            com.google.android.exoplayer2.Format[] r0 = r9.f236813d
            r1 = r0[r2]
            int r3 = r9.f333570l
            r0 = r0[r3]
            int r0 = r0.f25705e
            int r1 = r1.f25705e
            java.lang.String r3 = ", bufferedDurationUs = "
            if (r0 <= r1) goto L51
            long r6 = r9.f333568j
            int r8 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r8 >= 0) goto L51
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[TRACE_ADAPTIVE] updateSelectedTrack < selectIndex = "
            r0.<init>(r1)
            int r1 = r9.f333570l
            r0.append(r1)
            r0.append(r3)
            r0.append(r10)
            java.lang.String r10 = ", min = "
            r0.append(r10)
            r0.append(r6)
            java.lang.String r10 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r4)
            r9.f333570l = r2
            goto L74
        L51:
            if (r0 >= r1) goto L74
            long r0 = r9.f333569k
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 < 0) goto L74
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[TRACE_ADAPTIVE] updateSelectedTrack > selectIndex = "
            r0.<init>(r1)
            int r1 = r9.f333570l
            r0.append(r1)
            r0.append(r3)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r4)
            r9.f333570l = r2
        L74:
            int r10 = r9.f333570l
            if (r10 == r2) goto L7b
            r10 = 3
            r9.f333571m = r10
        L7b:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "[TRACE_ADAPTIVE] updateSelectedTrack selectIndex = "
            r10.<init>(r11)
            int r11 = r9.f333570l
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q71.f.a(long):void");
    }

    @Override // g9.m
    public Object b() {
        return null;
    }

    @Override // g9.m
    public int c() {
        return this.f333571m;
    }

    public final int g(long j16) {
        long jC = this.f333565g.c();
        double d16 = this.f333572n;
        long j17 = (Double.isNaN(d16) || 0.0d >= d16) ? jC == -1 ? this.f333566h : (long) (jC * this.f333567i) : (long) d16;
        m2.j("MicroMsg.AdavanceTrackSelection", "[TRACE_ADAPTIVE] determineIdealSelectedIndex bitrateEstimate = " + jC + ", effectiveBitrate = " + j17, null);
        int i16 = this.f236811b;
        int i17 = 0;
        for (int i18 = 0; i18 < i16; i18++) {
            if (j16 == -1 || !f(i18, j16)) {
                if (this.f236813d[i18].f25705e <= j17) {
                    return i18;
                }
                i17 = i18;
            }
        }
        return i17;
    }

    @Override // g9.m
    public int getSelectedIndex() {
        return this.f333570l;
    }
}
