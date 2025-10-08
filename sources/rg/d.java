package rg;

import android.os.Process;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class d extends yg.g implements e2 {

    /* renamed from: k */
    public final oh5.g f345255k = oh5.h.b(oh5.i.f319903d, new c(this));

    @Override // yg.g, yg.a, yg.e3
    public void c() {
        super.c();
        kotlin.jvm.internal.o.f(this.f436284a.d(), "getContext(...)");
        p2.f345366a.a(this);
    }

    @Override // rg.e2
    public void d() {
    }

    @Override // rg.e2
    public void f() {
        ((d2) this.f345255k.getValue()).a();
    }

    @Override // yg.g
    public boolean t(yg.o2 delta) {
        kotlin.jvm.internal.o.g(delta, "delta");
        d2 d2Var = (d2) this.f345255k.getValue();
        yg.f fVar = (yg.f) delta.f436476c;
        String name = fVar.f436365e;
        kotlin.jvm.internal.o.f(name, "name");
        Number number = fVar.f436367g.f436542a;
        kotlin.jvm.internal.o.f(number, "get(...)");
        long jLongValue = number.longValue();
        d2Var.getClass();
        if (d2.f345259c.a()) {
            d2Var.b().lock(new b2(d2Var, name, jLongValue));
        }
        return super.t(delta);
    }

    @Override // yg.g
    public void u(yg.f bgn, yg.f end) {
        kotlin.jvm.internal.o.g(bgn, "bgn");
        kotlin.jvm.internal.o.g(end, "end");
        if (end.f436364d != bgn.f436364d) {
            com.tencent.mm.sdk.platformtools.m2.s("Matrix.battery.AbsTaskMonitorFeatureKt", "task tid mismatch: " + bgn + " vs " + end, null);
            return;
        }
        yg.e eVar = new yg.e(end, bgn, end);
        if (t(eVar)) {
            yg.d3 d3Var = eVar.f436476c;
            com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.AbsTaskMonitorFeatureKt", "onTaskReport: %s, jiffies = %s, millis = %s", ((yg.f) d3Var).f436365e, ((yg.f) d3Var).f436367g.f436542a, Long.valueOf(eVar.f436477d));
            v(eVar);
            List list = this.f436380b;
            if (((ArrayList) list).size() >= this.f436387i) {
                com.tencent.mm.sdk.platformtools.m2.s("Matrix.battery.AbsTaskMonitorFeatureKt", "task list overheat, size = " + ((ArrayList) list).size(), null);
                k();
            }
        }
    }

    public void w(String key, int i16) {
        yg.f fVarM;
        kotlin.jvm.internal.o.g(key, "key");
        yg.f fVar = (yg.f) ((ConcurrentHashMap) this.f436381c).remove(Integer.valueOf(i16));
        if (fVar == null || (fVarM = m(key, Process.myTid())) == null) {
            return;
        }
        fVarM.f436371k = true;
        u(fVar, fVarM);
    }

    public void x(String key, int i16) {
        kotlin.jvm.internal.o.g(key, "key");
        wi.e.f392165a.g("Matrix.battery.AbsTaskMonitorFeatureKt", 100, new a(key, i16));
        yg.f fVarM = m(key, Process.myTid());
        if (fVarM != null) {
            Map mTaskJiffiesTrace = this.f436381c;
            kotlin.jvm.internal.o.f(mTaskJiffiesTrace, "mTaskJiffiesTrace");
            ((ConcurrentHashMap) mTaskJiffiesTrace).put(Integer.valueOf(i16), fVarM);
        }
    }
}
