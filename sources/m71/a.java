package m71;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import tk4.z0;

/* loaded from: classes14.dex */
public abstract class a implements r {

    /* renamed from: b */
    public volatile boolean f302953b;

    /* renamed from: c */
    public l f302954c;

    /* renamed from: d */
    public j f302955d;

    /* renamed from: e */
    public m f302956e;

    /* renamed from: f */
    public g f302957f;

    /* renamed from: g */
    public n f302958g;

    /* renamed from: h */
    public f f302959h;

    /* renamed from: i */
    public q f302960i;

    /* renamed from: j */
    public p f302961j;

    /* renamed from: k */
    public i f302962k;

    /* renamed from: l */
    public k f302963l;

    /* renamed from: m */
    public o f302964m;

    /* renamed from: a */
    public int f302952a = 0;

    /* renamed from: n */
    public final Set f302965n = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: o */
    public final Set f302966o = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: p */
    public final Set f302967p = Collections.newSetFromMap(new ConcurrentHashMap());

    public void A(int i16) {
        synchronized (this) {
            if (this.f302953b) {
                return;
            }
            f fVar = this.f302959h;
            if (fVar != null) {
                fVar.a(this, i16);
            }
        }
    }

    public void B() {
        m2.j("MicroMsg.SameLayer.BaseMediaPlayer", "notifyOnCompletion", null);
        synchronized (this) {
            if (this.f302953b) {
                return;
            }
            g gVar = this.f302957f;
            if (gVar != null) {
                gVar.a(this);
            }
            Iterator it = this.f302967p.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this);
            }
        }
    }

    public void C(String str) {
        m2.j("MicroMsg.SameLayer.BaseMediaPlayer", "notifyOnDownStreamChanged, selectIndex:%s", str);
        synchronized (this) {
            if (this.f302953b) {
                return;
            }
            i iVar = this.f302962k;
            if (iVar != null) {
                ((tk4.b0) iVar).a(str);
            }
        }
    }

    public boolean D(int i16, int i17) {
        m2.j("MicroMsg.SameLayer.BaseMediaPlayer", "notifyOnError, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        synchronized (this) {
            if (this.f302953b) {
                return false;
            }
            j jVar = this.f302955d;
            return jVar != null && jVar.a(this, i16, i17);
        }
    }

    public void E(boolean z16) {
        m2.j("MicroMsg.SameLayer.BaseMediaPlayer", "notifyOnHitPreloadChange", null);
        synchronized (this) {
            if (this.f302953b) {
                return;
            }
            k kVar = this.f302963l;
            if (kVar != null) {
                Boolean boolValueOf = Boolean.valueOf(z16);
                kotlin.jvm.internal.o.d(boolValueOf);
                boolean zBooleanValue = boolValueOf.booleanValue();
                z0 z0Var = ((tk4.c0) kVar).f365231a;
                String strX = z0Var.x();
                StringBuilder sb6 = new StringBuilder("onHitPreload:");
                sb6.append(zBooleanValue);
                sb6.append("  fileId:");
                com.tencent.mm.plugin.appbrand.video.player.thumb.o oVar = com.tencent.mm.plugin.appbrand.video.player.thumb.o.f85643a;
                sb6.append(oVar.a(z0Var.D));
                sb6.append("   preloadSize:");
                sb6.append(oVar.b(oVar.a(z0Var.D)));
                m2.j(strX, sb6.toString(), null);
                if (zBooleanValue) {
                    g0.INSTANCE.idkeyStat(1379L, 54L, 1L, false);
                    return;
                }
                if (w4.y(a3.f181960a)) {
                    g0.INSTANCE.idkeyStat(1379L, 55L, 1L, false);
                } else {
                    g0.INSTANCE.idkeyStat(1379L, 56L, 1L, false);
                }
                if (oVar.b(oVar.a(z0Var.D)) > 0) {
                    g0.INSTANCE.idkeyStat(1379L, 57L, 1L, false);
                } else {
                    g0.INSTANCE.idkeyStat(1379L, 58L, 1L, false);
                }
            }
        }
    }

    public boolean F(int i16, int i17) {
        m2.j("MicroMsg.SameLayer.BaseMediaPlayer", "notifyOnInfo, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        synchronized (this) {
            if (this.f302953b) {
                return false;
            }
            l lVar = this.f302954c;
            return lVar != null && lVar.a(this, i16, i17);
        }
    }

    public void G() {
        m2.j("MicroMsg.SameLayer.BaseMediaPlayer", "notifyOnPrepared", null);
        synchronized (this) {
            if (this.f302953b) {
                return;
            }
            m mVar = this.f302956e;
            if (mVar != null) {
                mVar.a(this);
            }
            Iterator it = this.f302965n.iterator();
            while (it.hasNext()) {
                ((m) it.next()).a(this);
            }
        }
    }

    public void H() {
        m2.j("MicroMsg.SameLayer.BaseMediaPlayer", "notifyOnSeekComplete", null);
        synchronized (this) {
            if (this.f302953b) {
                return;
            }
            n nVar = this.f302958g;
            if (nVar != null) {
                nVar.a(this);
            }
            Iterator it = this.f302966o.iterator();
            while (it.hasNext()) {
                ((n) it.next()).a(this);
            }
        }
    }

    public void I(int i16, int i17) {
        m2.j("MicroMsg.SameLayer.BaseMediaPlayer", "notifyOnVideoSizeChanged, width:%d, height:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        synchronized (this) {
            if (this.f302953b) {
                return;
            }
            q qVar = this.f302960i;
            if (qVar != null) {
                qVar.a(this, i16, i17);
            }
        }
    }

    @Override // m71.e
    public void b(p pVar) {
        this.f302961j = pVar;
    }

    @Override // m71.e
    public void d(o oVar) {
        this.f302964m = oVar;
    }

    @Override // m71.e
    public void f(boolean z16) {
        D(-1010, -1010);
    }

    @Override // m71.e
    public void g(n nVar) {
        this.f302958g = nVar;
    }

    @Override // m71.e
    public int getState() {
        return this.f302952a;
    }

    @Override // m71.r
    public void h(m mVar) {
        this.f302965n.add(mVar);
    }

    @Override // m71.e
    public void i(g gVar) {
        this.f302957f = gVar;
    }

    @Override // m71.r
    public void j(g gVar) {
        this.f302967p.add(gVar);
    }

    @Override // m71.e
    public void l(f fVar) {
        this.f302959h = fVar;
    }

    @Override // m71.e
    public void n(double d16) {
        D(-1010, -1010);
    }

    @Override // m71.e
    public void o(j jVar) {
        this.f302955d = jVar;
    }

    @Override // m71.e
    public void p(q qVar) {
        this.f302960i = qVar;
    }

    @Override // m71.e
    public void q(l lVar) {
        this.f302954c = lVar;
    }

    @Override // m71.r
    public void r(n nVar) {
        this.f302966o.add(nVar);
    }

    @Override // m71.e
    public void s(String str, String str2, String str3, boolean z16) {
        D(-1010, -1010);
    }

    @Override // m71.e
    public void t(String str) {
        D(-1010, -1010);
    }

    @Override // m71.e
    public void w(i iVar) {
        this.f302962k = iVar;
    }

    @Override // m71.e
    public void x(m mVar) {
        this.f302956e = mVar;
    }

    @Override // m71.e
    public void y(k kVar) {
        this.f302963l = kVar;
    }

    @Override // m71.e
    public void z(String str, String str2, h hVar) {
        m(str, str2);
        if (hVar != null) {
            ((t71.i) hVar).a();
        }
    }
}
