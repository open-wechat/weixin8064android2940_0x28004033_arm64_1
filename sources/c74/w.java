package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.autogen.mmdata.rpt.TPVideoPlayReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;
import oh5.f0;

/* loaded from: classes4.dex */
public final class w implements d, a {

    /* renamed from: a, reason: collision with root package name */
    public final TPVideoPlayReportStruct f20291a;

    /* renamed from: b, reason: collision with root package name */
    public final long f20292b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20293c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f20294d;

    /* renamed from: e, reason: collision with root package name */
    public long f20295e;

    /* renamed from: f, reason: collision with root package name */
    public long f20296f;

    /* renamed from: g, reason: collision with root package name */
    public long f20297g;

    /* renamed from: h, reason: collision with root package name */
    public long f20298h;

    /* renamed from: i, reason: collision with root package name */
    public long f20299i;

    /* renamed from: j, reason: collision with root package name */
    public int f20300j;

    /* renamed from: k, reason: collision with root package name */
    public int f20301k;

    /* renamed from: l, reason: collision with root package name */
    public long f20302l;

    /* renamed from: m, reason: collision with root package name */
    public long f20303m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f20304n;

    /* renamed from: o, reason: collision with root package name */
    public long f20305o;

    /* renamed from: p, reason: collision with root package name */
    public String f20306p;

    /* renamed from: q, reason: collision with root package name */
    public int f20307q;

    /* renamed from: r, reason: collision with root package name */
    public int f20308r;

    /* renamed from: s, reason: collision with root package name */
    public long f20309s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f20310t;

    public w(TPVideoPlayReportStruct struct, long j16, int i16) {
        kotlin.jvm.internal.o.g(struct, "struct");
        this.f20291a = struct;
        this.f20292b = j16;
        this.f20293c = i16;
    }

    public void a(String str) {
        StringBuilder sb6 = new StringBuilder("markRequestVideoFlag media id:");
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        sb6.append(tPVideoPlayReportStruct.f58130g);
        sb6.append(" flag:");
        sb6.append(str);
        m2.e("MicroMsg.TPPlayerReporter", sb6.toString(), null);
        tPVideoPlayReportStruct.T = tPVideoPlayReportStruct.b("ReqVideoFlag", str, true);
    }

    @Override // c74.d
    public void b(int i16) {
        StringBuilder sb6 = new StringBuilder("[");
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        sb6.append(tPVideoPlayReportStruct.f58130g);
        sb6.append("]onError: ");
        sb6.append(i16);
        m2.j("MicroMsg.TPPlayerReporter", sb6.toString(), null);
        tPVideoPlayReportStruct.f58135l = i16;
        long j16 = this.f20296f;
        if (j16 > 0) {
            long j17 = this.f20297g;
            boolean z16 = x8.f182599a;
            this.f20297g = j17 + (System.currentTimeMillis() - j16);
            this.f20296f = 0L;
        }
        z();
    }

    @Override // c74.a
    public void c() {
        boolean z16 = x8.f182599a;
        this.f20309s = System.currentTimeMillis();
    }

    @Override // c74.d
    public void d() {
        StringBuilder sb6 = new StringBuilder("[");
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        sb6.append(tPVideoPlayReportStruct.f58130g);
        sb6.append("]onCompleted");
        m2.j("MicroMsg.TPPlayerReporter", sb6.toString(), null);
        if (tPVideoPlayReportStruct.V <= 0) {
            long j16 = this.f20296f;
            if (j16 > 0) {
                long j17 = this.f20297g;
                boolean z16 = x8.f182599a;
                this.f20297g = j17 + (System.currentTimeMillis() - j16);
                this.f20296f = 0L;
            }
            z();
        }
    }

    @Override // c74.a
    public void e(long j16) {
        long jD = w4.d(a3.f181960a);
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        tPVideoPlayReportStruct.f58140q = jD;
        tPVideoPlayReportStruct.f58141r = j16 - this.f20309s;
    }

    @Override // c74.a
    public void f() {
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        tPVideoPlayReportStruct.f58143t = 0L;
        long j16 = this.f20309s;
        boolean z16 = x8.f182599a;
        tPVideoPlayReportStruct.f58142s = System.currentTimeMillis() - j16;
        u uVar = u.f20288a;
        String str = tPVideoPlayReportStruct.f58130g;
        kotlin.jvm.internal.o.f(str, "getMediaId(...)");
        uVar.e(new j(tPVideoPlayReportStruct.S, str));
    }

