package bg3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import pb3.r0;
import pb3.s0;

/* loaded from: classes.dex */
public final class h extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final List f15701d = new ArrayList();

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        ArrayList arrayList = new ArrayList();
        List list = this.f15701d;
        Iterator it = ((ArrayList) list).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            i16++;
            e eVar = (e) it.next();
            if (!(eVar instanceof d)) {
                arrayList.add(eVar);
            } else if (i16 < ((ArrayList) list).size()) {
                ListIterator listIterator = ((ArrayList) list).listIterator(i16);
                while (true) {
                    if (!listIterator.hasNext()) {
                        break;
                    }
                    e eVar2 = (e) listIterator.next();
                    m2.j("MicroMsg.InfoDataSource", "label child at " + eVar2.i() + ": " + eVar2, null);
                    if ((eVar2 instanceof c) && ((c) eVar2).j()) {
                        m2.j("MicroMsg.InfoDataSource", "has child: " + eVar, null);
                        arrayList.add(eVar);
                        break;
                    }
                    if (eVar2 instanceof d) {
                        StringBuilder sb6 = new StringBuilder("meet the next label, no children: ");
                        d dVar = (d) eVar;
                        sb6.append(d.j(dVar, 0, 0, 0, false, 7, null));
                        m2.j("MicroMsg.InfoDataSource", sb6.toString(), null);
                        arrayList.add(d.j(dVar, 0, 0, 0, false, 7, null));
                        break;
                    }
                }
                StringBuilder sb7 = new StringBuilder("no visible children: ");
                d dVar2 = (d) eVar;
                sb7.append(d.j(dVar2, 0, 0, 0, false, 7, null));
                m2.j("MicroMsg.InfoDataSource", sb7.toString(), null);
                arrayList.add(d.j(dVar2, 0, 0, 0, false, 7, null));
            } else {
                m2.j("MicroMsg.InfoDataSource", "no more elements, no children: " + d.j((d) eVar, 0, 0, 0, false, 7, null), null);
            }
        }
        r0 r0Var = s0.f326480a;
        return r0Var.a(scope, r0Var.b(arrayList.size(), request, new g(arrayList)));
    }
}
