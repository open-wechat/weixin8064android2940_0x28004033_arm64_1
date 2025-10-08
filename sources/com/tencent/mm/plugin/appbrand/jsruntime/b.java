package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class b extends n implements t, j0, y, e0 {

    /* renamed from: f */
    public final fk.p f79053f;

    /* renamed from: g */
    public final fk.q0 f79054g;

    /* renamed from: h */
    public final p f79055h;

    /* renamed from: i */
    public final ArrayList f79056i = new ArrayList();

    /* renamed from: m */
    public final ArrayList f79057m = new ArrayList();

    /* renamed from: n */
    public final ArrayList f79058n = new ArrayList();

    /* renamed from: o */
    public final Object f79059o = new byte[0];

    /* renamed from: p */
    public ArrayList f79060p = new ArrayList();

    /* renamed from: q */
    public final boolean f79061q;

    public b(IJSRuntime$Config iJSRuntime$Config) {
        fk.p pVarG0 = G0(iJSRuntime$Config);
        this.f79053f = pVarG0;
        this.f79061q = iJSRuntime$Config != null && iJSRuntime$Config.f51296g;
        fk.q0 q0VarH0 = H0(pVarG0, 1);
        this.f79054g = q0VarH0;
        ((fk.a) pVarG0).h(new c(this), false);
        p pVar = new p(new d(this));
        this.f79055h = pVar;
        m2.j("MicroMsg.AppBrandJ2V8ContextMgr", "setMainContext id:%d", 1);
        synchronized (pVar.f79111c) {
            pVar.f79111c.put(1, this);
        }
        q0VarH0.getClass();
        ((fk.a) q0VarH0.f230072b).h(new fk.d1(q0VarH0, null), false);
    }

    public final void E0(d0 d0Var) {
        if (d0Var == null) {
            return;
        }
        synchronized (this.f79059o) {
            ArrayList arrayList = this.f79060p;
            if (arrayList != null) {
                arrayList.add(d0Var);
            }
        }
    }

    public final r F0() {
        p pVar = this.f79055h;
        int iIncrementAndGet = pVar.f79110b.incrementAndGet();
        fk.a aVar = (fk.a) ((d) pVar.f79109a).f79068a.f79053f;
        fk.q0 q0Var = new fk.q0(aVar, aVar.b(), new fk.d(aVar, iIncrementAndGet));
        q qVar = new q(q0Var, iIncrementAndGet);
        synchronized (pVar.f79111c) {
            pVar.f79111c.put(iIncrementAndGet, qVar);
        }
        ((fk.a) q0Var.f230072b).h(new fk.d1(q0Var, null), false);
        m2.j("MicroMsg.AppBrandJ2V8ContextMgr", "allocJsContext id:%d", Integer.valueOf(iIncrementAndGet));
        return qVar;
    }

    public abstract fk.p G0(IJSRuntime$Config iJSRuntime$Config);

    public abstract fk.q0 H0(fk.p pVar, int i16);

    public final List I0(boolean z16) {
        p pVar = this.f79055h;
        pVar.getClass();
        LinkedList linkedList = new LinkedList();
        synchronized (pVar.f79111c) {
            for (int i16 = 0; i16 < pVar.f79111c.size(); i16++) {
                n nVar = (n) pVar.f79111c.valueAt(i16);
                if (!nVar.l() || z16) {
                    linkedList.add(nVar);
                }
            }
        }
        return linkedList;
    }

    public final r J0(int i16) {
        r rVar;
        p pVar = this.f79055h;
        synchronized (pVar.f79111c) {
            rVar = (r) pVar.f79111c.get(i16);
        }
        return rVar;
    }

    public final r K0() {
        r rVar;
        p pVar = this.f79055h;
        synchronized (pVar.f79111c) {
            rVar = (r) pVar.f79111c.get(1);
        }
        return rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.n, com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
        ((fk.a) this.f79054g.f230072b).f229935t.add(new e(this));
        ((fk.a) this.f79054g.f230072b).f229936u.add(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsruntime.b$$a
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList;
                b bVar = this.f79062d;
                synchronized (bVar) {
                    arrayList = new ArrayList(bVar.f79058n);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((x) it.next()).onDestroy();
                }
            }
        });
        p pVar = this.f79055h;
        synchronized (pVar.f79111c) {
            for (int i16 = 0; i16 < pVar.f79111c.size(); i16++) {
                int iKeyAt = pVar.f79111c.keyAt(i16);
                if (iKeyAt != 1) {
                    m2.j("MicroMsg.AppBrandJ2V8ContextMgr", "destroyRestButNotMainContext contextId:%d", Integer.valueOf(iKeyAt));
                    if (pVar.f79111c.get(iKeyAt) == null) {
                        m2.s("MicroMsg.AppBrandJ2V8ContextMgr", "destroyRestButNotMainContext contextId:%d null", Integer.valueOf(iKeyAt));
                    } else {
                        ((n) pVar.f79111c.get(iKeyAt)).destroy();
                    }
                }
            }
            pVar.f79111c.clear();
        }
        super.destroy();
        ((fk.a) this.f79053f).g();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.n
    public fk.p h0() {
        return this.f79053f;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.y
    public synchronized void j0(x xVar) {
        this.f79058n.add(xVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.r
    public final boolean l() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.y
    public synchronized void l0(x xVar, boolean z16) {
        if (z16) {
            this.f79057m.add(xVar);
        } else {
            this.f79056i.add(xVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.r
    public final int o() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.y
    public synchronized void r(x xVar) {
        l0(xVar, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.n, com.tencent.mm.plugin.appbrand.jsruntime.t
    public final u r0(Class cls) {
        if ((cls != b0.class || this.f79061q) && cls.isInstance(this)) {
            return this;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void setJsExceptionHandler(s sVar) {
        this.f79054g.f(1, sVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.n
    public final fk.q0 x0() {
        return this.f79054g;
    }
}
