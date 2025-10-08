package com.tencent.mm.plugin.finder.live.plugin;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes3.dex */
public final class sa extends i {

    /* renamed from: p */
    public final String f108242p;

    /* renamed from: q */
    public final com.tencent.mm.plugin.finder.live.widget.d8 f108243q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108242p = "FinderLiveBattleInfoPlugin";
        this.f108243q = new com.tencent.mm.plugin.finder.live.widget.d8(root, statusMonitor, this);
        K0(8);
    }

    public final void A1() {
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f108242p, "releaseBattle: " + Log.getStackTraceString(new Throwable("releaseBattle")), null);
        }
        ((zd2.p2) P0(zd2.p2.class)).R3();
        ((zd2.p2) P0(zd2.p2.class)).f443989s = null;
        ah0.v.V(new pa(this));
    }

    public final void B1() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f108242p, "restoreBattleInfo curBattle:" + ((zd2.d4) P0(zd2.d4.class)).Y, null);
        qb2.h4 h4Var = ((zd2.d4) P0(zd2.d4.class)).Y;
        if (h4Var != null) {
            int i16 = h4Var.f334438e;
            if (i16 == 0) {
                D1();
                return;
            }
            if (i16 == 1) {
                C1();
                return;
            }
            com.tencent.mm.plugin.finder.live.widget.d8 d8Var = this.f108243q;
            if (i16 == 2) {
                d8Var.l();
                t1(false);
            } else {
                if (i16 != 3) {
                    return;
                }
                d8Var.l();
                s1(false);
            }
        }
    }

    public final void C1() {
        xd2.k kVarA;
        qb2.h4 h4Var = ((zd2.d4) P0(zd2.d4.class)).Y;
        if (kotlin.jvm.internal.o.b((h4Var == null || (kVarA = h4Var.a()) == null) ? null : kVarA.f422671a, ((zd2.v0) P0(zd2.v0.class)).f444185n)) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f108242p, "showAppliedBattileTip cur user is applicant", null);
            return;
        }
        com.tencent.mm.plugin.finder.live.widget.d8 d8Var = this.f108243q;
        d8Var.h();
        K0(0);
        ba2.s1 s1VarV1 = v1();
        if (s1VarV1 != null) {
            ((wa2.w) s1VarV1).g(0);
        }
        ba2.s1 s1VarV12 = v1();
        if (s1VarV12 != null) {
            ah0.v.V(new wa2.u((wa2.w) s1VarV12));
        }
        d8Var.k(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        l92.h hVar;
        View viewG;
        View viewG2;
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        StringBuilder sb6 = new StringBuilder("micUserMap size: ");
        sb6.append(micUserMap.size());
        sb6.append(" isPk: ");
        xd2.p pVarV3 = ((zd2.d4) P0(zd2.d4.class)).V3();
        Object obj = null;
        sb6.append(pVarV3 != null ? Boolean.valueOf(pVarV3.f422726h) : null);
        sb6.append(" isLink: ");
        sb6.append(((zd2.v0) P0(zd2.v0.class)).O4());
        com.tencent.mm.sdk.platformtools.m2.j(this.f108242p, sb6.toString(), null);
        u1();
        l92.b bVar = ((zd2.p2) P0(zd2.p2.class)).f443988r;
        if (bVar != null) {
            com.tencent.mm.plugin.finder.live.widget.d8 d8Var = this.f108243q;
            d8Var.getClass();
            d8Var.l();
            int i16 = bVar.f296813f;
            if ((i16 == 1 || (i16 == 0 && bVar.f296812e == 0)) == true) {
                ja2.n0 n0Var = d8Var.f111546i;
                i iVar = d8Var.f111540c;
                int i17 = bVar.f296811d;
                if (i17 == 4) {
                    ((ja2.o) n0Var).setVisible(8);
                    ja2.n0 n0VarG = d8Var.g();
                    if (n0VarG != null) {
                        n0VarG.setVisible(8);
                    }
                    ja2.n0 n0VarF = d8Var.f();
                    if (n0VarF != null) {
                        n0VarF.setVisible(((zd2.d4) iVar.P0(zd2.d4.class)).Y == null ? 8 : 0);
                        return;
                    }
                    return;
                }
                if (i17 != 5 && i17 != 6) {
                    ja2.n0 n0VarG2 = d8Var.g();
                    if (n0VarG2 != null) {
                        n0VarG2.setVisible(8);
                    }
                    ja2.n0 n0VarF2 = d8Var.f();
                    if (n0VarF2 != null) {
                        n0VarF2.setVisible(8);
                        return;
                    }
                    return;
                }
                ((ja2.o) n0Var).setVisible(8);
                ja2.n0 n0VarF3 = d8Var.f();
                if (n0VarF3 != null) {
                    n0VarF3.setVisible(8);
                }
                ja2.n0 n0VarG3 = d8Var.g();
                if (n0VarG3 != null) {
                    n0VarG3.setVisible(((zd2.d4) iVar.P0(zd2.d4.class)).Y != null ? 0 : 8);
                }
                if (i17 == 6) {
                    ja2.n0 n0VarG4 = d8Var.g();
                    ViewGroup.LayoutParams layoutParams = (n0VarG4 == null || (viewG2 = n0VarG4.g()) == null) ? null : viewG2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = 0;
                        return;
                    }
                    return;
                }
                ja2.n0 n0VarG5 = d8Var.g();
                ViewGroup.LayoutParams layoutParams2 = (n0VarG5 == null || (viewG = n0VarG5.g()) == null) ? null : viewG.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    Iterator it = bVar.f296816i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if ((((l92.a) next).f296807b.f296835e == 2) != false) {
                            obj = next;
                            break;
                        }
                    }
                    l92.a aVar = (l92.a) obj;
                    if (aVar == null || (hVar = aVar.f296807b) == null) {
                        return;
                    }
                    marginLayoutParams2.topMargin = ((int) (bVar.f296810c.height() * hVar.f13003b)) - is4.a.b(d8Var.f111538a.getContext(), 16);
                }
            }
        }
    }

    public final void D1() {
        com.tencent.mm.plugin.finder.live.widget.d8 d8Var = this.f108243q;
        d8Var.h();
        K0(0);
        ba2.s1 s1VarV1 = v1();
        if (s1VarV1 != null) {
            ((wa2.w) s1VarV1).g(0);
        }
        ba2.s1 s1VarV12 = v1();
        if (s1VarV12 != null) {
            ah0.v.V(new wa2.v((wa2.w) s1VarV12));
        }
        d8Var.k(8);
    }

    public final void E1(boolean z16) {
        this.f108243q.getClass();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        com.tencent.mm.sdk.platformtools.m2.j(this.f108242p, "set FinderLiveBattleInfoPlugin visibility: " + i16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0092  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.sa.M0(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        ba2.s1 s1VarV1 = v1();
        if (s1VarV1 != null) {
            wa2.w wVar = (wa2.w) s1VarV1;
            wVar.e(null);
            ba2.s1.a(wVar, null, 1, null);
            wVar.g(8);
        }
        this.f108243q.h();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void b1(boolean z16) {
        com.tencent.mm.plugin.finder.live.widget.d8 d8Var = this.f108243q;
        if (z16) {
            d8Var.f111538a.setVisibility(8);
        } else {
            d8Var.getClass();
            d8Var.k(0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x018c  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s1(boolean r13) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.sa.s1(boolean):void");
    }

    public final void t1(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f108242p, "battleStart withAnim: " + z16, null);
        K0(0);
        ba2.s1 s1VarV1 = v1();
        if (s1VarV1 != null) {
            wa2.w wVar = (wa2.w) s1VarV1;
            wVar.e(null);
            ba2.s1.a(wVar, null, 1, null);
            wVar.g(8);
        }
        com.tencent.mm.plugin.finder.live.widget.d8 d8Var = this.f108243q;
        d8Var.k(0);
        com.tencent.mm.sdk.platformtools.m2.j(d8Var.f111541d, "battleStart withAnim:" + z16, null);
        wa2.b bVar = d8Var.f111550m;
        if (bVar != null) {
            bVar.a(z16);
        }
        o92.a aVarB = d8Var.b();
        if (aVarB != null) {
            aVarB.a(z16);
        }
        ArrayList<o92.a> arrayListD = d8Var.d();
        if (arrayListD != null) {
            for (o92.a aVar : arrayListD) {
                if (aVar != null) {
                    aVar.a(z16);
                }
            }
        }
        d8Var.f111552o = 0;
        d8Var.a().a(z16);
        if (z16) {
            ia2.g gVarC = d8Var.c();
            aj0.c cVar = d8Var.f111539b;
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
            gVarC.b(((com.tencent.mm.plugin.finder.live.view.k0) cVar).getViewScope());
        } else {
            d8Var.c().setVisibility(8);
        }
        l72.n nVar = (l72.n) T0(l72.n.class);
        if (nVar != null) {
            nVar.N3(true);
        }
    }

    public final void u1() {
        StringBuilder sb6 = new StringBuilder("checkNeedRelease isPk: ");
        xd2.p pVarV3 = ((zd2.d4) P0(zd2.d4.class)).V3();
        sb6.append(pVarV3 != null ? Boolean.valueOf(pVarV3.f422726h) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f108242p, sb6.toString(), null);
        List list = ((zd2.d4) P0(zd2.d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
        if (ah0.v.E(list)) {
            qb2.h4 h4Var = ((zd2.d4) P0(zd2.d4.class)).Y;
            boolean z16 = false;
            if (h4Var != null && h4Var.f()) {
                z16 = true;
            }
            if (z16) {
                A1();
            }
        }
    }

    public final ba2.s1 v1() {
        xd2.k kVarA;
        ka2.w wVar = (ka2.w) W0(ka2.w.class);
        if (wVar == null) {
            return null;
        }
        qb2.h4 h4Var = ((zd2.d4) P0(zd2.d4.class)).Y;
        wa2.l0 l0VarE = ((q92.a) wVar.x1()).e((h4Var == null || (kVarA = h4Var.a()) == null) ? null : kVarA.f422671a);
        if (l0VarE != null) {
            return l0VarE.getBattleTipsWidget();
        }
        return null;
    }

    public final void w1() {
        K0(0);
        ba2.s1 s1VarV1 = v1();
        if (s1VarV1 != null) {
            ((wa2.w) s1VarV1).g(0);
        }
        ba2.s1 s1VarV12 = v1();
        if (s1VarV12 != null) {
            ((wa2.w) s1VarV12).d(new na(this));
        }
        this.f108243q.k(8);
    }

    public final void x1() {
        ba2.s1 s1VarV1 = v1();
        if (s1VarV1 != null) {
            wa2.w wVar = (wa2.w) s1VarV1;
            View view = wVar.b().f390161h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget", "onBattleAcceptFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget", "onBattleAcceptFail", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wVar.b().f390160g.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
    }

    public final void y1() {
        ba2.s1 s1VarV1 = v1();
        if (s1VarV1 != null) {
            wa2.w wVar = (wa2.w) s1VarV1;
            View view = wVar.b().f390161h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget", "onBattleAcceptSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget", "onBattleAcceptSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wVar.b().f390160g.setVisibility(0);
            ba2.s1.a(wVar, null, 1, null);
        }
    }

    public final void z1(int i16, boolean z16) {
        qb2.h4 h4Var = ((zd2.d4) P0(zd2.d4.class)).Y;
        Boolean boolValueOf = h4Var != null ? Boolean.valueOf(h4Var.i()) : null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f108242p, "onBattleFinishPublicityCountDown timeLeft: " + i16 + " timeLeft: " + i16 + " isBattleFinish: " + boolValueOf, null);
        boolean zB = kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE);
        com.tencent.mm.plugin.finder.live.widget.d8 d8Var = this.f108243q;
        if (zB) {
            d8Var.j();
            d8Var.i();
            d8Var.a().b(0, true);
        } else {
            if (z16) {
                d8Var.j();
                d8Var.i();
            }
            d8Var.a().b(i16, z16);
        }
    }
}
