package wu4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.repairer.config.forward.RepairerConfigRecentForwardCount;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.b9;
import com.tencent.mm.storage.c9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.x6;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.jvm.internal.o;
import nt0.kc;
import ph5.b0;
import ph5.g0;
import r53.i3;
import rg0.j1;
import wk5.i0;
import wk5.n0;

/* loaded from: classes8.dex */
public final class j {

    /* renamed from: b */
    public static final d f417542b = new d(null);

    /* renamed from: c */
    public static final String f417543c;

    /* renamed from: d */
    public static final oh5.g f417544d;

    /* renamed from: a */
    public c9 f417545a;

    static {
        StringBuilder sb6 = new StringBuilder();
        String strK = j1.b().k();
        o.f(strK, "getUserName(...)");
        byte[] bytes = strK.getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        sb6.append("_MMKV_KEY_RECENT_FORWARD_INFO_LIST");
        f417543c = sb6.toString();
        f417544d = oh5.h.a(c.f417539d);
    }

    public j() {
        if (!l.f417546a) {
            PriorityQueue priorityQueue = new PriorityQueue(10, new k());
            LinkedList linkedList = new LinkedList();
            l.a(y2.USERINFO_RECENT_FORWARD_CONVERSATION_STRING_SYNC, priorityQueue);
            l.a(y2.USERINFO_RECENT_FORWARD_CONVERSATION_GROUP_STRING_SYNC, priorityQueue);
            while (priorityQueue.peek() != null) {
                linkedList.add((b9) priorityQueue.poll());
            }
            c9 c9VarB = b();
            c9VarB.f183303d.addAll(0, linkedList);
            f(c9VarB);
            l.f417546a = true;
            m2.j("RecentForwardStorage", "dataTransfer: infoList.size:" + linkedList.size(), null);
        }
        c9 c9VarB2 = b();
        if (c9VarB2.f183303d.size() == 0) {
            return;
        }
        if (c9VarB2.f183304e == 0) {
            LinkedList<b9> info_list = c9VarB2.f183303d;
            o.f(info_list, "info_list");
            for (b9 b9Var : info_list) {
                b9Var.f183288g = 1;
                LinkedList linkedList2 = b9Var.f183289h;
                x6 x6Var = new x6();
                x6Var.f183893d = 1;
                long j16 = b9Var.f183286e;
                x6Var.f183894e = j16 - (j16 % 86400000);
                linkedList2.add(x6Var);
            }
            m2.j("MicroMsg.RecentForwardInfoStorage", "initForwardDataList, size:" + c9VarB2.f183303d.size(), null);
            f(c9VarB2);
        }
        i();
    }

    public final boolean a(String userName) {
        o.g(userName, "userName");
        c9 c9VarB = b();
        LinkedList<b9> info_list = c9VarB.f183303d;
        o.f(info_list, "info_list");
        for (b9 b9Var : info_list) {
            if (o.b(b9Var.f183285d, userName)) {
                c9VarB.f183303d.remove(b9Var);
                f(c9VarB);
                m2.j("MicroMsg.RecentForwardInfoStorage", "deleteShareInfo: " + userName + ' ', null);
                return true;
            }
        }
        m2.e("MicroMsg.RecentForwardInfoStorage", "deleteShareInfo: " + userName + " is fail", null);
        return false;
    }

    public final c9 b() {
        c9 c9Var = this.f417545a;
        if (c9Var != null) {
            return c9Var;
        }
        c9 c9Var2 = new c9();
        d dVar = f417542b;
        r4 r4VarA = d.a(dVar);
        String str = f417543c;
        if (r4VarA.f(str)) {
            byte[] bArrJ = d.a(dVar).j(str);
            if (bArrJ != null) {
                c9Var2.parseFrom(bArrJ);
            }
        } else {
            byte[] bArrJ2 = d.a(dVar).j("MMKV_KEY_RECENT_FORWARD_INFO_LIST");
            if (bArrJ2 != null) {
                c9Var2.parseFrom(bArrJ2);
            }
            f(c9Var2);
        }
        this.f417545a = c9Var2;
        return c9Var2;
    }

    public final void c(LinkedList linkedList, LinkedList linkedList2, int i16, int i17) {
        Iterator it = linkedList.iterator();
        o.f(it, "iterator(...)");
        while (it.hasNext() && linkedList2.size() < i16) {
            Object next = it.next();
            o.f(next, "next(...)");
            b9 b9Var = (b9) next;
            String str = b9Var.f183285d;
            o.d(str);
            boolean z16 = false;
            if (!n0.A(str, ",", false, 2, null)) {
                d3 d3VarQ = ((u1) ((i3) j1.s(i3.class))).fa().q(str);
                p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(str);
                if (d3VarQ != null && !d3VarQ.r2() && p3VarP != null && !i0.n("hidden_conv_parent", p3VarP.Z0(), true)) {
                    z16 = true;
                }
            }
            if (!z16) {
                it.remove();
                a(str);
            } else if (i17 == -1) {
                linkedList2.add(str);
                it.remove();
            } else if (i17 != 1) {
                if (i17 == 2 && b9Var.f183287f == 2) {
                    linkedList2.add(str);
                    it.remove();
                }
            } else if (b9Var.f183287f != 2) {
                linkedList2.add(str);
                it.remove();
            }
        }
    }

