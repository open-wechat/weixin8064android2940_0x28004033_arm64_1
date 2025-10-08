package bf2;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.jvm.internal.o;
import n53.w;
import n53.x;
import qq1.c;
import urgen.ur_54A4.UR_720C;
import we2.u0;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public int f15045b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15046c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15047d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f15048e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15049f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f15050g;

    /* renamed from: h, reason: collision with root package name */
    public long f15051h;

    /* renamed from: j, reason: collision with root package name */
    public long f15053j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f15054k;

    /* renamed from: l, reason: collision with root package name */
    public w f15055l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f15056m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f15057n;

    /* renamed from: a, reason: collision with root package name */
    public final long f15044a = System.currentTimeMillis();

    /* renamed from: i, reason: collision with root package name */
    public int f15052i = 2;

    public final void a(int i16) {
        w wVar = this.f15055l;
        if (wVar != null) {
            UR_720C.UR_EE8C(((x) wVar).getCppPointer(), i16);
        }
    }

    public final void b(String sessionKey, long j16, long j17, int i16, int i17, boolean z16) {
        o.g(sessionKey, "sessionKey");
        if (this.f15054k) {
            if (this.f15056m) {
                return;
            }
            this.f15056m = true;
            a(1);
            return;
        }
        this.f15054k = true;
        int i18 = x.f309020d;
        BaseObjectDef baseObjectDefUR_E170 = UR_720C.UR_E170();
        o.e(baseObjectDefUR_E170, "null cannot be cast to non-null type com.tencent.mm.plugin.mega_video.ur.MegaVideoPageMonitor");
        w wVar = (w) baseObjectDefUR_E170;
        this.f15055l = wVar;
        UR_720C.UR_48E9(((x) wVar).getCppPointer(), sessionKey, j16, j17, i16, i17);
        if (!this.f15056m) {
            this.f15056m = true;
            a(1);
        }
        if (z16) {
            c cVar = c.MainUI;
            if (j17 == 50030) {
                w wVar2 = this.f15055l;
                if (wVar2 != null) {
                    UR_720C.UR_7471(((x) wVar2).getCppPointer(), "CgiMainFeedList");
                }
                e();
                f("ViewIdMainFeed", 0);
            }
        }
    }

    public final void c() {
        if (this.f15046c) {
            return;
        }
        this.f15046c = true;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f15053j;
        StringBuilder sb6 = new StringBuilder("MegaVideo-Trace onFeedShow, enterType:");
        sb6.append(this.f15052i);
        sb6.append(" hitCache:");
        sb6.append(this.f15045b);
        sb6.append(", cost:");
        sb6.append(jCurrentTimeMillis);
        sb6.append(" sessionId:");
        long j16 = this.f15044a;
        sb6.append(j16);
        m2.j("MicroMsg.MegaVideoPerformanceMonitor", sb6.toString(), null);
        g0.INSTANCE.E(31240, 2, Integer.valueOf(this.f15045b), Long.valueOf(jCurrentTimeMillis), 1, Long.valueOf(j16), Integer.valueOf(this.f15052i));
    }

    public final void d() {
        int i16 = 2;
        if (this.f15056m) {
            this.f15056m = false;
            a(2);
        }
        if (!this.f15048e && this.f15047d) {
            this.f15048e = true;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f15053j;
            boolean z16 = this.f15046c;
            if (!u0.f391426a.g()) {
                i16 = 1;
            } else if (!this.f15050g) {
                i16 = 3;
            }
            StringBuilder sb6 = new StringBuilder("MegaVideo-Trace onPageLeave, enterType:");
            sb6.append(this.f15052i);
            sb6.append(" hitCache:");
            sb6.append(this.f15045b);
            sb6.append(", feedShowState:");
            sb6.append(z16 ? 1 : 0);
            sb6.append(", videoPlayState:");
            sb6.append(i16);
            sb6.append(", stayTime:");
            sb6.append(jCurrentTimeMillis);
            sb6.append(" sessionId:");
            long j16 = this.f15044a;
            sb6.append(j16);
            m2.j("MicroMsg.MegaVideoPerformanceMonitor", sb6.toString(), null);
            g0.INSTANCE.E(31240, 3, Integer.valueOf(this.f15045b), Long.valueOf(jCurrentTimeMillis), Integer.valueOf(z16 ? 1 : 0), Long.valueOf(j16), Integer.valueOf(this.f15052i), "", Integer.valueOf(i16));
        }
    }

    public final synchronized void e() {
        if (this.f15055l == null) {
            return;
        }
        if (this.f15057n) {
            this.f15057n = false;
            a(4);
        }
    }

    public final void f(String viewId, int i16) {
        o.g(viewId, "viewId");
        w wVar = this.f15055l;
        if (wVar != null) {
            UR_720C.UR_C310(((x) wVar).getCppPointer(), viewId, i16);
        }
    }
}
