package im0;

import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.List;
import java.util.PriorityQueue;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f270842a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f270843b;

    /* renamed from: d, reason: collision with root package name */
    public final long f270845d;

    /* renamed from: g, reason: collision with root package name */
    public final PriorityQueue f270848g;

    /* renamed from: h, reason: collision with root package name */
    public final List f270849h;

    /* renamed from: i, reason: collision with root package name */
    public final int f270850i;

    /* renamed from: j, reason: collision with root package name */
    public final int f270851j;

    /* renamed from: c, reason: collision with root package name */
    public long f270844c = -1;

    /* renamed from: e, reason: collision with root package name */
    public final t0.b f270846e = new t0.b();

    /* renamed from: f, reason: collision with root package name */
    public final t0.b f270847f = new t0.b();

    /* renamed from: k, reason: collision with root package name */
    public final int f270852k = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_remuxer_vfr_threshold, 10);

    public c(String str, int i16, long j16, boolean z16) {
        boolean z17;
        this.f270842a = j16;
        this.f270843b = z16;
        this.f270845d = -1L;
        double[] dArr = {0.0d, 0.0d, 0.0d};
        this.f270849h = ph5.n0.B0(um0.f.a(str, dArr, Integer.MAX_VALUE));
        int i17 = (int) dArr[2];
        this.f270850i = i17;
        this.f270851j = i16 <= 0 ? i17 : i16;
        g0 g0Var = g0.INSTANCE;
        g0Var.z(986L, 114L);
        g0Var.B(986L, 115L, (long) dArr[2]);
        g0Var.B(986L, 116L, (long) (dArr[1] - dArr[0]));
        int i18 = 0;
        while (true) {
            if (i18 >= 3) {
                z17 = true;
                break;
            }
            if (!(dArr[i18] > 0.0d)) {
                z17 = false;
                break;
            }
            i18++;
        }
        if (z17 && (!this.f270849h.isEmpty())) {
            this.f270845d = ((Number) ph5.n0.g0(this.f270849h)).longValue();
        }
        double d16 = dArr[0];
        double d17 = dArr[1];
        this.f270848g = new PriorityQueue(Math.max(this.f270849h.size(), 11), b.f270841d);
        vs4.c.a();
        if (this.f270850i <= this.f270851j) {
            m2.j("DecodeHelper", "use PassthroughDecodeStrategy", null);
            a(new p());
        } else {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_remuxer_vfr_max_process_frame_count, 3660);
            List list = this.f270849h;
            if (list.size() > iSa && !com.tencent.mm.plugin.sight.base.c.d() && !com.tencent.mm.plugin.sight.base.c.c(false, this.f270843b)) {
                m2.j("DecodeHelper", "use CfrDecodeStrategy", null);
                a(new a());
            } else if (list.size() <= iSa) {
                m2.j("DecodeHelper", "use VfrDecodeStrategy", null);
                a(new r());
            } else {
                m2.j("DecodeHelper", "use SimpleVfrDecodeStrategy", null);
                a(new q());
            }
        }
        m2.j("DecodeHelper", "init decode helper, inFPS = " + this.f270850i + ", outFPS = " + this.f270851j + ", minFps:" + d16 + ", maxFps:" + d17 + ", vfrThreshold:" + this.f270852k + ", valid frames = " + this.f270846e.f360074f + ", lastPts:" + this.f270845d + ", frames.size:" + this.f270849h.size(), null);
    }

    public final void a(d strategy) {
        kotlin.jvm.internal.o.g(strategy, "strategy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        strategy.a(this.f270842a, this.f270849h, this.f270850i, this.f270851j, this.f270846e, this.f270847f);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (strategy instanceof p) {
            g0 g0Var = g0.INSTANCE;
            g0Var.z(986L, 105L);
            g0Var.B(986L, 108L, jCurrentTimeMillis2);
        } else if (strategy instanceof a) {
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.z(986L, 107L);
            g0Var2.B(986L, 112L, jCurrentTimeMillis2);
        } else if (strategy instanceof r) {
            g0 g0Var3 = g0.INSTANCE;
            g0Var3.z(986L, 106L);
            g0Var3.B(986L, 110L, jCurrentTimeMillis2);
        } else if (strategy instanceof q) {
            g0 g0Var4 = g0.INSTANCE;
            g0Var4.z(986L, 149L);
            g0Var4.B(986L, 150L, jCurrentTimeMillis2);
        }
        this.f270844c = -1L;
    }
}
