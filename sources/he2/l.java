package he2;

import java.util.Iterator;
import java.util.LinkedList;
import md2.k4;
import pp2.qa;
import qb2.fd;
import wq4.tf1;
import wq4.th1;
import x52.nl;
import yc2.i4;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f260848a = new l();

    /* renamed from: b, reason: collision with root package name */
    public static final int f260849b;

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f260850c;

    static {
        nl nlVar = nl.f420402a;
        f260849b = ((Number) ((o32.g) ((oh5.n) nl.f420559t4).getValue()).p()).intValue();
        f260850c = new int[]{14, 17, 15, 16};
    }

    public final LinkedList a(fd liveMsg) {
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        int i16 = f260849b;
        if (i16 == -1) {
            th1 th1VarP = liveMsg.p();
            LinkedList list = th1VarP != null ? th1VarP.getList(11) : null;
            return list == null ? new LinkedList() : list;
        }
        LinkedList linkedList = new LinkedList();
        if (i16 == -2) {
            tf1 tf1Var = new tf1();
            tf1Var.set(0, 8);
            tf1Var.set(4, "\u9690\u8eab");
            linkedList.add(tf1Var);
            return linkedList;
        }
        if (i16 != -3) {
            tf1 tf1Var2 = new tf1();
            tf1Var2.set(2, Integer.valueOf(i16));
            tf1Var2.set(0, 2);
            linkedList.add(tf1Var2);
            return linkedList;
        }
        tf1 tf1Var3 = new tf1();
        tf1Var3.set(0, 8);
        tf1Var3.set(4, "\u9690\u8eab");
        linkedList.add(tf1Var3);
        tf1 tf1Var4 = new tf1();
        tf1Var4.set(2, Integer.valueOf(i16));
        tf1Var4.set(0, 2);
        linkedList.add(tf1Var4);
        return linkedList;
    }

    public final oh5.l b(fd liveMsg) {
        Object obj;
        Object next;
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        if (liveMsg.getType() != 10005) {
            return new oh5.l(Boolean.FALSE, -1);
        }
        LinkedList linkedListA = a(liveMsg);
        Iterator it = linkedListA.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((tf1) next).getInteger(0) == 8) {
                break;
            }
        }
        boolean z16 = next != null;
        Iterator it5 = linkedListA.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (ph5.z.D(f260850c, ((tf1) next2).getInteger(0))) {
                obj = next2;
                break;
            }
        }
        boolean z17 = obj != null;
        if (z16 || z17) {
            return new oh5.l(Boolean.FALSE, -1);
        }
        return new oh5.l(Boolean.TRUE, Integer.valueOf(k4.f304092a.t0(linkedListA)));
    }

    public final void c(int i16, boolean z16) {
        if (k4.f304092a.A1()) {
            lf0.g gVar = new lf0.g();
            gVar.o("type", i16);
            gVar.o("notice_type", z16 ? 2 : 1);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, i4.f434021t1, gVar.toString(), null, 4, null);
        }
    }
}
