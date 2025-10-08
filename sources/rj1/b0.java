package rj1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rg0.j1;

/* loaded from: classes6.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f346467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346468e;

    public b0(List list, int i16) {
        this.f346467d = list;
        this.f346468e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f346468e;
        p1 p1Var = p1.f89025a;
        List<List> items = this.f346467d;
        kotlin.jvm.internal.o.g(items, "items");
        if (!items.isEmpty()) {
            p1 p1Var2 = p1.f89025a;
            int i17 = i16 != 1 ? i16 != 2 ? 0 : 2 : 1;
            if (i17 != 0) {
                for (List list : items) {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr = new Object[11];
                    objArr[0] = Integer.valueOf(i17);
                    objArr[1] = p1Var2.p(list, 3, "");
                    objArr[2] = eo.r0.a((String) list.get(0));
                    objArr[3] = p1Var2.p(list, 4, "");
                    objArr[4] = p1Var2.p(list, 5, "");
                    objArr[5] = 1;
                    objArr[6] = list.get(1);
                    objArr[7] = p1Var2.p(list, 6, "");
                    objArr[8] = p1Var2.p(list, 7, "");
                    objArr[9] = p1Var2.p(list, 8, "");
                    objArr[10] = Integer.valueOf((kotlin.jvm.internal.o.b(list.get(1), "-1") && vk4.i.l((String) list.get(0))) ? 1 : 0);
                    g0Var.c(16468, objArr);
                }
            }
            if (p1.e(p1Var2.r(i16))) {
                int iM = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.m(i16);
                ArrayList arrayList = new ArrayList();
                for (Object obj : items) {
                    if (!(!vk4.i.l((String) ((List) obj).get(0)))) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    List list2 = (List) it.next();
                    arrayList2.add(new com.tencent.mm.plugin.brandservice.ui.timeline.preload.v0((String) list2.get(0), p1Var2.j(Integer.parseInt((String) list2.get(1))), (String) p1Var2.p(list2, 2, "")));
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    Object next = it5.next();
                    com.tencent.mm.plugin.brandservice.ui.timeline.preload.v0 v0Var = (com.tencent.mm.plugin.brandservice.ui.timeline.preload.v0) next;
                    String str = v0Var.f89082a;
                    if (!(!vk4.i.o(str) || p1.f89033i.b(str, v0Var.f89083b))) {
                        arrayList3.add(next);
                    }
                }
                int size = arrayList3.size();
                int iMax = Math.max(arrayList3.size() - iM, 0);
                List listI0 = ph5.n0.I0(arrayList3, iM);
                if (!listI0.isEmpty()) {
                    ((f0) ((sj1.u) j1.s(sj1.u.class))).C(i16, size, listI0.size(), listI0.size() / size, iMax, iM);
                    p1Var2.d(listI0, i16, iMax, 1);
                    StringBuilder sb6 = new StringBuilder("preloadData preloadByIdAndUrls toStrip:");
                    sb6.append(iM);
                    sb6.append(" strip:");
                    sb6.append(iMax);
                    sb6.append(" dispatch:");
                    ArrayList arrayList4 = new ArrayList(ph5.d0.q(listI0, 10));
                    Iterator it6 = listI0.iterator();
                    while (it6.hasNext()) {
                        arrayList4.add(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.d(((com.tencent.mm.plugin.brandservice.ui.timeline.preload.v0) it6.next()).f89082a));
                    }
                    sb6.append(arrayList4);
                    m2.j("MicroMsg.PreloadLogic", sb6.toString(), null);
                }
            }
        }
    }
}
