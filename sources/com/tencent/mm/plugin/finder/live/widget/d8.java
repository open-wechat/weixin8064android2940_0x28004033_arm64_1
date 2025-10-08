package com.tencent.mm.plugin.finder.live.widget;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d8 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f111538a;

    /* renamed from: b, reason: collision with root package name */
    public final aj0.c f111539b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f111540c;

    /* renamed from: d, reason: collision with root package name */
    public final String f111541d;

    /* renamed from: e, reason: collision with root package name */
    public final int f111542e;

    /* renamed from: f, reason: collision with root package name */
    public final b8 f111543f;

    /* renamed from: g, reason: collision with root package name */
    public ja2.n0 f111544g;

    /* renamed from: h, reason: collision with root package name */
    public ja2.n0 f111545h;

    /* renamed from: i, reason: collision with root package name */
    public final ja2.n0 f111546i;

    /* renamed from: j, reason: collision with root package name */
    public final c8 f111547j;

    /* renamed from: k, reason: collision with root package name */
    public final ia2.g f111548k;

    /* renamed from: l, reason: collision with root package name */
    public ia2.g f111549l;

    /* renamed from: m, reason: collision with root package name */
    public final wa2.b f111550m;

    /* renamed from: n, reason: collision with root package name */
    public o92.a f111551n;

    /* renamed from: o, reason: collision with root package name */
    public int f111552o;

    public d8(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f111538a = root;
        this.f111539b = statusMonitor;
        this.f111540c = basePlugin;
        this.f111541d = "FinderLiveBattleManager";
        this.f111542e = 1;
        a8 a8Var = new a8(this);
        b8 b8Var = new b8(this);
        this.f111543f = b8Var;
        View viewFindViewById = root.findViewById(R.id.ep9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f111546i = new ja2.f((ViewGroup) viewFindViewById, b8Var);
        c8 c8Var = new c8(this);
        this.f111547j = c8Var;
        View viewFindViewById2 = root.findViewById(R.id.eou);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f111548k = new ia2.d((MMPAGView) viewFindViewById2, c8Var);
        View viewFindViewById3 = root.findViewById(R.id.eop);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f111550m = new wa2.b((ViewGroup) viewFindViewById3, a8Var);
        this.f111552o = 0;
    }

    public final ja2.n0 a() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111540c;
        l92.b bVar = ((zd2.p2) iVar.P0(zd2.p2.class)).f443988r;
        Integer numValueOf = bVar != null ? Integer.valueOf(bVar.f296811d) : null;
        qb2.h4 h4Var = ((zd2.d4) iVar.P0(zd2.d4.class)).Y;
        Integer numValueOf2 = h4Var != null ? Integer.valueOf(h4Var.f334440g) : null;
        boolean zS3 = ((zd2.x0) iVar.P0(zd2.x0.class)).S3();
        ja2.n0 n0Var = this.f111546i;
        if ((zS3 && numValueOf2 != null && numValueOf2.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 4)) {
            ((ja2.o) n0Var).setVisible(8);
            ja2.n0 n0VarG = g();
            if (n0VarG != null) {
                n0VarG.setVisible(8);
            }
            ja2.n0 n0VarF = f();
            return n0VarF == null ? n0Var : n0VarF;
        }
        if ((((zd2.x0) iVar.P0(zd2.x0.class)).S3() && numValueOf2 != null && numValueOf2.intValue() == 2) || ((numValueOf != null && numValueOf.intValue() == 5) || (numValueOf != null && numValueOf.intValue() == 6))) {
            ((ja2.o) n0Var).setVisible(8);
            ja2.n0 n0VarF2 = f();
            if (n0VarF2 != null) {
                n0VarF2.setVisible(8);
            }
            ja2.n0 n0VarG2 = g();
            return n0VarG2 == null ? n0Var : n0VarG2;
        }
        ja2.n0 n0VarG3 = g();
        if (n0VarG3 != null) {
            n0VarG3.setVisible(8);
        }
        ja2.n0 n0VarF3 = f();
        if (n0VarF3 != null) {
            n0VarF3.setVisible(8);
        }
        return n0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final o92.a b() {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r3.f111540c
            java.lang.Class<ka2.w> r1 = ka2.w.class
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r0.W0(r1)
            ka2.w r0 = (ka2.w) r0
            r1 = 0
            if (r0 == 0) goto L16
            q92.b r0 = r0.x1()
            android.view.View r0 = r0.r()
            goto L17
        L16:
            r0 = r1
        L17:
            o92.a r2 = r3.f111551n
            if (r2 == 0) goto L27
            if (r2 == 0) goto L21
            android.view.View r1 = r2.h()
        L21:
            boolean r1 = kotlin.jvm.internal.o.b(r1, r0)
            if (r1 != 0) goto L30
        L27:
            if (r0 == 0) goto L30
            wa2.a r1 = new wa2.a
            r1.<init>(r0)
            r3.f111551n = r1
        L30:
            o92.a r0 = r3.f111551n
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.d8.b():o92.a");
    }

    public final ia2.g c() {
        ia2.g gVarE;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111540c;
        qb2.h4 h4Var = ((zd2.d4) iVar.P0(zd2.d4.class)).Y;
        boolean z16 = false;
        boolean z17 = h4Var != null && h4Var.k();
        ia2.g gVar = this.f111548k;
        if (!z17) {
            qb2.h4 h4Var2 = ((zd2.d4) iVar.P0(zd2.d4.class)).Y;
            if (h4Var2 != null && h4Var2.g()) {
                z16 = true;
            }
            if (!z16) {
                return (((zd2.d4) iVar.P0(zd2.d4.class)).f443706s.size() <= 1 || (gVarE = e()) == null) ? gVar : gVarE;
            }
        }
        ia2.g gVarE2 = e();
        return gVarE2 == null ? gVar : gVarE2;
    }

    public final ArrayList d() {
        o92.a battleResultWidget;
        ka2.w wVar = (ka2.w) this.f111540c.W0(ka2.w.class);
        if (wVar == null) {
            return null;
        }
        q92.a aVar = (q92.a) wVar.x1();
        ArrayList arrayList = new ArrayList();
        ViewGroup viewGroupC = aVar.c();
        if (viewGroupC == null) {
            return arrayList;
        }
        int childCount = viewGroupC.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            KeyEvent.Callback childAt = viewGroupC.getChildAt(i16);
            if ((childAt instanceof wa2.l0) && (battleResultWidget = ((wa2.l0) childAt).getBattleResultWidget()) != null) {
                arrayList.add(battleResultWidget);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ia2.g e() {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r3.f111540c
            java.lang.Class<ka2.w> r1 = ka2.w.class
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r0.W0(r1)
            ka2.w r0 = (ka2.w) r0
            r1 = 0
            if (r0 == 0) goto L16
            q92.b r0 = r0.x1()
            android.widget.ImageView r0 = r0.o()
            goto L17
        L16:
            r0 = r1
        L17:
            ia2.g r2 = r3.f111549l
            if (r2 == 0) goto L29
            if (r2 == 0) goto L22
            android.view.View r2 = r2.a()
            goto L23
        L22:
            r2 = r1
        L23:
            boolean r2 = kotlin.jvm.internal.o.b(r2, r0)
            if (r2 != 0) goto L38
        L29:
            if (r0 != 0) goto L2c
            goto L2d
        L2c:
            r1 = r0
        L2d:
            if (r1 == 0) goto L38
            ia2.k r0 = new ia2.k
            com.tencent.mm.plugin.finder.live.widget.c8 r2 = r3.f111547j
            r0.<init>(r1, r2)
            r3.f111549l = r0
        L38:
            ia2.g r0 = r3.f111549l
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.d8.e():ia2.g");
    }

    public final ja2.n0 f() {
        ka2.w wVar = (ka2.w) this.f111540c.W0(ka2.w.class);
        View viewJ = wVar != null ? wVar.x1().j() : null;
        ja2.n0 n0Var = this.f111544g;
        if (n0Var != null) {
            if (kotlin.jvm.internal.o.b(n0Var != null ? n0Var.g() : null, viewJ)) {
                return this.f111544g;
            }
        }
        if (viewJ == null) {
            return null;
        }
        ja2.k0 k0Var = new ja2.k0(viewJ, this.f111543f);
        this.f111544g = k0Var;
        return k0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ja2.n0 g() {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r3.f111540c
            java.lang.Class<ka2.w> r1 = ka2.w.class
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r0.W0(r1)
            ka2.w r0 = (ka2.w) r0
            r1 = 0
            if (r0 == 0) goto L16
            q92.b r0 = r0.x1()
            android.view.View r0 = r0.v()
            goto L17
        L16:
            r0 = r1
        L17:
            ja2.n0 r2 = r3.f111545h
            if (r2 == 0) goto L27
            if (r2 == 0) goto L21
            android.view.View r1 = r2.g()
        L21:
            boolean r1 = kotlin.jvm.internal.o.b(r1, r0)
            if (r1 != 0) goto L32
        L27:
            if (r0 == 0) goto L32
            ja2.m0 r1 = new ja2.m0
            com.tencent.mm.plugin.finder.live.widget.b8 r2 = r3.f111543f
            r1.<init>(r0, r2)
            r3.f111545h = r1
        L32:
            ja2.n0 r0 = r3.f111545h
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.d8.g():ja2.n0");
    }

    public final void h() {
        this.f111552o = 0;
        j();
        i();
        ja2.n0 n0VarF = f();
        if (n0VarF != null) {
            n0VarF.reset();
        }
        ja2.n0 n0VarG = g();
        if (n0VarG != null) {
            n0VarG.reset();
        }
        ((ja2.o) this.f111546i).reset();
        aj0.b bVar = aj0.b.H3;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_BATTLE_BAT_IS_SHOW", false);
        this.f111539b.statusChange(bVar, bundle);
    }

    public final void i() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f111541d, "resetBattleEndWidget", null);
        wa2.b bVar = this.f111550m;
        if (bVar != null) {
            bVar.reset();
        }
        ArrayList<o92.a> arrayListD = d();
        if (arrayListD != null) {
            for (o92.a aVar : arrayListD) {
                if (aVar != null) {
                    aVar.reset();
                }
            }
        }
        o92.a aVarB = b();
        if (aVarB != null) {
            aVarB.reset();
        }
    }

    public final void j() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f111541d, "resetBattleStartWidget", null);
        ((ia2.d) this.f111548k).reset();
        ia2.g gVarE = e();
        if (gVarE != null) {
            gVarE.reset();
        }
    }

    public final void k(int i16) {
        l92.b bVar = ((zd2.p2) this.f111540c.P0(zd2.p2.class)).f443988r;
        boolean z16 = bVar != null && bVar.f296811d == 4;
        ja2.n0 n0Var = this.f111546i;
        if (!z16) {
            if (n0Var != null) {
                ((ja2.o) n0Var).setVisible(i16);
            }
        } else {
            ja2.n0 n0VarF = f();
            if (n0VarF != null) {
                n0VarF.setVisible(0);
            }
            if (n0Var != null) {
                ((ja2.o) n0Var).setVisible(8);
            }
        }
    }

    public final void l() {
        qb2.h4 h4Var = ((zd2.d4) this.f111540c.P0(zd2.d4.class)).Y;
        Integer numValueOf = h4Var != null ? Integer.valueOf(h4Var.f334438e) : null;
        if (numValueOf != null && numValueOf.intValue() == 6) {
            i();
            j();
        }
        a().e();
    }
}
