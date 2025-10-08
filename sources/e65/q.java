package e65;

import android.util.Pair;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* loaded from: classes8.dex */
public class q implements d {

    /* renamed from: g */
    public volatile f65.d f219443g;

    /* renamed from: h */
    public volatile f65.d f219444h;

    /* renamed from: i */
    public volatile boolean f219445i;

    /* renamed from: m */
    public volatile Object f219446m;

    /* renamed from: n */
    public volatile Object f219447n;

    /* renamed from: o */
    public m f219448o;

    /* renamed from: s */
    public f65.d f219452s;

    /* renamed from: t */
    public final f65.h f219453t;

    /* renamed from: u */
    public List f219454u;

    /* renamed from: v */
    public List f219455v;

    /* renamed from: w */
    public boolean f219456w;

    /* renamed from: x */
    public boolean f219457x;

    /* renamed from: y */
    public Object f219458y;

    /* renamed from: z */
    public Object f219459z;

    /* renamed from: d */
    public volatile boolean f219440d = false;

    /* renamed from: e */
    public volatile p f219441e = p.Idle;

    /* renamed from: f */
    public final Queue f219442f = new LinkedList();

    /* renamed from: p */
    public long f219449p = -1;

    /* renamed from: q */
    public boolean f219450q = false;

    /* renamed from: r */
    public final b f219451r = new n(this);

    public q() {
        h hVar = new h(this);
        this.f219456w = false;
        this.f219457x = false;
        this.f219444h = f65.i.a();
        this.f219443g = this.f219444h;
        this.f219453t = new f65.h(this.f219444h, hVar);
    }

    public final synchronized void A(Object obj) {
        this.f219446m = obj;
        this.f219445i = true;
        if (obj != null) {
            String.valueOf(obj.hashCode());
        }
        d65.a aVar = d65.b.f208441a;
    }

    public synchronized g B() {
        this.f219440d = true;
        return this;
    }

    public final void C(Pair pair, Object obj) {
        new f65.h((f65.d) pair.second, null).a(new k(this, pair, obj, new RuntimeException("object is not right: " + obj)), null, this.f219450q);
    }

    @Override // e65.g
    public synchronized g a(f65.d dVar, f fVar) {
        v(fVar, dVar);
        return this;
    }

    @Override // e65.g
    public synchronized g b(f fVar) {
        v(fVar, this.f219444h);
        return this;
    }

    public d c(String str) {
        if (str == null) {
            nh5.a.d("schedulerTypeString should not be null!", str);
            return this;
        }
        this.f219443g = f65.i.d(str);
        nh5.a.d("mCurrentScheduler should not be null!", this.f219443g);
        return this;
    }

