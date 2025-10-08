package ve1;

import android.content.Context;
import android.util.SparseArray;
import android.webkit.ValueCallback;
import bv4.n0;
import com.eclipsesource.mmv8.V8ScriptEvaluateRequest;
import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.e3;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import fk.j3;
import fk.k3;
import fk.l3;
import fk.m3;
import fk.q0;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.base.BaseSwitches;
import v55.x0;

/* loaded from: classes8.dex */
public abstract class c extends l3 {

    /* renamed from: f */
    public final SparseArray f381232f;

    /* renamed from: g */
    public final AtomicBoolean f381233g;

    /* renamed from: h */
    public final SparseArray f381234h;

    /* renamed from: i */
    public final x0 f381235i;

    public c(m3 m3Var) {
        super(m3Var);
        this.f381232f = new SparseArray(1);
        this.f381233g = new AtomicBoolean(false);
        this.f381234h = new SparseArray();
        this.f381235i = x0.a(new c$$b(), new c$$c());
        this.f230036d = e3.a();
    }

    @Override // fk.l3
    public void a(q0 q0Var, ArrayList arrayList, k3 k3Var) throws InterruptedException {
        Runnable runnable;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        e eVar = new e(this, arrayList2, q0Var, k3Var);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            j3 j3Var = (j3) it.next();
            m2.j("MicroMsg.V8EngineWorkerManagerLU", "batchInjectWorkEvalItems, about to submit item:%s, valid(%b)", j3Var.f230016a, Boolean.valueOf(j3Var.a()));
            if (j3Var.a()) {
                boolean z16 = j3Var instanceof l;
                boolean z17 = false;
                if (!z16 || (runnable = ((l) j3Var).f381269g) == null) {
                    String[] strArr = com.tencent.luggage.sdk.jsapi.component.o.f28890n0;
                    int length = strArr.length;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= length) {
                            break;
                        }
                        if (ym5.l.b(j3Var.f230016a, strArr[i16])) {
                            z17 = true;
                            break;
                        }
                        i16++;
                    }
                    V8ScriptEvaluateRequest v8ScriptEvaluateRequest = j3Var.f230017b;
                    if (z17) {
                        eVar.apply(Boolean.FALSE);
                        if (j3Var.a()) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            ArrayList arrayList3 = new ArrayList(1);
                            arrayList3.add(v8ScriptEvaluateRequest);
                            q0Var.b(arrayList3, e3.a(), new f(this, j3Var, jCurrentTimeMillis));
                        }
                    } else {
                        String str = z16 ? ((l) j3Var).f381265c : null;
                        if (!ym5.l.e(str)) {
                            V8ScriptEvaluateRequest v8ScriptEvaluateRequest2 = new V8ScriptEvaluateRequest();
                            v8ScriptEvaluateRequest2.scriptText = str;
                            v8ScriptEvaluateRequest2.scriptType = 3;
                            arrayList2.add(v8ScriptEvaluateRequest2);
                        }
                        arrayList2.add(v8ScriptEvaluateRequest);
                    }
                } else {
                    eVar.apply(Boolean.FALSE);
                    fk.a aVar = (fk.a) q0Var.f230072b;
                    aVar.c();
                    aVar.f229917b.g(runnable, 0L, false);
                }
            }
        }
        eVar.apply(Boolean.TRUE);
    }

    @Override // fk.l3
    public void b(q0 q0Var, String str, ValueCallback valueCallback) {
        if (q0Var == null) {
            m2.s("MicroMsg.V8EngineWorkerManagerLU", "hy: engine context released", null);
        } else if (valueCallback != null) {
            q0Var.d(str, new j(this, valueCallback));
        } else {
            q0Var.d(str, null);
        }
    }

    @Override // fk.l3
    public void c(Context context, int i16, com.tencent.mm.plugin.appbrand.jsapi.m mVar, List list, boolean z16) {
        m2.j("MicroMsg.V8EngineWorkerManagerLU", "hy: trigger bind to %d", Integer.valueOf(i16));
        q0 q0Var = (q0) this.f230034b.get(Integer.valueOf(i16));
        WeakReference weakReference = new WeakReference(q0Var);
        if (q0Var == null || mVar == null) {
            m2.e("MicroMsg.V8EngineWorkerManagerLU", "hy: worker not in map!", null);
        } else {
            ((fk.a) q0Var.f230072b).h(new i(this, mVar, list, d(i16, weakReference), q0Var, i16, z16), false);
        }
    }

    @Override // fk.l3
    public void e(final int i16, q0 q0Var) {
        m mVarValueAt;
        final com.tencent.luggage.sdk.jsapi.component.service.e eVar = (com.tencent.luggage.sdk.jsapi.component.service.e) this.f381232f.get(i16);
        if (eVar != null) {
            fk.p pVar = q0Var.f230072b;
            ((fk.a) pVar).f229935t.add(new Runnable() { // from class: ve1.c$$d
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.f381237d;
                    cVar.getClass();
                    com.tencent.luggage.sdk.jsapi.component.service.e eVar2 = eVar;
                    eVar2.f28913b.b();
                    eVar2.f28912a.notifyDestroy();
                    cVar.f381232f.remove(i16);
                }
            });
        }
        synchronized (this.f381234h) {
            this.f381234h.remove(i16);
        }
        n nVar = (n) this.f381235i.b();
        synchronized (nVar) {
            int iIndexOfKey = nVar.indexOfKey(i16);
            if (iIndexOfKey >= 0) {
                mVarValueAt = nVar.valueAt(iIndexOfKey);
                nVar.removeAt(iIndexOfKey);
            } else {
                mVarValueAt = null;
            }
        }
        if (mVarValueAt != null) {
            mVarValueAt.f381270a.b();
        }
        super.e(i16, q0Var);
    }

    @Override // fk.l3
    public void f() {
        super.f();
        this.f381235i.c();
        this.f381232f.clear();
        this.f381234h.clear();
    }

    @Override // fk.l3
    public void h() {
        int i16;
        if (this.f381233g.getAndSet(true)) {
            return;
        }
        synchronized (this.f381234h) {
            for (int i17 = 0; i17 < this.f381234h.size(); i17++) {
                final k kVar = (k) this.f381234h.valueAt(i17);
                final com.tencent.mm.plugin.appbrand.jsapi.m mVar = kVar.f381264c;
                ((fk.a) kVar.f381263b.f230072b).h(new Runnable() { // from class: ve1.c$$e
                    @Override // java.lang.Runnable
                    public final void run() {
                        c cVar = this.f381240d;
                        cVar.getClass();
                        AppBrandCommonBindingJni appBrandCommonBindingJni = kVar.f381262a.f28912a;
                        y yVar = (y) mVar;
                        appBrandCommonBindingJni.notifyRuntimeReady(yVar.getAppId(), cVar.m(yVar), cVar.l(yVar));
                    }
                }, false);
            }
        }
        n nVar = (n) this.f381235i.b();
        synchronized (nVar) {
            for (i16 = 0; i16 < nVar.size(); i16++) {
                m mVarValueAt = nVar.valueAt(i16);
                f0 f0Var = (f0) mVarValueAt.f381271b.r0(f0.class);
                oa1.b bVar = mVarValueAt.f381270a;
                Objects.requireNonNull(bVar);
                f0Var.v0(new c$$a(bVar));
            }
        }
    }

    @Override // fk.l3
    public void i(int i16, ArrayList arrayList, t tVar, com.tencent.mm.plugin.appbrand.jsapi.m mVar) {
        boolean z16;
        if (!(mVar instanceof t8)) {
            m2.e("MicroMsg.V8EngineWorkerManagerLU", "hy: component is not service. do nothing", null);
            return;
        }
        ma1.e eVar = new ma1.e();
        t8 t8Var = (t8) mVar;
        eVar.c(t8Var, tVar, na1.f.Worker);
        ((n) this.f381235i.b()).put(i16, new m(i16, eVar, tVar));
        String strN0 = t8Var.n0();
        Iterator it = arrayList.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            j3 j3Var = (j3) it.next();
            String[] strArr = com.tencent.luggage.sdk.jsapi.component.o.f28890n0;
            int length = strArr.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length) {
                    z16 = false;
                    break;
                }
                if (ym5.l.b(j3Var.f230016a, strArr[i18])) {
                    z16 = true;
                    break;
                }
                i18++;
            }
            if (z16) {
                break;
            } else {
                i17++;
            }
        }
        arrayList.add(i17, new j3(strN0 + "node.js", eVar.a()));
        if (t8Var.getRuntime() == null || !t8Var.getRuntime().o0()) {
            return;
        }
        if ((oa1.e.f317499b != null ? ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_enable_node_in_worker, 0) : 0) == 1) {
            arrayList.add(i17 + 1, new l(strN0 + "node_service_init.js", new c$$a(eVar)));
        }
    }

    public final String l(com.tencent.mm.plugin.appbrand.jsapi.m mVar) {
        ICommLibReader iCommLibReader = (ICommLibReader) mVar.B(ICommLibReader.class);
        if (iCommLibReader == null) {
            return "";
        }
        return BaseSwitches.V + iCommLibReader.i();
    }

    public abstract String m(com.tencent.mm.plugin.appbrand.jsapi.m mVar);
}
