package wx1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.ls4;
import wq4.ms4;
import wq4.ns4;

/* loaded from: classes14.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final ns4 a() {
        byte[] bArrA = gx1.c.a("hell_pge_sttics_d_1");
        if (bArrA == null) {
            return null;
        }
        if (bArrA.length == 0) {
            return null;
        }
        ns4 ns4Var = new ns4();
        try {
            ns4Var.parseFrom(bArrA);
            return ns4Var;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.PageStatisticsDao", e16, "_read, exception: " + e16.getMessage(), new Object[0]);
            return null;
        }
    }

    public final ns4 b() {
        byte[] bArrA = gx1.c.a("hell_pge_sttics_d_3");
        if (bArrA == null) {
            return null;
        }
        if (bArrA.length == 0) {
            return null;
        }
        ns4 ns4Var = new ns4();
        try {
            ns4Var.parseFrom(bArrA);
            return ns4Var;
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.PageStatisticsDao", e16, "_readWith78Event, exception: " + e16.getMessage(), new Object[0]);
            return null;
        }
    }

    public final void c(ns4 ns4Var) {
        try {
            gx1.c.d("hell_pge_sttics_d_1", ns4Var.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.PageStatisticsDao", e16, "_write, exception: " + e16.getMessage(), new Object[0]);
        }
    }

    public final void d(ns4 ns4Var) {
        try {
            gx1.c.d("hell_pge_sttics_d_3", ns4Var.toByteArray());
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.PageStatisticsDao", e16, "_writeWith78Event, exception: " + e16.getMessage(), new Object[0]);
        }
    }

    public final synchronized ls4 e() {
        ns4 ns4VarA = a();
        if (ns4VarA == null) {
            return null;
        }
        if (ns4VarA.f405983d.isEmpty()) {
            return null;
        }
        return ((ms4) ns4VarA.f405983d.getLast()).f405127e;
    }

    public final synchronized ls4 f() {
        ns4 ns4VarB = b();
        if (ns4VarB == null) {
            return null;
        }
        if (ns4VarB.f405983d.isEmpty()) {
            return null;
        }
        return ((ms4) ns4VarB.f405983d.getLast()).f405127e;
    }

    public final synchronized ls4 g(String str, int i16) {
        if (str == null) {
            return null;
        }
        ns4 ns4VarA = a();
        if (ns4VarA == null) {
            return null;
        }
        String str2 = str + i16;
        LinkedList<ms4> map = ns4VarA.f405983d;
        o.f(map, "map");
        for (ms4 ms4Var : map) {
            if (o.b(str2, ms4Var.f405126d)) {
                return ms4Var.f405127e;
            }
        }
        return null;
    }

    public final synchronized ls4 h(String str, int i16) {
        if (str == null) {
            return null;
        }
        ns4 ns4VarB = b();
        if (ns4VarB == null) {
            return null;
        }
        String str2 = str + i16;
        LinkedList<ms4> map = ns4VarB.f405983d;
        o.f(map, "map");
        for (ms4 ms4Var : map) {
            if (o.b(str2, ms4Var.f405126d)) {
                return ms4Var.f405127e;
            }
        }
        return null;
    }

    public final synchronized void i() {
        if (fx1.b.o()) {
            m2.j("HABBYGE-MALI.PageStatisticsDao", "resetWith78Event", null);
            gx1.c.d("hell_pge_sttics_d_3", new byte[0]);
        }
    }

    public final synchronized void j(ls4 statics) {
        boolean z16;
        o.g(statics, "statics");
        ns4 ns4VarA = a();
        if (ns4VarA == null) {
            ns4VarA = new ns4();
        }
        String str = statics.f404370e + statics.f404371f;
        LinkedList map = ns4VarA.f405983d;
        o.f(map, "map");
        Iterator it = map.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            ms4 ms4Var = (ms4) it.next();
            if (o.b(str, ms4Var.f405126d)) {
                ms4Var.f405127e = statics;
                z16 = true;
                break;
            }
        }
        if (!z16) {
            ms4 ms4Var2 = new ms4();
            ms4Var2.f405126d = str;
            ms4Var2.f405127e = statics;
            ns4VarA.f405983d.add(ms4Var2);
        }
        c(ns4VarA);
    }

    public final synchronized void k(ls4 statics) {
        boolean z16;
        o.g(statics, "statics");
        ns4 ns4VarB = b();
        if (ns4VarB == null) {
            ns4VarB = new ns4();
        }
        String str = statics.f404370e + statics.f404371f;
        LinkedList map = ns4VarB.f405983d;
        o.f(map, "map");
        Iterator it = map.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            ms4 ms4Var = (ms4) it.next();
            if (o.b(str, ms4Var.f405126d)) {
                ms4Var.f405127e = statics;
                z16 = true;
                break;
            }
        }
        if (!z16) {
            ms4 ms4Var2 = new ms4();
            ms4Var2.f405126d = str;
            ms4Var2.f405127e = statics;
            ns4VarB.f405983d.add(ms4Var2);
        }
        d(ns4VarB);
    }
}
