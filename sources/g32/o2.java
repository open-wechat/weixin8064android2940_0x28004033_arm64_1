package g32;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.al2;
import wq4.co2;
import wq4.do2;
import wq4.is0;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.u06;

/* loaded from: classes2.dex */
public class o2 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public sp2.f f235608t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(List stats, al2 al2Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(stats, "stats");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        co2 co2Var = new co2();
        ArrayList<u06> arrayList = new ArrayList();
        Iterator it = stats.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!(((u06) next).getLong(0) == 0)) {
                arrayList.add(next);
            }
        }
        for (u06 u06Var : arrayList) {
            u06Var.set(10, Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0));
            fk2.d4.f230249p0.c(u06Var, "Finder.CgiFinderStatsReport");
        }
        lVar.f66574a = co2Var;
        co2Var.getList(1).addAll(stats);
        co2Var.set(2, np2.c.f(al2Var));
        i4 i4Var = i4.f235504a;
        co2Var.set(3, i4Var.b(3776, al2Var));
        co2Var.set(5, Long.valueOf(kc.c()));
        is0 is0VarM = i4Var.m();
        is0VarM.set(9, A());
        co2Var.set(4, is0VarM);
        rq0 rq0Var = (rq0) co2Var.getCustom(3);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(stats, 10));
        Iterator it5 = stats.iterator();
        while (it5.hasNext()) {
            u06 u06Var2 = (u06) it5.next();
            arrayList2.add(new oh5.l(Integer.valueOf(u06Var2.getInteger(10)), Long.valueOf(u06Var2.getLong(0))));
        }
        i4Var.h(rq0Var, arrayList2, al2Var);
        do2 do2Var = new do2();
        do2Var.set(0, new kd());
        kd kdVar = (kd) do2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = do2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderstatsreport";
        lVar.f66577d = 3776;
        k(lVar.a());
        this.f235608t = sp2.f.f357892f;
    }

    public synchronized LinkedList A() {
        LinkedList linkedList;
        linkedList = new LinkedList();
        linkedList.addAll(fk2.p1.f230543a.f());
        return linkedList;
    }

    @Override // qp2.j
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void z(int i16, int i17, String str, do2 resp, com.tencent.mm.modelbase.n1 n1Var) {
        kotlin.jvm.internal.o.g(resp, "resp");
        if (i16 >= 4) {
            this.f235608t = sp2.f.f357890d;
        }
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return this.f235608t;
    }
}
