package pz3;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.q2;
import nz3.p;
import pb3.q0;
import ph5.n0;
import rg0.j1;
import ug0.k;
import us4.i;

/* loaded from: classes4.dex */
public final class d extends qb3.a {
    @Override // qb3.a, qb3.f
    public /* bridge */ /* synthetic */ j a(i iVar, Object obj) {
        SnsMethodCalculate.markStartTimeMs("getData", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveListDataSource");
        j jVarA = a(iVar, (qb3.c) obj);
        SnsMethodCalculate.markEndTimeMs("getData", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveListDataSource");
        return jVarA;
    }

    @Override // qb3.a
    /* renamed from: c */
    public j a(i scope, qb3.c request) {
        c1 c1VarA;
        Object objPrevious;
        Object next;
        SnsMethodCalculate.markStartTimeMs("getData", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveListDataSource");
        o.g(scope, "scope");
        o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(g.class);
        }
        f fVar = (f) ((g) c1VarA).C3(f.class);
        List<p> listQ3 = fVar.Q3(request);
        kotlin.jvm.internal.i iVar = null;
        if (!(!listQ3.isEmpty())) {
            listQ3 = null;
        }
        boolean z16 = false;
        if (listQ3 != null) {
            m2.j("MicroMsg.Improve.DataFlow", "=====request db data start key:" + request.f335201d + "=====", null);
            for (p pVar : listQ3) {
                m2.j("MicroMsg.Improve.DataFlow", String.valueOf(pVar), null);
                Iterator it = dVar.f335204c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((a) next).k().G0() == pVar.G0() && pVar.G0() != 0) {
                        break;
                    }
                }
                if (next != null) {
                    m2.e("MicroMsg.Improve.DataFlow", "sth. error,delete " + pVar, null);
                    fVar.E3(pVar, false, true);
                } else {
                    dVar.f335204c.add(new a(pVar, z16, 2, iVar));
                }
            }
            dVar.f335203b = true;
            ArrayList arrayList = dVar.f335204c;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (!((a) objPrevious).k().isAd()) {
                    break;
                }
            }
            a aVar = (a) objPrevious;
            if (aVar == null) {
                aVar = (a) n0.g0(dVar.f335204c);
            }
            dVar.f335205d = aVar.k().getStringSeq();
            m2.j("MicroMsg.Improve.DataFlow", "=====request db data finish key:" + dVar.f335205d + "=====", null);
        }
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        i.d(scope, null, new q0(h2VarB, dVar, null), 1, null);
        SnsMethodCalculate.markEndTimeMs("getData", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveListDataSource");
        return h2VarB;
    }
}
