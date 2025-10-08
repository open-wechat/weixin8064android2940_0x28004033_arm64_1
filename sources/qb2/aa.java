package qb2;

import com.tencent.mm.autogen.mmdata.rpt.LivePlayReportStruct;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.gy1;

/* loaded from: classes3.dex */
public final class aa {

    /* renamed from: b, reason: collision with root package name */
    public static long f334161b;

    /* renamed from: c, reason: collision with root package name */
    public static int f334162c;

    /* renamed from: d, reason: collision with root package name */
    public static gy1 f334163d;

    /* renamed from: e, reason: collision with root package name */
    public static int f334164e;

    /* renamed from: a, reason: collision with root package name */
    public static final aa f334160a = new aa();

    /* renamed from: f, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.e4 f334165f = new com.tencent.mm.sdk.platformtools.e4("FinderLiveReporterTimer", (com.tencent.mm.sdk.platformtools.d4) z9.f335193d, true);

    public final void a(boolean z16) {
        LinkedList linkedList;
        long jCurrentTimeMillis = System.currentTimeMillis() - f334161b;
        synchronized (sh0.w.f356154a) {
            linkedList = new LinkedList(sh0.w.f356155b);
        }
        f334161b = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveReporter", "doLivePlayReport qosInfoQueue.size:" + linkedList.size() + " liveStarted:" + z16, null);
        if (com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
            return;
        }
        LivePlayReportStruct livePlayReportStruct = new LivePlayReportStruct();
        livePlayReportStruct.L = jCurrentTimeMillis / 1000;
        long j16 = 2;
        livePlayReportStruct.K = 2L;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            vh0.e eVar = (vh0.e) it.next();
            if (com.tencent.mm.sdk.platformtools.x8.K0(livePlayReportStruct.f55798d)) {
                livePlayReportStruct.f55798d = livePlayReportStruct.b("LiveId", String.valueOf(eVar.f381650a), true);
            }
            if (livePlayReportStruct.f55799e == 0) {
                livePlayReportStruct.f55799e = eVar.f381655f;
            }
            if (livePlayReportStruct.f55800f == 0) {
                livePlayReportStruct.f55800f = eVar.f381656g;
            }
            if (livePlayReportStruct.f55811q == 0) {
                livePlayReportStruct.f55811q = eVar.f381667r;
            }
            if (livePlayReportStruct.f55817w == 0) {
                livePlayReportStruct.f55817w = eVar.f381672w;
            }
            if (livePlayReportStruct.A == 0) {
                livePlayReportStruct.A = eVar.A;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(livePlayReportStruct.B)) {
                String str = eVar.B;
                if (str == null) {
                    str = "";
                }
                livePlayReportStruct.B = livePlayReportStruct.b("CdnSvrIp", str, true);
            }
            if (livePlayReportStruct.C == 0) {
                livePlayReportStruct.C = eVar.C;
            }
            if (livePlayReportStruct.O == 0) {
                int i16 = eVar.f381651b;
                livePlayReportStruct.O = i16 == 1 ? 1L : i16 == 0 ? j16 : 0L;
            }
            livePlayReportStruct.N = eVar.f381654e;
            int i17 = eVar.f381652c;
            livePlayReportStruct.M = i17 != 1 ? i17 == 1 ? j16 : 0L : 1L;
            livePlayReportStruct.f55801g += eVar.f381657h;
            livePlayReportStruct.f55802h += eVar.f381658i;
            livePlayReportStruct.f55803i += eVar.f381659j;
            livePlayReportStruct.f55804j += eVar.f381660k;
            livePlayReportStruct.f55805k += eVar.f381661l;
            livePlayReportStruct.f55808n += eVar.f381664o;
            livePlayReportStruct.f55813s += eVar.f381669t;
            livePlayReportStruct.f55818x += eVar.f381673x;
            livePlayReportStruct.f55819y += eVar.f381674y;
            livePlayReportStruct.f55820z += eVar.f381675z;
            livePlayReportStruct.D = livePlayReportStruct.b("CpuUsageProcess", livePlayReportStruct.D + ((long) eVar.D), true);
            livePlayReportStruct.E = livePlayReportStruct.b("CpuUsageDevice", livePlayReportStruct.E + ((long) eVar.E), true);
            livePlayReportStruct.f55806l = livePlayReportStruct.f55806l + ((long) eVar.f381662m);
            livePlayReportStruct.f55807m = livePlayReportStruct.f55807m + ((long) eVar.f381663n);
            livePlayReportStruct.f55809o = livePlayReportStruct.f55809o + ((long) eVar.f381665p);
            livePlayReportStruct.f55810p += eVar.f381666q;
            livePlayReportStruct.f55814t = eVar.f381670u;
            livePlayReportStruct.f55815u += eVar.f381671v;
            long j17 = livePlayReportStruct.f55812r;
            long j18 = eVar.f381668s;
            if (j17 < j18) {
                j17 = j18;
            }
            livePlayReportStruct.f55812r = j17;
            long j19 = livePlayReportStruct.f55803i;
            long j26 = eVar.f381659j;
            livePlayReportStruct.G = j19 < j26 ? j26 : j19;
            long j27 = livePlayReportStruct.f55804j;
            long j28 = eVar.f381660k;
            livePlayReportStruct.I = j27 < j28 ? j28 : j27;
            if (j19 > j26) {
                j19 = j26;
            }
            livePlayReportStruct.H = j19;
            if (j27 > j28) {
                j27 = j28;
            }
            livePlayReportStruct.I = j27;
            j16 = 2;
        }
        livePlayReportStruct.F = f334162c;
        livePlayReportStruct.f55801g = (long) (livePlayReportStruct.f55801g / linkedList.size());
        livePlayReportStruct.f55802h = (long) (livePlayReportStruct.f55802h / linkedList.size());
        livePlayReportStruct.f55803i = (long) (livePlayReportStruct.f55803i / linkedList.size());
        livePlayReportStruct.f55804j = (long) (livePlayReportStruct.f55804j / linkedList.size());
        livePlayReportStruct.f55805k = (long) (livePlayReportStruct.f55805k / linkedList.size());
        livePlayReportStruct.f55808n = (long) (livePlayReportStruct.f55808n / linkedList.size());
        livePlayReportStruct.f55813s = (long) (livePlayReportStruct.f55813s / linkedList.size());
        livePlayReportStruct.f55818x = (long) (livePlayReportStruct.f55818x / linkedList.size());
        livePlayReportStruct.f55819y = (long) (livePlayReportStruct.f55819y / linkedList.size());
        livePlayReportStruct.f55820z = (long) (livePlayReportStruct.f55820z / linkedList.size());
        if (z16) {
            livePlayReportStruct.f55797J = 0L;
        } else {
            livePlayReportStruct.f55797J = 1L;
        }
        livePlayReportStruct.k();
        f334162c = 0;
    }

    public final void b() {
        f334162c++;
    }

    public final void c(boolean z16, boolean z17) {
        gy1 gy1Var;
        if (f334163d == null) {
            f334163d = new gy1();
        }
        if (z16 && (gy1Var = f334163d) != null) {
            gy1Var.set(0, 1);
        }
        if (z17) {
            f334164e = 1;
        }
    }
}