    @Override // c74.a
    public void g(long j16) {
        m2.j("MicroMsg.TPPlayerReporter", "onDownloadProgress", null);
        u uVar = u.f20288a;
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        String str = tPVideoPlayReportStruct.f58130g;
        kotlin.jvm.internal.o.f(str, "getMediaId(...)");
        uVar.e(new m(tPVideoPlayReportStruct.S, str, Long.valueOf(j16)));
    }

    @Override // c74.d
    public void h() {
        f0 f0Var;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f20298h = jCurrentTimeMillis;
        boolean z17 = jCurrentTimeMillis - this.f20302l < 300;
        this.f20304n = z17;
        if (!z17) {
            this.f20300j++;
        }
        u uVar = u.f20288a;
        String str = this.f20291a.f58130g;
        kotlin.jvm.internal.o.f(str, "getMediaId(...)");
        MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = uVar.a(str);
        if (momentsVideoDownloadSourceStructA != null) {
            m2.j("MicroMsg.SnsVideoDownloadReporter", "setVideoLoading >> " + str + ", " + momentsVideoDownloadSourceStructA.O, null);
            momentsVideoDownloadSourceStructA.O = momentsVideoDownloadSourceStructA.O + 1;
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.SnsVideoDownloadReporter", "setVideoLoadingCount >> " + str + ", but data is no find", null);
        }
    }

    @Override // c74.a
    public void i(long j16, long j17) {
        boolean z16 = x8.f182599a;
        long jMax = Math.max(System.currentTimeMillis() - this.f20309s, 0L);
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        tPVideoPlayReportStruct.f58147x = jMax;
        tPVideoPlayReportStruct.f58148y = j16;
        tPVideoPlayReportStruct.f58149z = j17;
        tPVideoPlayReportStruct.B = 1L;
    }

    @Override // c74.d
    public void j(int i16, int i17) {
        m2.j("MicroMsg.TPPlayerReporter", "[" + this.f20291a.f58130g + "]onSeek: " + i17, null);
        this.f20301k = this.f20301k + 1;
        this.f20304n = false;
        boolean z16 = x8.f182599a;
        this.f20302l = System.currentTimeMillis();
    }

    @Override // c74.d
    public void k() {
        long j16 = this.f20298h;
        if (j16 > 0) {
            if (!this.f20304n) {
                long j17 = this.f20299i;
                boolean z16 = x8.f182599a;
                this.f20299i = j17 + (System.currentTimeMillis() - j16);
            }
            this.f20298h = 0L;
        }
        this.f20304n = false;
    }

    @Override // c74.a
    public void l() {
        m2.s("MicroMsg.TPPlayerReporter", "onRequestAllData", null);
    }

    @Override // c74.a
    public void m() {
        this.f20291a.f58133j = 5L;
    }

    @Override // c74.a
    public void n() {
    }

    @Override // c74.d
    public void o(boolean z16, String str) {
        m2.j("MicroMsg.TPPlayerReporter", "[" + this.f20291a.f58130g + "]onPrepare: isOnline=" + z16 + ", path=" + str, null);
        this.f20306p = str;
        this.f20310t = z16;
        boolean z17 = x8.f182599a;
        this.f20305o = System.currentTimeMillis();
    }

    @Override // c74.d
    public void onPause() {
        m2.j("MicroMsg.TPPlayerReporter", "[" + this.f20291a.f58130g + "]onPause", null);
        long j16 = this.f20296f;
        if (j16 > 0) {
            long j17 = this.f20297g;
            boolean z16 = x8.f182599a;
            this.f20297g = j17 + (System.currentTimeMillis() - j16);
            this.f20296f = 0L;
        }
    }

    @Override // c74.d
    public void onStart() {
        m2.j("MicroMsg.TPPlayerReporter", "[" + this.f20291a.f58130g + "]onStart", null);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f20296f = jCurrentTimeMillis;
        if (this.f20295e == 0) {
            this.f20295e = jCurrentTimeMillis;
        }
    }

    @Override // c74.d
    public void onStop() {
        StringBuilder sb6 = new StringBuilder("[");
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        sb6.append(tPVideoPlayReportStruct.f58130g);
        sb6.append("]onStop");
        m2.j("MicroMsg.TPPlayerReporter", sb6.toString(), null);
        long j16 = this.f20296f;
        if (j16 > 0) {
            long j17 = this.f20297g;
            boolean z16 = x8.f182599a;
            this.f20297g = j17 + (System.currentTimeMillis() - j16);
            this.f20296f = 0L;
        }
        if (tPVideoPlayReportStruct.f58133j != 5) {
            if (this.f20309s <= 0) {
                tPVideoPlayReportStruct.f58133j = 3L;
            } else if (this.f20310t) {
                tPVideoPlayReportStruct.f58133j = 1L;
            } else {
                tPVideoPlayReportStruct.f58133j = 2L;
            }
        }
        z();
    }

