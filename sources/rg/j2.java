package rg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f345316d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(m2 m2Var) {
        super(0);
        this.f345316d = m2Var;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.l lVar;
        m2 m2Var = this.f345316d;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) m2Var.f345346c;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            f2 f2Var = (f2) ((Map.Entry) it.next()).getValue();
            String str = f2Var.f345276e;
            kotlin.jvm.internal.o.d(str);
            f2 f2VarA = m2Var.a(str, f2Var.f345275d);
            if (f2VarA == null) {
                lVar = null;
            } else {
                yg.d3 dlt = f2VarA.a(f2Var).f436476c;
                String str2 = ((f2) dlt).f345276e;
                kotlin.jvm.internal.o.d(str2);
                kotlin.jvm.internal.o.f(dlt, "dlt");
                lVar = new oh5.l(str2, Long.valueOf(m2Var.b((f2) dlt)));
            }
            arrayList.add(lVar);
        }
        return ph5.n0.Q0(ph5.n0.T(arrayList));
    }
}
