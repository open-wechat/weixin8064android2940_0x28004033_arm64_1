package dv0;

import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import java.util.LinkedList;
import nt0.kc;
import tq4.ci;
import wq4.b20;
import wq4.c20;
import wq4.ml4;
import wq4.nh5;
import wq4.qk4;

/* loaded from: classes11.dex */
public class f {

    /* renamed from: a */
    public int f216296a;

    /* renamed from: b */
    public final boolean f216297b;

    /* renamed from: c */
    public final qk4 f216298c;

    /* renamed from: d */
    public final v f216299d;

    /* renamed from: e */
    public final w f216300e;

    /* renamed from: f */
    public final e4 f216301f;

    public f(f2 f2Var, w wVar, boolean z16, qk4 qk4Var, v vVar) {
        LinkedList linkedList;
        LinkedList linkedList2;
        this.f216296a = 0;
        this.f216297b = false;
        this.f216298c = null;
        this.f216299d = null;
        e4 e4Var = new e4(rg0.j1.e().a(), new d4() { // from class: dv0.f$$a
            @Override // com.tencent.mm.sdk.platformtools.d4
            public final boolean onTimerExpired() {
                return this.f216302d.a(true);
            }
        }, true);
        this.f216301f = e4Var;
        this.f216299d = vVar;
        this.f216300e = wVar;
        this.f216297b = z16;
        this.f216298c = qk4Var;
        this.f216296a = 0;
        if (qk4Var != null) {
            nl.h hVar = nl.h.f312545a;
            String from = "SyncService-" + wVar.toString();
            kotlin.jvm.internal.o.g(from, "from");
        }
        f2.b("", (vVar == null || wVar == null) ? false : true);
        if (qk4Var == null) {
            f2.b("resp Not null", false);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SyncService", "CmdProcHandler %s NewSyncResponse is null", wVar);
            ((gv0.a) vVar).a(0);
            return;
        }
        if (!rg0.j1.a() || rg0.m.s() || rg0.j1.u() == null || rg0.j1.u().d() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncService", "CmdProcHandler %s accready:%s hold:%s accstg:%s ", wVar, Boolean.valueOf(rg0.j1.a()), Boolean.valueOf(rg0.m.s()), rg0.j1.u());
            ((gv0.a) vVar).a(0);
            return;
        }
        c20 c20Var = qk4Var.f408359e;
        int size = (c20Var == null || (linkedList2 = c20Var.f396095e) == null || linkedList2.size() <= 0) ? 0 : qk4Var.f408359e.f396095e.size();
        int iQ1 = x8.q1((Integer) ql3.f.w(size, new int[]{0, 1, 2, 3, 5, 10}, new Integer[]{Integer.valueOf(mc.CTRL_INDEX), 248, 247, 246, 245, 244, 243}));
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(99L, iQ1, 1L, false);
        if (!hv0.a.a()) {
            fVar.idkeyStat(99L, size > 0 ? 221L : 218L, 1L, false);
        } else if (vs4.c.f385905a) {
            fVar.idkeyStat(99L, size > 0 ? 219L : 216L, 1L, false);
        } else {
            fVar.idkeyStat(99L, size > 0 ? 220L : 217L, 1L, false);
        }
        long j16 = qk4Var.f408364m;
        j16 = String.valueOf(j16).length() == 10 ? j16 * 1000 : j16;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j17 = jCurrentTimeMillis - j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "[oneliang] client time is:%s,server time is:%s,diff time is:%s, diff second time is:%s,just save millisecond diff time", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j17 / 1000));
        kc.g(j16);
        rg0.j1.b().E(qk4Var.f408362h, qk4Var.f408363i);
        rg0.m.B(qk4Var.f408362h);
        c20 c20Var2 = qk4Var.f408359e;
        if (c20Var2 == null || (linkedList = c20Var2.f396095e) == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SyncService", "CmdProcHandler %s cmdlist is null.  synckey may be changed, I have to merge it.", wVar);
            b(z16, qk4Var, wVar);
            ((gv0.a) vVar).a(0);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "CmdProcHandler %s Start docmd:%s respStatus:%s respOnlineVer:%s", wVar, Integer.valueOf(qk4Var.f408359e.f396095e.size()), Integer.valueOf(qk4Var.f408362h), Integer.valueOf(qk4Var.f408363i));
            if (yy0.q1.f440478b.a(f2Var.f216303a.f440479a)) {
                a(false);
            } else {
                e4Var.c(50L, 50L);
            }
        }
    }

    public static void b(boolean z16, qk4 qk4Var, w wVar) {
        d2 d2Var = e2.f216291a;
        byte[] bArrA = d2Var.a();
        byte[] bArrD = yy0.j1.d(qk4Var.f408361g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "processResp %s synckey req:%s  shouldMerge:%s", wVar, ci.d(bArrA), Boolean.valueOf(z16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "processResp %s synckey resp:%s", wVar, ci.d(bArrD));
        nh5 nh5Var = qk4Var.f408361g;
        if (nh5Var == null || nh5Var.f405658d <= 0) {
            ql3.f.INSTANCE.idkeyStat(99L, 47L, 1L, false);
            return;
        }
        if (z16) {
            byte[] bArrC = ci.c(bArrA, bArrD);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "processResp %s synckey merge:%s", wVar, ci.d(bArrC));
            if (bArrC != null && bArrC.length > 0) {
                bArrD = bArrC;
            }
            qk4Var.f408361g = yy0.j1.a(bArrD);
        }
        if (Arrays.equals(bArrA, yy0.j1.d(qk4Var.f408361g))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "processResp %s  Sync Key Not change, not save", wVar);
        } else {
            d2Var.d(yy0.j1.d(qk4Var.f408361g), true);
        }
    }

    public boolean a(boolean z16) {
        boolean zA = rg0.j1.a();
        v vVar = this.f216299d;
        w wVar = this.f216300e;
        if (!zA || rg0.m.s() || rg0.j1.u() == null || rg0.j1.u().d() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncService", "processResp %s accready:%s hold:%s accstg:%s ", wVar, Boolean.valueOf(rg0.j1.a()), Boolean.valueOf(rg0.m.s()), rg0.j1.u());
            ((gv0.a) vVar).a(0);
            return false;
        }
        qk4 qk4Var = this.f216298c;
        LinkedList linkedList = qk4Var.f408359e.f396095e;
        com.tencent.mm.plugin.zero.b1 b1Var = new com.tencent.mm.plugin.zero.b1();
        b1Var.b(wVar);
        ml4 ml4VarE = com.tencent.mm.booter.w1.e();
        if (wVar instanceof gv0.d) {
            ml4VarE = ((gv0.d) wVar).f256378g;
        } else if (wVar instanceof gv0.c) {
            ml4VarE = ((gv0.c) wVar).f256373m;
        }
        ml4 ml4Var = ml4VarE;
        boolean z17 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (this.f216296a < linkedList.size()) {
            System.currentTimeMillis();
            b20 b20Var = (b20) linkedList.get(this.f216296a);
            nl.w.h("CmdProcHandler", b20Var);
            nl.h hVar = nl.h.f312545a;
            if (!b1Var.d(this.f216300e, this.f216296a, linkedList.size(), b20Var, false, ml4Var, 3)) {
                ql3.f.INSTANCE.idkeyStat(99L, 46L, 1L, false);
            }
            this.f216296a++;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "processResp %s time:%s size:%s index:%s", wVar, Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(linkedList.size()), Integer.valueOf(this.f216296a - 1));
            if (z16 && jCurrentTimeMillis2 >= 500) {
                break;
            }
        }
        b1Var.a(wVar);
        if (this.f216296a < linkedList.size()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncService", "processResp %s time:%s size:%s index:%s Shold Continue.", wVar, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(linkedList.size()), Integer.valueOf(this.f216296a - 1));
            return true;
        }
        b(this.f216297b, qk4Var, wVar);
        ((gv0.a) vVar).a(linkedList.size());
        return false;
    }
}