    public final void d() {
        p pVar = this.f219441e;
        p pVar2 = p.Resolved;
        if (pVar != pVar2) {
            return;
        }
        this.f219441e = p.Invoking;
        m mVar = (m) ((LinkedList) this.f219442f).peek();
        if (mVar == null) {
            if (!this.f219440d) {
                this.f219441e = pVar2;
                return;
            }
            this.f219441e = p.AllDone;
            this.f219458y = w();
            this.f219456w = true;
            List list = this.f219455v;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C((Pair) it.next(), this.f219458y);
                }
                return;
            }
            return;
        }
        a65.a aVar = mVar.f219428a;
        f65.d dVar = mVar.f219429b;
        long j16 = mVar.f219430c;
        boolean z16 = mVar.f219431d;
        if (this.f219441e == p.Pausing) {
            d65.b.b("Vending.Pipeline", "This pipeline is Pausing. We will stop dequeueFunctionAndInvoke and waiting resume() call", new Object[0]);
            return;
        }
        this.f219448o = (m) ((LinkedList) this.f219442f).poll();
        f65.h hVar = this.f219453t;
        synchronized (hVar) {
            hVar.f226149a = dVar;
        }
        Object objW = w();
        if (j16 < 0) {
            this.f219453t.a(aVar, objW, z16);
            return;
        }
        f65.d dVarA = f65.i.a();
        this.f219452s = dVarA;
        dVarA.b(new l(this, aVar, objW, z16), j16);
    }

    public void dead() {
        e(true);
    }

    public final synchronized void e(boolean z16) {
        p pVar = this.f219441e;
        p pVar2 = p.Interrupted;
        if (pVar != pVar2 && this.f219441e != p.AllDone) {
            if (z16 && ((LinkedList) this.f219442f).size() > 0) {
                d65.b.c("Vending.Pipeline", "Pipe is not finish and be interrupt! %s pipes did not run", Integer.valueOf(((LinkedList) this.f219442f).size()));
            }
            this.f219441e = pVar2;
            ((LinkedList) this.f219442f).clear();
            A(null);
            f65.d dVar = this.f219452s;
            if (dVar != null) {
                dVar.c();
            }
        }
    }

    @Override // e65.d
    public d f(f65.d dVar) {
        if (dVar == null) {
            nh5.a.d("scheduler should not be null!", dVar);
            return this;
        }
        this.f219443g = dVar;
        return this;
    }

    public final void g(Pair pair, Object obj) {
        f65.d dVar = (f65.d) pair.second;
        j jVar = new j(this, pair, obj);
        if (dVar == null) {
            d65.b.a("Vending.Pipeline", "Default scheduler %s is not available!!!", this.f219444h);
        } else {
            dVar.a(jVar);
        }
    }

    @Override // e65.d
    public d i(a65.a aVar) {
        return c("Vending.LOGIC").u(aVar);
    }

    public synchronized d j(long j16) {
        this.f219449p = j16;
        return this;
    }

    public final d k(a65.a aVar, boolean z16) {
        if (this.f219440d) {
            throw new o("This Pipeline(%s) has terminate and do not allow any next().", this);
        }
        ((LinkedList) this.f219442f).add(new m(aVar, this.f219443g, this.f219449p, z16));
        this.f219449p = -1L;
        if (this.f219441e == p.Idle || this.f219441e != p.Resolved) {
            return this;
        }
        d();
        return this;
    }

    @Override // e65.d
    public d l(a65.a aVar) {
        return c("Vending.HEAVY_WORK").u(aVar);
    }

    @Override // e65.d
    public d m(c65.b bVar) {
        nh5.a.d("keeper should not be null!", bVar);
        bVar.keep(this);
        return this;
    }

    @Override // e65.d
    public synchronized d o(boolean z16) {
        this.f219450q = z16;
        return this;
    }

    public synchronized g p(e eVar) {
        r(eVar, this.f219444h);
        return this;
    }

    public synchronized g q(f65.d dVar, e eVar) {
        r(eVar, dVar);
        return this;
    }

    public final void r(e eVar, f65.d dVar) {
        this.f219440d = true;
        if (this.f219454u == null) {
            this.f219454u = new LinkedList();
        }
        Pair pair = new Pair(eVar, dVar);
        if (this.f219457x) {
            g(pair, this.f219459z);
        } else {
            this.f219454u.add(pair);
        }
    }

    @Override // e65.d
    public d s(a65.a aVar) {
        return c("Vending.UI").u(aVar);
    }

    @Override // e65.d
    public synchronized d u(a65.a aVar) {
        k(aVar, this.f219450q);
        return this;
    }

    public final void v(f fVar, f65.d dVar) {
        this.f219440d = true;
        d();
        if (this.f219455v == null) {
            this.f219455v = new LinkedList();
        }
        Pair pair = new Pair(fVar, dVar);
        if (this.f219456w) {
            C(pair, this.f219458y);
        } else {
            this.f219455v.add(pair);
        }
    }

    public final synchronized Object w() {
        Object obj;
        obj = this.f219446m;
        this.f219447n = this.f219446m;
        this.f219446m = null;
        this.f219445i = false;
        if (obj != null) {
            String.valueOf(obj.hashCode());
        }
        d65.a aVar = d65.b.f208441a;
        return obj;
    }

    public synchronized d x(c cVar) {
        z(new Object[0]);
        k(new i(this, cVar), true);
        return this;
    }

    public synchronized d y(Object... objArr) {
        z(objArr);
        return this;
    }

    public final d z(Object... objArr) {
        Object obj;
        if (this.f219441e != p.Idle) {
            return this;
        }
        this.f219441e = p.Resolved;
        if (objArr.length == 0) {
            obj = null;
        } else if (objArr.length == 1) {
            obj = objArr[0];
        } else {
            h65.k kVar = new h65.k();
            kVar.f259497a = objArr;
            obj = kVar;
        }
        A(obj);
        d();
        return this;
    }
}
