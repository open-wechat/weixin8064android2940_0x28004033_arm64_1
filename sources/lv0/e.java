package lv0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import s53.i0;
import wq4.b20;
import wq4.lq4;
import wq4.nq4;
import wq4.oq4;

/* loaded from: classes7.dex */
public class e implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f300825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f300826e;

    public e(f fVar, ArrayList arrayList) {
        this.f300826e = fVar;
        this.f300825d = arrayList;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        g gVar;
        oq4 oq4Var;
        LinkedList linkedList;
        if (n1Var.getType() == 681 && (gVar = ((j) n1Var).f300838e) != null) {
            gVar.getClass();
            nq4 nq4Var = gVar.f300834b.f300836a;
            int i18 = ((b20) ((h) gVar.getReqObj()).f300835a.f405106d.f396095e.getLast()).f395256d;
            f fVar = this.f300826e;
            final ArrayList arrayList = this.f300825d;
            if (nq4Var != null && (oq4Var = nq4Var.f405927e) != null && (linkedList = oq4Var.f406740e) != null) {
                final int iIntValue = linkedList.size() > 0 ? ((Integer) nq4Var.f405927e.f406740e.getLast()).intValue() : -1;
                final lq4 lq4Var = nq4Var.f405927e.f406741f.size() > 0 ? (lq4) nq4Var.f405927e.f406741f.getLast() : new lq4();
                List list = (List) fVar.f300831d.get(i18);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((s53.v) it.next()).z3(iIntValue, lq4Var, (i0) arrayList.get(0));
                    }
                }
                zq.g.c(s53.w.class, Integer.valueOf(i18), new zq.o() { // from class: lv0.e$$b
                    @Override // zq.o
                    public final boolean a(zq.n nVar) {
                        ((xr2.a0) ((s53.w) nVar)).b(iIntValue, lq4Var, (i0) arrayList.get(0));
                        return false;
                    }
                });
                List list2 = (List) fVar.f300832e.get(i18);
                if (list2 != null) {
                    Iterator it5 = list2.iterator();
                    if (it5.hasNext()) {
                        s.e.a(it5.next());
                        oq4 oq4Var2 = nq4Var.f405927e;
                        LinkedList linkedList2 = oq4Var2.f406740e;
                        LinkedList linkedList3 = oq4Var2.f406741f;
                        throw null;
                    }
                    return;
                }
                return;
            }
            List list3 = (List) fVar.f300831d.get(i18);
            if (list3 != null) {
                Iterator it6 = list3.iterator();
                while (it6.hasNext()) {
                    ((s53.v) it6.next()).z3(-1, new lq4(), (i0) arrayList.get(0));
                }
            }
            zq.g.c(s53.w.class, Integer.valueOf(i18), new zq.o() { // from class: lv0.e$$a
                @Override // zq.o
                public final boolean a(zq.n nVar) {
                    ((xr2.a0) ((s53.w) nVar)).b(-1, new lq4(), (i0) arrayList.get(0));
                    return false;
                }
            });
            List list4 = (List) fVar.f300832e.get(i18);
            if (list4 != null) {
                Iterator it7 = list4.iterator();
                if (it7.hasNext()) {
                    s.e.a(it7.next());
                    LinkedList linkedList4 = new LinkedList();
                    LinkedList linkedList5 = new LinkedList();
                    for (int i19 = 0; i19 < arrayList.size(); i19++) {
                        linkedList4.add(new lq4());
                        linkedList5.add(-1);
                    }
                    throw null;
                }
            }
        }
    }
}
