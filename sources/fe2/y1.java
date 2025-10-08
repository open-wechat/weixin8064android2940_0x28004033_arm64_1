package fe2;

import com.tencent.mm.plugin.finder.live.plugin.dg0;
import com.tencent.mm.plugin.finder.live.plugin.fg0;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.plugin.nh0;
import com.tencent.mm.plugin.finder.live.plugin.oh0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import qb2.nc;

/* loaded from: classes3.dex */
public final class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228388d;

    public y1(l5 l5Var) {
        this.f228388d = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        vh0.p pVar;
        l92.a aVar;
        l92.h hVar;
        l92.h hVar2;
        LinkedList linkedList;
        Object next2;
        vh0.p pVar2;
        vh0.p pVar3;
        l5 l5Var = this.f228388d;
        String str = null;
        com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "restoreLinkMicUI: curLinkMicUser:" + ((zd2.d4) l5Var.c(zd2.d4.class)).V3() + ", audienceLinkMicUserList:" + ((zd2.d4) l5Var.c(zd2.d4.class)).f443714w + ", audienceMode:" + ((zd2.v0) l5Var.c(zd2.v0.class)).C3(), null);
        if (((zd2.d4) l5Var.c(zd2.d4.class)).p4()) {
            fg0 fg0Var = l5Var.f228176k0;
            if (fg0Var != null) {
                ah0.v.V(new dg0(fg0Var));
            }
        } else {
            List list = ((zd2.d4) l5Var.c(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (x8.D0(((xd2.p) next).f422719a, ((zd2.v0) l5Var.c(zd2.v0.class)).k5())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
            }
            xd2.p pVar4 = (xd2.p) next;
            List list2 = ((zd2.d4) l5Var.c(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list2, "<get-audienceLinkMicUserList>(...)");
            synchronized (list2) {
                Iterator it5 = list2.iterator();
                while (true) {
                    int i16 = 0;
                    if (!it5.hasNext()) {
                        break;
                    }
                    xd2.p pVar5 = (xd2.p) it5.next();
                    if (x8.D0(pVar5.f422719a, ((zd2.v0) l5Var.c(zd2.v0.class)).k5())) {
                        h90 h90Var = l5Var.f228163g;
                        if (h90Var != null) {
                            h90Var.E1(true);
                        }
                        h90 h90Var2 = l5Var.f228163g;
                        if (h90Var2 != null) {
                            h90Var2.K0(8);
                        }
                        oh0 oh0Var = l5Var.f228166h;
                        if (oh0Var != null) {
                            oh0Var.K0(0);
                        }
                        oh0 oh0Var2 = l5Var.f228166h;
                        if (oh0Var2 != null) {
                            oh0Var2.v1();
                        }
                        ni0.s sVarC = l5Var.C();
                        if (sVarC != null) {
                            ni0.s sVarC2 = l5Var.C();
                            sVarC.K0((sVarC2 == null || (pVar2 = sVarC2.D) == null) ? null : pVar2.f381732f);
                        }
                        l92.c cVar = (l92.c) ((zd2.d4) l5Var.c(zd2.d4.class)).B.getValue();
                        if (cVar == null || (linkedList = cVar.f296817a) == null) {
                            aVar = null;
                        } else {
                            Iterator it6 = linkedList.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next2 = it6.next();
                                    if (kotlin.jvm.internal.o.b(((l92.a) next2).b(), pVar5.f422719a)) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            aVar = (l92.a) next2;
                        }
                        String str2 = l5Var.f228160f;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("restoreLinkMicUI micCoverData us: ");
                        sb6.append((aVar == null || (hVar2 = aVar.f296807b) == null) ? null : Integer.valueOf(hVar2.f296839i));
                        sb6.append(" id: ");
                        sb6.append(pVar5.f422719a);
                        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                        f5 f5Var = new f5(l5Var);
                        if (((zd2.p2) l5Var.c(zd2.p2.class)).M3()) {
                            if (aVar != null && (hVar = aVar.f296807b) != null) {
                                i16 = hVar.f296839i;
                            }
                            if (!ah0.v.y(i16, 2)) {
                                f5Var.invoke();
                            }
                        } else if (pVar5.f422723e == 2) {
                            f5Var.invoke();
                        }
                    } else if (((zd2.v0) l5Var.c(zd2.v0.class)).C3() == 0 || (((zd2.v0) l5Var.c(zd2.v0.class)).C3() == 1 && pVar4 != null)) {
                        oh0 oh0Var3 = l5Var.f228166h;
                        if (oh0Var3 != null) {
                            ah0.v.V(new nh0(oh0Var3, pVar5.f422719a, 0));
                        }
                        oh0 oh0Var4 = l5Var.f228166h;
                        if (oh0Var4 != null) {
                            oh0Var4.v1();
                        }
                        ni0.s sVarC3 = l5Var.C();
                        if (sVarC3 != null) {
                            ni0.s sVarC4 = l5Var.C();
                            sVarC3.K0((sVarC4 == null || (pVar3 = sVarC4.D) == null) ? null : pVar3.f381732f);
                        }
                        ni0.s sVarC5 = l5Var.C();
                        if (sVarC5 != null) {
                            sVarC5.K0(pVar5.f422719a);
                        }
                    }
                }
            }
            if (((zd2.d4) l5Var.c(zd2.d4.class)).f443706s.size() <= 0) {
                nc.o0(nc.f334681a, 2, null, null, null, false, 30, null);
            } else if (((zd2.v0) l5Var.c(zd2.v0.class)).C3() == 0 || (((zd2.v0) l5Var.c(zd2.v0.class)).C3() == 1 && pVar4 != null)) {
                List<xd2.p> list3 = ((zd2.d4) l5Var.c(zd2.d4.class)).f443706s;
                kotlin.jvm.internal.o.f(list3, "<get-anchorPkMicUserList>(...)");
                synchronized (list3) {
                    for (xd2.p pVar6 : list3) {
                        oh0 oh0Var5 = l5Var.f228166h;
                        if (oh0Var5 != null) {
                            ah0.v.V(new nh0(oh0Var5, pVar6.f422719a, 0));
                        }
                        ni0.s sVarC6 = l5Var.C();
                        if (sVarC6 != null) {
                            sVarC6.K0(pVar6.f422719a);
                        }
                    }
                }
                oh0 oh0Var6 = l5Var.f228166h;
                if (oh0Var6 != null) {
                    oh0Var6.v1();
                }
                ni0.s sVarC7 = l5Var.C();
                if (sVarC7 != null) {
                    ni0.s sVarC8 = l5Var.C();
                    if (sVarC8 != null && (pVar = sVarC8.D) != null) {
                        str = pVar.f381732f;
                    }
                    sVarC7.K0(str);
                }
            }
        }
        ld0 ld0Var = this.f228388d.f228200s0;
        if (ld0Var != null) {
            ld0Var.B1();
        }
    }
}
