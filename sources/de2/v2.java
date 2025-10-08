package de2;

import com.tencent.mm.plugin.finder.live.plugin.m9;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import com.tencent.mm.plugin.finder.live.plugin.w50;
import com.tencent.mm.plugin.finder.live.plugin.wl0;
import com.tencent.mm.plugin.finder.live.plugin.x7;
import com.tencent.mm.plugin.finder.live.plugin.z7;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k4 f210552d;

    public v2(k4 k4Var) {
        this.f210552d = k4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l92.a aVar;
        th0.q qVar;
        l92.h hVar;
        th0.q qVar2;
        l92.h hVar2;
        LinkedList linkedList;
        Object next;
        k4 k4Var = this.f210552d;
        com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "restoreLinkMicUI curLinkMicUser:" + ((zd2.d4) k4Var.c(zd2.d4.class)).V3() + " curLinkState:" + ((zd2.d4) k4Var.c(zd2.d4.class)).C + " liveData.business(LiveCommonSlice::class.java).audienceLinkMicUserList:" + ((zd2.d4) k4Var.c(zd2.d4.class)).f443714w, null);
        if (!((zd2.d4) k4Var.c(zd2.d4.class)).p4()) {
            List<xd2.p> list = ((zd2.d4) k4Var.c(zd2.d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
            synchronized (list) {
                for (xd2.p pVar : list) {
                    th0.q qVar3 = k4Var.f389174e;
                    if (qVar3 != null) {
                        qVar3.K0(pVar.f422719a);
                    }
                    td2.a aVar2 = k4Var.f389172c;
                    if (aVar2 != null) {
                        th0.q qVar4 = k4Var.f389174e;
                        lf0.g gVar = qVar4 != null ? qVar4.I1 : null;
                        JSONObject jSONObjectH = qVar4 != null ? qVar4.H() : null;
                        th0.q qVar5 = k4Var.f389174e;
                        com.tencent.mm.plugin.finder.live.view.k0.notifySEIMicUserChange$default(aVar2, gVar, jSONObjectH, qVar5 != null ? qVar5.S0() : null, false, null, 24, null);
                    }
                }
            }
            kotlin.jvm.internal.o.f(((zd2.d4) k4Var.c(zd2.d4.class)).f443714w, "<get-audienceLinkMicUserList>(...)");
            if (!r1.isEmpty()) {
                List<xd2.p> list2 = ((zd2.d4) k4Var.c(zd2.d4.class)).f443714w;
                kotlin.jvm.internal.o.f(list2, "<get-audienceLinkMicUserList>(...)");
                synchronized (list2) {
                    for (xd2.p pVar2 : list2) {
                        s9 s9Var = k4Var.f210434h;
                        int i16 = 0;
                        if (s9Var != null) {
                            ah0.v.V(new m9(s9Var, pVar2.f422719a, 0));
                        }
                        l92.c cVar = (l92.c) ((zd2.d4) k4Var.c(zd2.d4.class)).B.getValue();
                        if (cVar == null || (linkedList = cVar.f296817a) == null) {
                            aVar = null;
                        } else {
                            Iterator it = linkedList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (kotlin.jvm.internal.o.b(((l92.a) next).b(), pVar2.f422719a)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            aVar = (l92.a) next;
                        }
                        String str = k4Var.f210430f;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("restoreLinkMicUI micCoverData us: ");
                        sb6.append((aVar == null || (hVar2 = aVar.f296807b) == null) ? null : Integer.valueOf(hVar2.f296839i));
                        sb6.append(" id: ");
                        sb6.append(pVar2.f422719a);
                        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                        if (((zd2.p2) k4Var.c(zd2.p2.class)).M3()) {
                            if (aVar != null && (hVar = aVar.f296807b) != null) {
                                i16 = hVar.f296839i;
                            }
                            if (!ah0.v.y(i16, 2) && (qVar = k4Var.f389174e) != null) {
                                qVar.K0(pVar2.f422719a);
                            }
                        } else if (pVar2.f422723e == 2 && (qVar2 = k4Var.f389174e) != null) {
                            qVar2.K0(pVar2.f422719a);
                        }
                    }
                }
                td2.a aVar3 = k4Var.f389172c;
                if (aVar3 != null) {
                    th0.q qVar6 = k4Var.f389174e;
                    lf0.g gVar2 = qVar6 != null ? qVar6.I1 : null;
                    JSONObject jSONObjectH2 = qVar6 != null ? qVar6.H() : null;
                    th0.q qVar7 = k4Var.f389174e;
                    com.tencent.mm.plugin.finder.live.view.k0.notifySEIMicUserChange$default(aVar3, gVar2, jSONObjectH2, qVar7 != null ? qVar7.S0() : null, false, null, 24, null);
                }
            }
        } else if (((zd2.d4) k4Var.c(zd2.d4.class)).C == 5) {
            w50 w50Var = k4Var.L;
            if (w50Var != null) {
                wl0 wl0Var = wl0.f108901e;
                float f16 = w50.S;
                w50Var.v1(wl0Var, null);
            }
        } else {
            z7 z7Var = k4Var.K;
            if (z7Var != null) {
                ah0.v.V(new x7(z7Var));
            }
        }
        w50 w50Var2 = k4Var.L;
        if (w50Var2 != null) {
            w50Var2.x1(wl0.f108900d);
        }
    }
}
