package c74;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class c implements d, a {

    /* renamed from: a */
    public final long f20224a;

    /* renamed from: b */
    public long f20225b;

    /* renamed from: c */
    public long f20226c;

    /* renamed from: d */
    public long f20227d;

    /* renamed from: e */
    public int f20228e;

    /* renamed from: f */
    public long f20229f;

    /* renamed from: g */
    public long f20230g;

    /* renamed from: h */
    public long f20231h;

    /* renamed from: i */
    public int f20232i;

    /* renamed from: j */
    public long f20233j;

    /* renamed from: k */
    public long f20234k;

    /* renamed from: l */
    public long f20235l;

    /* renamed from: m */
    public int f20236m;

    /* renamed from: n */
    public int f20237n;

    /* renamed from: o */
    public boolean f20238o;

    public c(long j16) {
        this.f20224a = j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final c74.b a() {
        /*
            Method dump skipped, instructions count: 197
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c74.c.a():c74.b");
    }

    @Override // c74.d
    public void b(int i16) {
        this.f20228e = i16;
        long j16 = this.f20226c;
        if (j16 > 0) {
            long j17 = this.f20227d;
            boolean z16 = x8.f182599a;
            this.f20227d = j17 + (System.currentTimeMillis() - j16);
            this.f20226c = 0L;
        }
    }

    @Override // c74.a
    public void c() {
        boolean z16 = x8.f182599a;
        this.f20235l = System.currentTimeMillis();
    }

    @Override // c74.d
    public void d() {
        long j16 = this.f20226c;
        if (j16 > 0) {
            long j17 = this.f20227d;
            boolean z16 = x8.f182599a;
            this.f20227d = j17 + (System.currentTimeMillis() - j16);
            this.f20226c = 0L;
        }
        this.f20238o = true;
    }

    @Override // c74.a
    public void e(long j16) {
    }

    @Override // c74.a
    public void f() {
    }

    @Override // c74.a
    public void g(long j16) {
    }

    @Override // c74.d
    public void h() {
        if (this.f20238o) {
            return;
        }
        this.f20232i++;
        boolean z16 = x8.f182599a;
        this.f20229f = System.currentTimeMillis();
    }

    @Override // c74.a
    public void i(long j16, long j17) {
        boolean z16 = x8.f182599a;
        this.f20234k = System.currentTimeMillis();
    }

    @Override // c74.d
    public void j(int i16, int i17) {
        m2.j("MicroMsg.CdnPlayerReporter", "seek to " + i17, null);
        if (i17 != 0) {
            if (i17 < i16) {
                this.f20236m |= 2;
            } else if (i17 > i16) {
                this.f20236m |= 1;
            }
        }
        g0.INSTANCE.idkeyStat(354L, 4L, 1L, false);
    }

    @Override // c74.d
    public void k() {
        if (this.f20238o) {
            return;
        }
        long j16 = this.f20229f;
        if (j16 > 0) {
            boolean z16 = x8.f182599a;
            this.f20230g = System.currentTimeMillis() - j16;
            this.f20229f = 0L;
        }
    }

    @Override // c74.a
    public void l() {
    }

    @Override // c74.a
    public void m() {
    }

    @Override // c74.a
    public void n() {
    }

    @Override // c74.d
    public void o(boolean z16, String str) {
    }

    @Override // c74.d
    public void onPause() {
        long j16 = this.f20226c;
        if (j16 > 0) {
            long j17 = this.f20227d;
            boolean z16 = x8.f182599a;
            this.f20227d = j17 + (System.currentTimeMillis() - j16);
            this.f20226c = 0L;
        }
    }

    @Override // c74.d
    public void onStart() {
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f20226c = jCurrentTimeMillis;
        if (this.f20225b == 0) {
            this.f20225b = jCurrentTimeMillis;
        }
    }

    @Override // c74.d
    public void onStop() {
        long j16 = this.f20226c;
        if (j16 > 0) {
            long j17 = this.f20227d;
            boolean z16 = x8.f182599a;
            this.f20227d = j17 + (System.currentTimeMillis() - j16);
            this.f20226c = 0L;
        }
        boolean z17 = x8.f182599a;
        this.f20231h = System.currentTimeMillis();
    }

    @Override // c74.a
    public void p() {
    }

    @Override // c74.a
    public void q(int i16) {
    }

    @Override // c74.a
    public void r() {
    }

    @Override // c74.a
    public void s() {
    }

    @Override // c74.d
    public void t(int i16) {
        this.f20237n = Math.max(this.f20237n, i16);
    }

    @Override // c74.d
    public void u() {
    }

    @Override // c74.a
    public void v() {
    }

    @Override // c74.d
    public void w() {
        boolean z16 = x8.f182599a;
        this.f20233j = System.currentTimeMillis();
    }

    @Override // c74.d
    public void x(int i16, long j16, long j17) {
    }

    @Override // c74.a
    public void y() {
    }
}
