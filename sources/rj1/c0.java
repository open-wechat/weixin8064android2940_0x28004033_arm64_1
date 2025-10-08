package rj1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rg0.j1;

/* loaded from: classes6.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f346473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346474e;

    public c0(List list, int i16) {
        this.f346473d = list;
        this.f346474e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        int i16 = this.f346474e;
        p1 p1Var = p1.f89025a;
        List<String[]> items = this.f346473d;
        kotlin.jvm.internal.o.g(items, "items");
        p1 p1Var2 = p1.f89025a;
        if (p1.e(p1Var2.r(i16))) {
            int iM = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.m(i16);
            ArrayList arrayList = new ArrayList();
            for (String[] strArr : items) {
                int i17 = Integer.parseInt(strArr[2]);
                String str = strArr[3];
                Iterable<rn0.q0> iterableI0 = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(Long.parseLong(strArr[0]), strArr[1]).f347349i;
                if (i17 > 0) {
                    kotlin.jvm.internal.o.d(iterableI0);
                    iterableI0 = ph5.n0.I0(iterableI0, i17);
                }
                kotlin.jvm.internal.o.f(iterableI0, "let(...)");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(iterableI0, 10));
                for (rn0.q0 q0Var : iterableI0) {
                    String str2 = q0Var.f347509e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    arrayList2.add(new com.tencent.mm.plugin.brandservice.ui.timeline.preload.x0(str2, q0Var.f347516o, str));
                }
                ph5.h0.u(arrayList, arrayList2);
            }
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.brandservice.ui.timeline.preload.x0 x0Var = (com.tencent.mm.plugin.brandservice.ui.timeline.preload.x0) it.next();
                arrayList3.add(new com.tencent.mm.plugin.brandservice.ui.timeline.preload.v0(x0Var.f89093a, p1Var2.j(x0Var.f89094b), x0Var.f89095c));
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                com.tencent.mm.plugin.brandservice.ui.timeline.preload.v0 v0Var = (com.tencent.mm.plugin.brandservice.ui.timeline.preload.v0) next;
                String str3 = v0Var.f89082a;
                if (!(!vk4.i.o(str3) || p1.f89033i.b(str3, v0Var.f89083b))) {
                    arrayList4.add(next);
                }
            }
            int size = arrayList4.size();
            int iMax = Math.max(arrayList4.size() - iM, 0);
            List listI0 = ph5.n0.I0(arrayList4, iM);
            if (!listI0.isEmpty()) {
                ((f0) ((sj1.u) j1.s(sj1.u.class))).C(i16, size, listI0.size(), listI0.size() / size, iMax, iM);
                p1Var2.d(listI0, i16, iMax, 1);
                StringBuilder sb6 = new StringBuilder("preloadData preloadByInfoIdAndBuffer toStrip:");
                sb6.append(iM);
                sb6.append(" strip:");
                sb6.append(iMax);
                sb6.append(" dispatch:");
                ArrayList arrayList5 = new ArrayList(ph5.d0.q(listI0, 10));
                Iterator it6 = listI0.iterator();
                while (it6.hasNext()) {
                    arrayList5.add(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.d(((com.tencent.mm.plugin.brandservice.ui.timeline.preload.v0) it6.next()).f89082a));
                }
                sb6.append(arrayList5);
                m2.j("MicroMsg.PreloadLogic", sb6.toString(), null);
            }
        }
    }
}
