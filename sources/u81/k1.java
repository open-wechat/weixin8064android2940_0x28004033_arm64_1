package u81;

import com.tencent.mm.sdk.platformtools.a2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import rx.schedulers.Schedulers;

/* loaded from: classes8.dex */
public final class k1 {

    /* renamed from: k */
    public static final /* synthetic */ ki5.v[] f371368k = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(k1.class, "currentSelectedDevice", "getCurrentSelectedDevice()Lcom/tencent/mm/plugin/appbrand/dlna/device/MRDevice;", 0))};

    /* renamed from: b */
    public tn5.e f371370b;

    /* renamed from: f */
    public di5.a f371374f;

    /* renamed from: h */
    public di5.l f371376h;

    /* renamed from: a */
    public final rd5.f f371369a = ((rd5.t0) rd5.t0.f344539d).o("MicroMsg.VideoCast.VideoCastDeviceManager");

    /* renamed from: c */
    public final gi5.d f371371c = new h1(new t21.h(null), this);

    /* renamed from: d */
    public final ArrayList f371372d = new ArrayList();

    /* renamed from: e */
    public final ArrayList f371373e = new ArrayList();

    /* renamed from: g */
    public final co5.c f371375g = new co5.c();

    /* renamed from: i */
    public final e1 f371377i = new e1(this);

    /* renamed from: j */
    public final d1 f371378j = new d1(this);

    public final void a() {
        try {
            this.f371375g.d();
            this.f371373e.clear();
            this.f371372d.clear();
            t21.b bVarB = t21.b.b();
            bVarB.f360300a = true;
            for (t21.h hVar : ((HashMap) bVarB.f360301b).values()) {
                hVar.h();
                hVar.i();
                hVar.f360324h = null;
            }
            bVarB.e(this.f371378j);
            bVarB.e(this.f371377i);
            if (kotlin.jvm.internal.o.b(zn5.m.f446400f, this.f371370b)) {
                zn5.m.f446400f = null;
                this.f371370b = null;
            } else {
                m2.s("MicroMsg.VideoCast.VideoCastDeviceManager", "clearRxIOScheduler fail: scheduler instance is changed", null);
            }
            bVarB.a();
            try {
                int i16 = u21.i0.f369134h;
                u21.h0.f369130a.a();
            } catch (x21.a unused) {
            }
            u21.n.f369155a.a();
        } catch (Exception e16) {
            m2.e("MicroMsg.VideoCast.VideoCastDeviceManager", "Error happen while cleaning up " + e16.getMessage(), null);
        }
    }

    public final t21.h b() {
        return (t21.h) ((gi5.b) this.f371371c).a(this, f371368k[0]);
    }

    public final void c() {
        String strA = ue.t.a();
        String strB = ue.t.b();
        boolean z16 = a2.b(strA) && a2.b(strB);
        m2.j("MicroMsg.VideoCast.VideoCastDeviceManager", "searchDevice: selfIp = [%s], wifiIp = [%s], ipv6 = [%b]", strA, strB, Boolean.valueOf(z16));
        this.f371375g.a(rn5.l.b(new un5.k(rn5.l.b(new un5.q(0L, 1000L, TimeUnit.MILLISECONDS, Schedulers.computation())).f347593d, new un5.g0(10))).c(y21.a.a()).g(new f1(z16)));
    }

    public final boolean d() {
        if (zn5.m.f446400f == null) {
            i1 i1Var = new i1(this);
            this.f371370b = i1Var;
            zn5.m.f446400f = i1Var;
        }
        try {
            j1 j1Var = new j1();
            r21.b.f341519b = "MicroMsg.VideoCast.";
            r21.b.f341518a = j1Var;
            int i16 = u21.i0.f369134h;
            u21.h0.f369130a.b();
            u21.n.f369155a.b();
            return true;
        } catch (x21.a e16) {
            m2.e("MicroMsg.VideoCast.VideoCastDeviceManager", "prepareAndSearchDevice: RouterException = " + e16.getMessage(), null);
            return false;
        }
    }
}
