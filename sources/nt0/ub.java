package nt0;

import com.google.android.gms.gcm.Task;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.bu3;
import wq4.cu3;

/* loaded from: classes15.dex */
public final class ub {

    /* renamed from: c */
    public static final int f314497c = 500547758 + 1;

    /* renamed from: d */
    public static final int f314498d = 500547758 + 2;

    /* renamed from: e */
    public static ub f314499e;

    /* renamed from: a */
    public long f314500a = 0;

    /* renamed from: b */
    public final Map f314501b;

    public ub() {
        HashMap map = new HashMap();
        this.f314501b = map;
        map.put(Integer.valueOf(f314497c), new hb(this));
        map.put(Integer.valueOf(f314498d), new lb(this));
        map.put(24, new mb(this));
        map.put(25, new nb(this));
        map.put(26, new ob(this));
        map.put(10071, new pb(this));
        map.put(10076, new qb(this));
        map.put(19, new rb(this));
        map.put(10112, new sb(this));
        map.put(10113, new xa(this));
        map.put(10114, new ya(this));
        map.put(10115, new za(this));
        map.put(Integer.valueOf(Task.EXTRAS_LIMIT_BYTES), new ab(this));
        map.put(10241, new bb(this));
        map.put(15, new cb(this));
        map.put(16, new db(this));
        map.put(27, new eb(this));
        map.put(38, new fb(this));
        map.put(10090, new gb(this));
        map.put(10237, new ib(this));
        map.put(10238, new jb(this));
        map.put(10239, new kb(this));
    }

    public static void b(int i16, String str) {
        LinkedList linkedList = new LinkedList();
        bu3 bu3Var = new bu3();
        bu3Var.f395920d = i16;
        bu3Var.f395921e = str;
        linkedList.add(bu3Var);
        c(linkedList);
    }

    public static void c(LinkedList linkedList) {
        if (rg0.j1.b().m()) {
            rg0.j1.b();
            if (rg0.m.s()) {
                return;
            }
            cu3 cu3Var = new cu3();
            cu3Var.f396777e = linkedList;
            cu3Var.f396776d = linkedList != null ? linkedList.size() : 0;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(36, cu3Var));
        }
    }

    public static ub d() {
        if (f314499e == null) {
            f314499e = new ub();
        }
        return f314499e;
    }

    public void a(int i16, Object... objArr) {
        tb tbVar = (tb) ((HashMap) this.f314501b).get(Integer.valueOf(i16));
        if (tbVar == null) {
            return;
        }
        va vaVarE = e();
        LinkedList linkedList = vaVarE.f314512d;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                linkedList.add(tbVar.b(i16, objArr));
                break;
            }
            ua uaVar = (ua) it.next();
            if (uaVar.f314494d == i16) {
                tbVar.c(uaVar, objArr);
                break;
            }
        }
        f(vaVarE);
    }

    public final va e() {
        if (rg0.j1.b().m()) {
            rg0.j1.b();
            if (!rg0.m.s() && rg0.j1.u().d() != null) {
                byte[] bArrH = com.tencent.mm.sdk.platformtools.x8.h((String) rg0.j1.u().d().l(8215, null));
                if (bArrH.length <= 0) {
                    return new va();
                }
                try {
                    va vaVar = new va();
                    vaVar.parseFrom(bArrH);
                    return vaVar;
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.StatisticsKVReportLogic", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                }
            }
        }
        return new va();
    }

    public final void f(va vaVar) {
        if (vaVar == null || !rg0.j1.b().m() || rg0.j1.u().d() == null) {
            return;
        }
        rg0.j1.b();
        if (rg0.m.s()) {
            return;
        }
        try {
            rg0.j1.u().d().w(8215, com.tencent.mm.sdk.platformtools.x8.l(vaVar.toByteArray()));
        } catch (IOException e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.StatisticsKVReportLogic", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
    }
}
