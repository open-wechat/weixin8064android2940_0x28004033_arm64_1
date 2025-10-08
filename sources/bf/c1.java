package bf;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import rx.schedulers.Schedulers;

/* loaded from: classes8.dex */
public final class c1 {

    /* renamed from: m */
    public static final /* synthetic */ ki5.v[] f14864m = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(c1.class, "currentSelectedDevice", "getCurrentSelectedDevice()Lcom/tencent/mm/plugin/appbrand/dlna/device/MRDevice;", 0))};

    /* renamed from: a */
    public final String f14865a;

    /* renamed from: b */
    public final gi5.d f14866b;

    /* renamed from: c */
    public final ArrayList f14867c;

    /* renamed from: d */
    public final ArrayList f14868d;

    /* renamed from: e */
    public di5.a f14869e;

    /* renamed from: f */
    public di5.l f14870f;

    /* renamed from: g */
    public final co5.c f14871g;

    /* renamed from: h */
    public final v0 f14872h;

    /* renamed from: i */
    public final q0 f14873i;

    /* renamed from: j */
    public tn5.e f14874j;

    /* renamed from: k */
    public final rd5.f f14875k;

    /* renamed from: l */
    public final oh5.g f14876l;

    public c1(String category, int i16, kotlin.jvm.internal.i iVar) {
        category = (i16 & 1) != 0 ? "" : category;
        kotlin.jvm.internal.o.g(category, "category");
        this.f14865a = category;
        this.f14866b = new a1(new t21.h(null), this);
        this.f14867c = new ArrayList();
        this.f14868d = new ArrayList();
        this.f14871g = new co5.c();
        this.f14872h = new v0(this);
        this.f14873i = new q0(this);
        this.f14875k = ((rd5.t0) rd5.t0.f344539d).o("MicroMsg.MediaCastDeviceManager");
        this.f14876l = oh5.h.a(s0.f14982d);
    }

    public final void a() {
        try {
            this.f14871g.d();
            b();
            this.f14868d.clear();
            this.f14867c.clear();
            if (kotlin.jvm.internal.o.b(zn5.m.f446400f, this.f14874j)) {
                zn5.m.f446400f = null;
                this.f14874j = null;
            } else {
                m2.s("MicroMsg.MediaCastDeviceManager", "clear, clearRxIOScheduler fail: scheduler instance is changed", null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MediaCastDeviceManager", "clear, Error happen while cleaning up " + e16.getMessage(), null);
        }
    }

    public final void b() {
        t21.b bVarB = t21.b.b();
        bVarB.f360300a = true;
        for (t21.h hVar : ((HashMap) bVarB.f360301b).values()) {
            hVar.h();
            hVar.i();
            hVar.f360324h = null;
        }
        bVarB.e(this.f14873i);
        bVarB.e(this.f14872h);
        bVarB.a();
        try {
            int i16 = u21.i0.f369134h;
            u21.h0.f369130a.a();
        } catch (x21.a e16) {
            m2.n("MicroMsg.MediaCastDeviceManager", e16, "deinitDlna, RouterException = " + e16.getMessage(), new Object[0]);
        }
        u21.n.f369155a.a();
    }

    public final t21.h c() {
        return (t21.h) ((gi5.b) this.f14866b).a(this, f14864m[0]);
    }

    public final r4 d() {
        return (r4) ((oh5.n) this.f14876l).getValue();
    }

    public final void e() {
        String strA = ue.t.a();
        String strB = ue.t.b();
        boolean z16 = com.tencent.mm.sdk.platformtools.a2.b(strA) && com.tencent.mm.sdk.platformtools.a2.b(strB);
        m2.j("MicroMsg.MediaCastDeviceManager", "search, selfIp = [%s], wifiIp = [%s], ipv6 = [%b]", strA, strB, Boolean.valueOf(z16));
        this.f14871g.a(rn5.l.b(new un5.k(rn5.l.b(new un5.q(0L, 1000L, TimeUnit.MILLISECONDS, Schedulers.computation())).f347593d, new un5.g0(10))).c(y21.a.a()).g(new y0(z16)));
    }

    public final boolean f() {
        boolean z16;
        if (zn5.m.f446400f == null) {
            b1 b1Var = new b1(this);
            this.f14874j = b1Var;
            zn5.m.f446400f = b1Var;
        }
        try {
            r0 r0Var = new r0();
            r21.b.f341519b = "MicroMsg.MediaCazt.";
            r21.b.f341518a = r0Var;
            int i16 = u21.i0.f369134h;
            u21.h0.f369130a.b();
            u21.n.f369155a.b();
            z16 = false;
        } catch (x21.a e16) {
            m2.n("MicroMsg.MediaCastDeviceManager", e16, "initDlna, RouterException = " + e16.getMessage(), new Object[0]);
            z16 = true;
        }
        return !z16;
    }
}
