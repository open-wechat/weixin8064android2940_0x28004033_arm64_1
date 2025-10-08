package xj2;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.g21;
import wq4.jp1;
import wq4.ku1;
import wq4.q04;
import wq4.xa1;
import wq4.zv2;
import xm2.ha;
import xm2.pa;

/* loaded from: classes3.dex */
public final class g1 implements pa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f424133d;

    public g1(k1 k1Var) {
        this.f424133d = k1Var;
    }

    @Override // xm2.pa
    public void A(ha haVar, b74.a aVar) {
        StringBuilder sb6 = new StringBuilder("onStopPlay,");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424133d;
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        k1.b(k1Var, 2);
        Iterator it = k1Var.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).A(haVar, aVar);
        }
    }

    @Override // xm2.pa
    public void C(q04 q04Var, long j16) {
        k1 k1Var = this.f424133d;
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        int i16 = jVar != null ? jVar.f212128q : 0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "onFirstFrameUpdate,prepareCostTime:" + j16 + ",cur offsetL" + i16 + ',' + k1Var.i(), null);
        ek2.b0 b0Var = k1Var.f424166e;
        if (b0Var != null) {
            b0Var.f();
        }
        k1.c(k1Var, i16);
        Iterator it = k1Var.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).C(q04Var, j16);
        }
    }

    @Override // xm2.pa
    public void E(q04 q04Var) {
        StringBuilder sb6 = new StringBuilder("onReplay,");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424133d;
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        Iterator it = k1Var.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).E(q04Var);
        }
    }

    @Override // xm2.pa
    public void G(q04 q04Var, b74.a aVar) {
        StringBuilder sb6 = new StringBuilder("onPause,");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424133d;
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        Iterator it = k1Var.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).G(q04Var, aVar);
        }
    }

    @Override // xm2.pa
    public void H(q04 q04Var, long j16, aq2.a aVar) {
        LiveMutableData liveMutableData;
        StringBuilder sb6 = new StringBuilder("onFirstVideoFrameRendered,");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424133d;
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        if (jVar != null && (liveMutableData = jVar.f212122h) != null) {
            liveMutableData.postValue(Boolean.TRUE);
        }
        Iterator it = k1Var.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).H(q04Var, j16, aVar);
        }
    }

    @Override // xm2.pa
    public void b(float f16) {
        Iterator it = this.f424133d.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).b(f16);
        }
    }

    @Override // xm2.pa
    public void d(q04 q04Var) {
        StringBuilder sb6 = new StringBuilder("onBgPrepared,");
        u0 u0Var = k1.f424159r;
        k1 k1Var = this.f424133d;
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        Iterator it = k1Var.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).d(q04Var);
        }
    }

    @Override // xm2.pa
    public void g(q04 q04Var, ha haVar, int i16, b74.d dVar) {
        Iterator it = this.f424133d.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).g(q04Var, haVar, i16, dVar);
        }
    }

    @Override // xm2.pa
    public void j(q04 q04Var, b74.s sVar) {
        Iterator it = this.f424133d.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).j(q04Var, sVar);
        }
    }

    @Override // xm2.pa
    public void p(q04 q04Var, ha haVar, int i16) {
        Iterator it = this.f424133d.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).p(q04Var, haVar, i16);
        }
    }

    @Override // xm2.pa
    public void s(q04 q04Var, long j16, long j17) {
        Iterator it = this.f424133d.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).s(q04Var, j16, j17);
        }
    }

    @Override // xm2.pa
    public void t(q04 q04Var, ha haVar, int i16) {
        Iterator it = this.f424133d.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).t(q04Var, haVar, i16);
        }
    }

    @Override // xm2.pa
    public void x(q04 q04Var) {
        FinderObject finderObject;
        jp1 liveInfo;
        FinderObject finderObject2;
        jp1 liveInfo2;
        StringBuilder sb6 = new StringBuilder("replay_step3-4:playVideo");
        qd2.a aVar = qd2.a.f335566a;
        k1 k1Var = this.f424133d;
        zd2.v0 v0Var = (zd2.v0) k1Var.e(zd2.v0.class);
        sb6.append(aVar.x(v0Var != null ? v0Var.f444180m : null, -1));
        sb6.append(",url:");
        zd2.v0 v0Var2 = (zd2.v0) k1Var.e(zd2.v0.class);
        sb6.append((v0Var2 == null || (finderObject2 = v0Var2.f444180m) == null || (liveInfo2 = finderObject2.getLiveInfo()) == null) ? null : qd2.a.i(aVar, liveInfo2, "FinderLiveReplayService-onPlay", false, 2, null));
        sb6.append(" ,status:");
        zd2.v0 v0Var3 = (zd2.v0) k1Var.e(zd2.v0.class);
        sb6.append((v0Var3 == null || (finderObject = v0Var3.f444180m) == null || (liveInfo = finderObject.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo.getInteger(31)));
        sb6.append(",offset:");
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        sb6.append(jVar != null ? Integer.valueOf(jVar.f212128q) : null);
        sb6.append(',');
        sb6.append(k1Var.i());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", sb6.toString(), null);
        Iterator it = k1Var.f424172k.iterator();
        while (it.hasNext()) {
            ((yj2.a1) it.next()).x(q04Var);
        }
    }

    @Override // xm2.pa
    public void y(q04 q04Var, int i16, int i17, b74.q qVar) {
        Object next;
        LinkedList list;
        LinkedList list2;
        k1 k1Var = this.f424133d;
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        if (jVar != null) {
            jVar.N3(i16);
            if (i17 > 0) {
                if (i17 != jVar.f212129r) {
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveReplaySlice", "play total:" + i17, null);
                }
                jVar.f212129r = i17;
            }
            if ((jVar.f212130s && jVar.f212131t <= 0 && i17 > 0) || ((dk2.j) jVar.business(dk2.j.class)).f212135x) {
                jVar.O3(i17, null);
            }
            ek2.b0 b0Var = k1Var.f424166e;
            if (b0Var != null) {
                b0Var.c(jVar.f212128q, jVar.f212129r);
            }
            b bVar = k1Var.f424177p;
            if (bVar != null) {
                int i18 = jVar.f212128q;
                dk2.d dVar = (dk2.d) bVar.a(dk2.d.class);
                if (dVar != null) {
                    int i19 = i18 + dVar.f212105q;
                    dVar.E3(i19, false);
                    CopyOnWriteArrayList copyOnWriteArrayList = dVar.f212101m;
                    if (copyOnWriteArrayList.isEmpty()) {
                        ak2.d dVar2 = dVar.f212100i;
                        if (dVar2 != null) {
                            ((d) dVar2).a(null);
                        }
                    } else {
                        try {
                            Iterator it = copyOnWriteArrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it.next();
                                    if (((zv2) next).getInteger(0) == i19) {
                                        break;
                                    }
                                }
                            }
                            zv2 zv2Var = (zv2) next;
                            if (zv2Var != null) {
                                g21 g21Var = (g21) zv2Var.getCustom(1);
                                if (g21Var != null && (list2 = g21Var.getList(2)) != null) {
                                    Iterator it5 = list2.iterator();
                                    while (it5.hasNext()) {
                                        ((ku1) it5.next()).set(17, Integer.valueOf(i19));
                                    }
                                }
                                g21 g21Var2 = (g21) zv2Var.getCustom(1);
                                if (g21Var2 != null && (list = g21Var2.getList(14)) != null) {
                                    Iterator it6 = list.iterator();
                                    while (it6.hasNext()) {
                                        ((xa1) it6.next()).set(17, Integer.valueOf(i19));
                                    }
                                }
                                ak2.d dVar3 = dVar.f212100i;
                                if (dVar3 != null) {
                                    ((d) dVar3).a((g21) zv2Var.getCustom(1));
                                }
                                copyOnWriteArrayList.remove(zv2Var);
                                dVar.C3("after updateMessage msg(" + qd2.a.f335566a.e(zv2Var) + ')');
                            }
                        } catch (NoSuchElementException e16) {
                            com.tencent.mm.sdk.platformtools.m2.s("LiveMsgOffsetSlice", "updateMessage err: " + e16.getMessage(), null);
                        }
                    }
                }
            }
        }
        Iterator it7 = k1Var.f424172k.iterator();
        while (it7.hasNext()) {
            pa.e((yj2.a1) it7.next(), q04Var, i16, i17, null, 8, null);
        }
    }
}
