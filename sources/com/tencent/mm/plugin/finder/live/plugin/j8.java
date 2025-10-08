package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMActivity;
import com.tencent.qqmusic.mediaplayer.PlayerException;

/* loaded from: classes3.dex */
public final class j8 extends i {

    /* renamed from: p */
    public final aj0.c f107056p;

    /* renamed from: q */
    public p62.j0 f107057q;

    /* renamed from: r */
    public p62.k0 f107058r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107056p = statusMonitor;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        p62.j0 j0Var;
        p62.k0 k0Var;
        com.tencent.mm.plugin.finder.live.widget.y5 y5Var;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 27) {
            p62.j0 j0Var2 = this.f107057q;
            if (j0Var2 != null) {
                ((p62.p1) j0Var2).r();
                return;
            }
            ei0.v0 v0VarF = qb2.nc.f334681a.f();
            if (v0VarF != null) {
                v0VarF.A0();
            }
            return;
        }
        if (iOrdinal == 115) {
            String string = bundle != null ? bundle.getString("PARAM_FINDER_LIVE_MUSIC_ID") : null;
            qb2.p pVarN3 = ((zd2.v0) P0(zd2.v0.class)).N3();
            if (string == null) {
                string = "";
            }
            oh5.l lVarB = pVarN3.b(string);
            qb2.be beVar = (qb2.be) lVarB.f319907d;
            if (beVar == null || (j0Var = this.f107057q) == null) {
                return;
            }
            ((p62.p1) j0Var).i(beVar, ((Number) lVarB.f319908e).intValue(), false);
            return;
        }
        if (iOrdinal == 116) {
            p62.j0 j0Var3 = this.f107057q;
            if (j0Var3 != null) {
                ((p62.p1) j0Var3).o();
                return;
            }
            return;
        }
        switch (iOrdinal) {
            case 92:
                p62.j0 j0Var4 = this.f107057q;
                if (j0Var4 != null) {
                    ((p62.p1) j0Var4).o();
                }
                if (!qb2.nc.f334681a.x()) {
                    xc2.e.b(xc2.e.f422337a, "startlive.bottom.music.bgmusic", false, false, 6, null);
                    break;
                } else {
                    xc2.e.b(xc2.e.f422337a, "anchorlive.bottom.music.bgmusic", false, false, 6, null);
                    break;
                }
            case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                p62.j0 j0Var5 = this.f107057q;
                if (j0Var5 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", "onMusicAdded", null);
                    ah0.v.V(new p62.v0((p62.p1) j0Var5, 0));
                    break;
                }
                break;
            case 94:
                p62.j0 j0Var6 = this.f107057q;
                if (j0Var6 != null && (k0Var = ((p62.p1) j0Var6).f325035h) != null && (y5Var = ((p62.q1) k0Var).f325073m) != null) {
                    y5Var.S(false, null);
                }
                s.e.a(W0(p8.class));
                break;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        p62.j0 j0Var = this.f107057q;
        if (j0Var != null) {
            ((p62.p1) j0Var).onDetach();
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

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        if (this.f107057q == null || this.f107058r == null) {
            tb2.e eVarS0 = S0();
            ViewGroup viewGroup = this.f3734d;
            this.f107057q = new p62.p1(viewGroup, eVarS0, this.f107056p, this);
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            this.f107058r = new p62.q1(viewGroup, (MMActivity) context, S0(), this.f107057q);
        }
        p62.j0 j0Var = this.f107057q;
        if (j0Var != null) {
            p62.k0 k0Var = this.f107058r;
            kotlin.jvm.internal.o.d(k0Var);
            p62.p1 p1Var = (p62.p1) j0Var;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", "onAttach", null);
            p1Var.f325035h = k0Var;
            p62.q1 q1Var = (p62.q1) k0Var;
            com.tencent.mm.sdk.platformtools.m2.j(q1Var.f325071h, "initView", null);
            View view = q1Var.f325067d;
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            tb2.e eVar = q1Var.f325069f;
            p62.j0 j0Var2 = q1Var.f325070g;
            q1Var.f325072i = new com.tencent.mm.plugin.finder.live.widget.u5(context2, eVar, j0Var2, q1Var);
            Context context3 = view.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            q1Var.f325073m = new com.tencent.mm.plugin.finder.live.widget.y5(context3, eVar, j0Var2);
            od2.l lVar = new od2.l(p1Var.f325032e);
            p1Var.f325036i = lVar;
            lVar.f318349n = new p62.s0(p1Var, lVar);
            lVar.f318350o = new p62.t0(p1Var);
        }
        p62.j0 j0Var3 = this.f107057q;
        if (j0Var3 != null) {
            p62.p1 p1Var2 = (p62.p1) j0Var3;
            p1Var2.f325031d.post(new p62.o0(p1Var2));
        }
    }
}