    @Override // c74.a
    public void p() {
    }

    @Override // c74.a
    public void q(int i16) {
        long j16 = i16;
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        tPVideoPlayReportStruct.f58143t = j16;
        long j17 = this.f20309s;
        boolean z16 = x8.f182599a;
        tPVideoPlayReportStruct.f58142s = System.currentTimeMillis() - j17;
    }

    @Override // c74.a
    public void r() {
        this.f20291a.A = 0;
    }

    @Override // c74.a
    public void s() {
    }

    @Override // c74.d
    public void t(int i16) {
    }

    @Override // c74.d
    public void u() {
        m2.j("MicroMsg.TPPlayerReporter", "[" + this.f20291a.f58130g + "]onSeekCompleted", null);
        long j16 = this.f20302l;
        if (j16 >= 0) {
            long j17 = this.f20303m;
            boolean z16 = x8.f182599a;
            this.f20303m = j17 + (System.currentTimeMillis() - j16);
        }
    }

    @Override // c74.a
    public void v() {
        this.f20291a.A = 2;
    }

    @Override // c74.d
    public void w() {
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        if (tPVideoPlayReportStruct.f58137n > 0 || this.f20305o <= 0) {
            return;
        }
        m2.j("MicroMsg.TPPlayerReporter", "[" + tPVideoPlayReportStruct.f58130g + "]onFirstVideoFrame", null);
        long j16 = this.f20305o;
        boolean z16 = x8.f182599a;
        tPVideoPlayReportStruct.f58137n = System.currentTimeMillis() - j16;
    }

    @Override // c74.d
    public void x(int i16, long j16, long j17) {
        int i17 = 0;
        if (i16 == 203) {
            int i18 = (int) j16;
            if (i18 == 1) {
                i17 = 2;
            } else if (i18 == 2) {
                i17 = 1;
            }
            this.f20307q = i17;
            return;
        }
        if (i16 != 204) {
            return;
        }
        int i19 = (int) j16;
        if (i19 == 101) {
            i17 = 2;
        } else if (i19 == 102) {
            i17 = 1;
        }
        this.f20308r = i17;
    }

    @Override // c74.a
    public void y() {
    }

    public final void z() {
        StringBuilder sb6 = new StringBuilder("[");
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f20291a;
        sb6.append(tPVideoPlayReportStruct.f58130g);
        sb6.append("]report: enter=");
        long j16 = this.f20292b;
        sb6.append(j16);
        m2.j("MicroMsg.TPPlayerReporter", sb6.toString(), null);
        if (this.f20294d) {
            return;
        }
        boolean z16 = true;
        this.f20294d = true;
        boolean z17 = x8.f182599a;
        tPVideoPlayReportStruct.f58126d = System.currentTimeMillis() - j16;
        int i16 = this.f20300j;
        if (i16 > 0) {
            tPVideoPlayReportStruct.f58139p = this.f20299i / i16;
            tPVideoPlayReportStruct.f58138o = i16;
        }
        tPVideoPlayReportStruct.f58134k = this.f20297g;
        int i17 = this.f20301k;
        if (i17 > 0) {
            tPVideoPlayReportStruct.N = i17;
            tPVideoPlayReportStruct.O = this.f20303m / i17;
        }
        tPVideoPlayReportStruct.f58136m = Math.max(this.f20295e - this.f20305o, 0L);
        tPVideoPlayReportStruct.f58128e = this.f20293c;
        tPVideoPlayReportStruct.I = this.f20308r;
        tPVideoPlayReportStruct.K = this.f20307q;
        tPVideoPlayReportStruct.Y = System.currentTimeMillis();
        f fVar = f.f20241a;
        String str = tPVideoPlayReportStruct.f58130g;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        int iIntValue = -1;
        if (!z16) {
            HashMap map = f.f20242b;
            Integer num = (Integer) map.get(str);
            if (num == null) {
                num = -1;
            }
            iIntValue = num.intValue();
            map.remove(str);
            m2.j("MicroMsg.SnsPredictDataReport", "getPredictStatusToReport >> " + str + ", " + iIntValue, null);
        }
        tPVideoPlayReportStruct.f58125c0 = iIntValue;
        kotlinx.coroutines.l.d(h2.f293122d, p1.f293214a, null, new v(this, null), 2, null);
    }
}
