package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.plugin.appbrand.service.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlinx.coroutines.p1;
import wq4.a37;
import wq4.b37;
import wq4.c37;
import wq4.d37;
import wq4.e37;
import wq4.f37;
import wq4.f66;
import wq4.g37;
import wq4.t27;
import wq4.u27;
import wq4.w27;
import wq4.x27;
import wq4.y27;
import wq4.z27;

/* loaded from: classes4.dex */
public abstract class z0 {
    public static void a(List list, o oVar) {
        LinkedBlockingQueue linkedBlockingQueue;
        boolean zL0 = x8.L0(list);
        l5 l5Var = l5.Fail_SvrRetListEmpty;
        if (zL0) {
            d0.f71356a.a(oVar != null ? oVar.f71485x : null, l5Var);
            return;
        }
        y0 y0Var = new y0(oVar);
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedBlockingQueue = y0Var.f71355a;
            if (!zHasNext) {
                break;
            }
            f66 f66Var = (f66) it.next();
            u27 u27Var = f66Var.f398836e;
            if (u27Var == null) {
                m2.e("MicroMsg.AppBrand.PredownloadCmdProcessor", "processCmd, username %s, appId %s, nil Cmds", f66Var.f398835d, f66Var.f398837f);
            } else {
                Object[] objArr = new Object[15];
                objArr[0] = f66Var.f398835d;
                objArr[1] = f66Var.f398837f;
                objArr[2] = Boolean.valueOf(u27Var.f411257d != null);
                objArr[3] = Boolean.valueOf(f66Var.f398836e.f411258e != null);
                objArr[4] = Boolean.valueOf(f66Var.f398836e.f411259f != null);
                objArr[5] = Boolean.valueOf(f66Var.f398836e.f411260g != null);
                objArr[6] = Boolean.valueOf(f66Var.f398836e.f411261h != null);
                objArr[7] = Boolean.valueOf(f66Var.f398836e.f411262i != null);
                objArr[8] = Boolean.valueOf(f66Var.f398836e.f411263m != null);
                objArr[9] = Boolean.valueOf(f66Var.f398836e.f411264n != null);
                objArr[10] = Boolean.valueOf(f66Var.f398836e.f411265o != null);
                objArr[11] = Boolean.valueOf(f66Var.f398836e.f411266p != null);
                objArr[12] = Boolean.valueOf(f66Var.f398836e.f411267q != null);
                objArr[13] = Boolean.valueOf(f66Var.f398836e.f411268r != null);
                objArr[14] = Boolean.valueOf(f66Var.f398836e.f411269s != null);
                m2.j("MicroMsg.AppBrand.PredownloadCmdProcessor", "processCmd, username %s appId %s, GetContact(%b), GetCode(%b), IssueContact(%b), IssueLaunch(%b), IssueDecryptKey(%s), UpdateVersion(%b), BlockCgiRequest(%b), PreLaunch(%b), InvalidCode(%b), InvalidContact(%b), PullGlobalConf(%b), GetExptInfo(%b), GetJsApiControlBytes(%b)", objArr);
                w27 w27Var = f66Var.f398836e.f411257d;
                if (w27Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, w27Var).H(new n11.f());
                }
                if (f66Var.f398836e.f411258e != null) {
                    linkedBlockingQueue.add(f66Var);
                }
                a37 a37Var = f66Var.f398836e.f411259f;
                if (a37Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, a37Var).H(new n11.l());
                }
                c37 c37Var = f66Var.f398836e.f411260g;
                if (c37Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, c37Var).H(new n11.o());
                }
                b37 b37Var = f66Var.f398836e.f411261h;
                if (b37Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, b37Var).H(new n11.n());
                }
                g37 g37Var = f66Var.f398836e.f411262i;
                if (g37Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, g37Var).H(new n11.s());
                }
                t27 t27Var = f66Var.f398836e.f411263m;
                if (t27Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, t27Var).H(new n11.b());
                }
                e37 e37Var = f66Var.f398836e.f411264n;
                if (e37Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, e37Var).H(new n11.q());
                }
                y27 y27Var = f66Var.f398836e.f411265o;
                if (y27Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, y27Var).H(new n11.j());
                }
                z27 z27Var = f66Var.f398836e.f411266p;
                if (z27Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, z27Var).H(new n11.k());
                }
                f37 f37Var = f66Var.f398836e.f411267q;
                if (f37Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, f37Var).H(new n11.r());
                }
                x27 x27Var = f66Var.f398836e.f411268r;
                if (x27Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, x27Var).H(new n11.g());
                }
                d37 d37Var = f66Var.f398836e.f411269s;
                if (d37Var != null) {
                    ma5.h.d(f66Var.f398835d, f66Var.f398837f, d37Var).H(new n11.i());
                }
            }
        }
        o oVar2 = y0Var.f71509b;
        String str = oVar2 != null ? oVar2.f71485x : null;
        if (linkedBlockingQueue.isEmpty()) {
            d0.f71356a.a(str, l5Var);
        } else {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), p1.f293216c, null, new a(y0Var, str, oVar2, null), 2, null);
        }
    }
}