    public final List d(int i16, int i17, int i18) {
        i();
        m2.j("MicroMsg.RecentForwardInfoStorage", "start query frequentCount:" + i16 + ", recentCount:" + i17 + ", type:" + i18, null);
        if (i16 <= 0 && i17 <= 0) {
            return d(5, 5, i18);
        }
        Object objClone = b().f183303d.clone();
        o.e(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.tencent.mm.storage.RecentForwardInfo>");
        LinkedList linkedList = (LinkedList) objClone;
        LinkedList linkedList2 = new LinkedList();
        c(linkedList, linkedList2, i16, i18);
        if (linkedList.size() > 1) {
            g0.t(linkedList, new e());
        }
        c(linkedList, linkedList2, i16 + i17, i18);
        return linkedList2;
    }

    public final List e() {
        List listD = d(b.a(), qy1.d.g().c(new RepairerConfigRecentForwardCount()), -1);
        m2.j("MicroMsg.RecentForwardInfoStorage", "[query] list size=" + listD.size(), null);
        return listD;
    }

    public final void f(c9 c9Var) {
        d.a(f417542b).D(f417543c, c9Var.toByteArray());
        this.f417545a = c9Var;
    }

    public final void g(String str) {
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        if (z16) {
            h(b0.c(str));
        }
    }

    public final void h(List list) {
        StringBuilder sb6 = new StringBuilder("updateForwardInfo :");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        m2.j("MicroMsg.RecentForwardInfoStorage", sb6.toString(), null);
        if (list != null && (list.isEmpty() ^ true)) {
            c9 c9VarB = b();
            long jC = kc.c();
            ArrayList arrayList = new ArrayList();
            Iterator it = c9VarB.f183303d.iterator();
            o.f(it, "iterator(...)");
            while (it.hasNext()) {
                b9 b9Var = (b9) it.next();
                if (list.contains(b9Var.f183285d)) {
                    b9Var.f183286e = jC;
                    b9Var.f183288g++;
                    long j16 = jC - (jC % 86400000);
                    LinkedList count_list = b9Var.f183289h;
                    o.f(count_list, "count_list");
                    x6 x6Var = (x6) ph5.n0.i0(count_list);
                    if (x6Var != null && x6Var.f183894e == j16) {
                        ((x6) ph5.n0.g0(count_list)).f183893d++;
                    } else {
                        x6 x6Var2 = new x6();
                        x6Var2.f183893d = 1;
                        x6Var2.f183894e = j16;
                        count_list.add(x6Var2);
                    }
                    arrayList.add(b9Var.f183285d);
                    if (arrayList.size() == list.size()) {
                        break;
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!arrayList.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                String str = (String) it5.next();
                LinkedList linkedList = c9VarB.f183303d;
                b9 b9Var2 = new b9();
                b9Var2.f183285d = str;
                b9Var2.f183286e = jC;
                b9Var2.f183287f = f417542b.b(str);
                b9Var2.f183288g = 1;
                LinkedList linkedList2 = b9Var2.f183289h;
                x6 x6Var3 = new x6();
                x6Var3.f183893d = 1;
                x6Var3.f183894e = jC - (jC % 86400000);
                linkedList2.add(x6Var3);
                linkedList.add(b9Var2);
            }
            LinkedList info_list = c9VarB.f183303d;
            o.f(info_list, "info_list");
            c9VarB.f183303d = new LinkedList(ph5.n0.D0(info_list, new g(new f())));
            f(c9VarB);
        }
    }

    public final void i() {
        int i16;
        c9 c9VarB = b();
        long j16 = c9VarB.f183304e;
        long jC = kc.c();
        if (jC - (jC % 86400000) > j16) {
            long jC2 = kc.c() - 2592000000L;
            long j17 = jC2 - (jC2 % 86400000);
            m2.j("MicroMsg.RecentForwardInfoStorage", "start updateInfoListForTime " + c9VarB.f183304e + ", " + j17, null);
            c9VarB.f183304e = kc.c();
            Iterator it = c9VarB.f183303d.iterator();
            o.f(it, "iterator(...)");
            while (it.hasNext()) {
                b9 b9Var = (b9) it.next();
                long j18 = b9Var.f183286e;
                LinkedList linkedList = b9Var.f183289h;
                if (j18 < j17) {
                    b9Var.f183288g = 0;
                    linkedList.clear();
                } else {
                    Iterator it5 = linkedList.iterator();
                    o.f(it5, "iterator(...)");
                    while (it5.hasNext()) {
                        x6 x6Var = (x6) it5.next();
                        if (x6Var.f183894e < j17) {
                            b9Var.f183288g -= x6Var.f183893d;
                            it5.remove();
                        }
                    }
                }
            }
            LinkedList info_list = c9VarB.f183303d;
            o.f(info_list, "info_list");
            LinkedList linkedList2 = new LinkedList(ph5.n0.D0(info_list, new i(new h())));
            c9VarB.f183303d = linkedList2;
            Iterator it6 = linkedList2.iterator();
            int i17 = 0;
            while (true) {
                if (!it6.hasNext()) {
                    i17 = -1;
                    break;
                } else {
                    if (((b9) it6.next()).f183288g == 0) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
            if (i17 != -1 && (i16 = i17 + 20) < c9VarB.f183303d.size()) {
                List listSubList = c9VarB.f183303d.subList(0, i16);
                o.f(listSubList, "subList(...)");
                LinkedList linkedList3 = new LinkedList();
                linkedList3.addAll(listSubList);
                c9VarB.f183303d = linkedList3;
            }
            f(c9VarB);
        }
    }
}
