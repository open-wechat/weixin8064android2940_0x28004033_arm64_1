package rj1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.z8;

/* loaded from: classes6.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f346532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346533e;

    public y(List list, int i16) {
        this.f346532d = list;
        this.f346533e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bk1.z zVar = bk1.z.f16660a;
        List<rn0.j0> items = this.f346532d;
        kotlin.jvm.internal.o.g(items, "items");
        bk1.z.f16663d = 0L;
        ((LinkedList) bk1.z.f16664e).clear();
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (rn0.j0 j0Var : items) {
            LinkedList items2 = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(j0Var.f347340h, j0Var.f347339g).f347349i;
            kotlin.jvm.internal.o.f(items2, "items");
            ph5.h0.u(arrayList, items2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = ((rn0.q0) next).f347509e;
            if (str == null ? false : vk4.i.l(str)) {
                arrayList2.add(next);
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            int i16 = this.f346533e;
            if (!zHasNext) {
                linkedList.size();
                zVar.a(linkedList, i16);
                return;
            }
            rn0.q0 q0Var = (rn0.q0) it5.next();
            z8 z8Var = new z8();
            String Url = q0Var.f347509e;
            z8Var.f415817e = Url;
            bk1.z zVar2 = bk1.z.f16660a;
            kotlin.jvm.internal.o.f(Url, "Url");
            z8Var.f415816d = zVar2.b(Url);
            z8Var.f415819g = q0Var.f347516o;
            z8Var.f415820h = q0Var.L;
            if (i16 != 0) {
                if (q0Var.I == 1) {
                    z8Var.f415818f = 3;
                } else {
                    z8Var.f415818f = 1;
                }
                linkedList.add(z8Var);
            } else if (q0Var.I == 1) {
                z8Var.f415818f = 2;
                linkedList.add(z8Var);
            }
        }
    }
}
