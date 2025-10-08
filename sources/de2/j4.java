package de2;

import com.tencent.mm.plugin.finder.live.plugin.m6;
import com.tencent.mm.plugin.finder.live.plugin.n6;
import com.tencent.mm.plugin.finder.live.plugin.s8;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.plugin.finder.live.plugin.w8;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class j4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210417d;

    public j4(k4 k4Var) {
        this.f210417d = k4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        w8 w8Var;
        n6 n6Var;
        k4 k4Var = this.f210417d;
        sg sgVar = k4Var.f210440k;
        boolean z16 = false;
        if (sgVar != null && sgVar.u0() == 0) {
            sg sgVar2 = k4Var.f210440k;
            if (sgVar2 != null) {
                sgVar2.u1(((zd2.x0) k4Var.c(zd2.x0.class)).f444317q.getInteger(4));
            }
            sg sgVar3 = k4Var.f210440k;
            if (sgVar3 != null) {
                sgVar3.v1();
            }
            LinkedList linkedList = new LinkedList();
            boolean z17 = ((zd2.x0) k4Var.c(zd2.x0.class)).N3() && ((zd2.v0) k4Var.c(zd2.v0.class)).J1 >= 0 && ((ae2.j) k4Var.c(ae2.j.class)).f2644g;
            if (md2.k4.f304092a.g2(k4Var.f389186a)) {
                linkedList.add(new oh5.l(6, null));
            } else if (((zd2.x0) k4Var.c(zd2.x0.class)).f4()) {
                linkedList.add(new oh5.l(3, null));
            } else {
                oh5.l lVar = new oh5.l(2, null);
                oh5.l lVar2 = new oh5.l(1, null);
                oh5.l lVar3 = new oh5.l(3, null);
                oh5.l lVar4 = new oh5.l(4, null);
                if (zd2.g0.D3((zd2.g0) k4Var.c(zd2.g0.class), null, 1, null)) {
                    linkedList.add(lVar2);
                } else {
                    linkedList.add(lVar);
                }
                linkedList.add(lVar3);
                if (((zd2.v0) k4Var.c(zd2.v0.class)).f444145f3 && ((zd2.v0) k4Var.c(zd2.v0.class)).a4()) {
                    linkedList.add(lVar4);
                }
                if (z17) {
                    linkedList.add(new oh5.l(7, null));
                    if (linkedList.size() >= 4) {
                        linkedList.remove(lVar);
                    }
                }
            }
            sg sgVar4 = k4Var.f210440k;
            if (sgVar4 != null) {
                sgVar4.z1(linkedList, true, false);
            }
        }
        n6 n6Var2 = k4Var.f210458x;
        if ((n6Var2 != null && n6Var2.u0() == 0) && (n6Var = k4Var.f210458x) != null) {
            ah0.v.V(new m6(n6Var, ((zd2.v0) k4Var.c(zd2.v0.class)).f444259z1));
        }
        w8 w8Var2 = k4Var.U;
        if (w8Var2 != null && w8Var2.u0() == 0) {
            z16 = true;
        }
        if (z16 && (w8Var = k4Var.U) != null) {
            ah0.v.V(new s8(w8Var));
        }
        return true;
    }
}
