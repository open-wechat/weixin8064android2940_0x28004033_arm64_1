package ee2;

import com.tencent.mm.plugin.finder.live.plugin.m6;
import com.tencent.mm.plugin.finder.live.plugin.n6;
import com.tencent.mm.plugin.finder.live.plugin.sg;
import com.tencent.mm.sdk.platformtools.d4;
import java.util.LinkedList;
import md2.k4;

/* loaded from: classes3.dex */
public final class q2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220679d;

    public q2(r2 r2Var) {
        this.f220679d = r2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        n6 n6Var;
        r2 r2Var = this.f220679d;
        sg sgVar = r2Var.f220700l;
        boolean z16 = false;
        if (sgVar != null && sgVar.u0() == 0) {
            sg sgVar2 = r2Var.f220700l;
            if (sgVar2 != null) {
                sgVar2.u1(((zd2.x0) r2Var.c(zd2.x0.class)).f444317q.getInteger(4));
            }
            sg sgVar3 = r2Var.f220700l;
            if (sgVar3 != null) {
                sgVar3.v1();
            }
            LinkedList linkedList = new LinkedList();
            boolean z17 = ((zd2.x0) r2Var.c(zd2.x0.class)).N3() && ((zd2.v0) r2Var.c(zd2.v0.class)).J1 > 0 && ((ae2.j) r2Var.c(ae2.j.class)).f2644g;
            if (k4.f304092a.g2(r2Var.f389186a)) {
                linkedList.add(new oh5.l(6, null));
            } else if (((zd2.x0) r2Var.c(zd2.x0.class)).f4()) {
                linkedList.add(new oh5.l(3, null));
            } else {
                if (zd2.g0.D3((zd2.g0) r2Var.c(zd2.g0.class), null, 1, null)) {
                    linkedList.add(new oh5.l(1, null));
                } else if (!z17) {
                    linkedList.add(new oh5.l(2, null));
                }
                if (((zd2.v0) r2Var.c(zd2.v0.class)).f444145f3 && ((zd2.v0) r2Var.c(zd2.v0.class)).a4()) {
                    linkedList.add(new oh5.l(4, null));
                }
                linkedList.add(new oh5.l(3, null));
                if (z17) {
                    linkedList.add(new oh5.l(7, null));
                }
            }
            sg sgVar4 = r2Var.f220700l;
            if (sgVar4 != null) {
                sgVar4.z1(linkedList, true, false);
            }
        }
        n6 n6Var2 = r2Var.f220718y;
        if (n6Var2 != null && n6Var2.u0() == 0) {
            z16 = true;
        }
        if (z16 && (n6Var = r2Var.f220718y) != null) {
            ah0.v.V(new m6(n6Var, ((zd2.v0) r2Var.c(zd2.v0.class)).f444259z1));
        }
        return true;
    }
}
