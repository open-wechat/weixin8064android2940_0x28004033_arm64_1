package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameInfoView;
import org.json.JSONException;
import wq4.dk1;

/* loaded from: classes3.dex */
public final class ei extends i {

    /* renamed from: p */
    public final FinderLiveGameInfoView f106522p;

    /* renamed from: q */
    public final String f106523q;

    /* renamed from: r */
    public boolean f106524r;

    /* renamed from: s */
    public boolean f106525s;

    /* renamed from: t */
    public vb2.e f106526t;

    /* renamed from: u */
    public View f106527u;

    /* renamed from: v */
    public int f106528v;

    /* renamed from: w */
    public boolean f106529w;

    /* renamed from: x */
    public ViewTreeObserver.OnGlobalLayoutListener f106530x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei(FinderLiveGameInfoView gameInfoView, aj0.c statusMonitor) {
        super(gameInfoView, statusMonitor, null);
        kotlin.jvm.internal.o.g(gameInfoView, "gameInfoView");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106522p = gameInfoView;
        this.f106523q = "MicroMsg.FinderLiveGameInfoPlugin";
        this.f106524r = true;
        this.f106525s = true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // aj0.a
    public void I0() {
        pk0.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f106523q, "pause", null);
        vb2.e eVar = this.f106522p.surfaceMgr;
        if (eVar != null && (f0Var = eVar.f380834c) != null) {
            f0Var.e();
        }
        this.f106529w = true;
    }

    @Override // aj0.a
    public void J0() throws JSONException {
        pk0.f0 f0Var;
        vb2.e eVar = this.f106522p.surfaceMgr;
        if (eVar != null && (f0Var = eVar.f380834c) != null) {
            f0Var.i();
        }
        this.f106529w = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (((zd2.v0) P0(zd2.v0.class)).W4() || i16 != 0) {
            super.K0(i16);
            ((kotlinx.coroutines.flow.p2) ((h62.n) P0(h62.n.class)).f259287m).e(Boolean.valueOf(i16 == 0));
        } else {
            qb2.dd ddVarV0 = V0();
            if (ddVarV0 != null) {
                ((qb2.e4) ddVarV0).m(this.f106522p, i16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            View view = this.f106527u;
            if (view != null) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                u1(iArr[1], view, 0);
                return;
            }
            return;
        }
        if (iOrdinal == 123) {
            s1();
        } else if (iOrdinal == 202) {
            t1(true);
        } else {
            if (iOrdinal != 203) {
                return;
            }
            t1(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f106523q, "unMount", null);
        super.O0();
        v1();
        this.f106522p.f109552v = false;
        vb2.e eVar = this.f106526t;
        if (eVar != null) {
            eVar.b();
        }
        this.f106527u = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        dk1 dk1Var = ((zd2.v0) P0(zd2.v0.class)).G2;
        return !(dk1Var != null && dk1Var.getInteger(0) == 1) || v0();
    }

    public final void s1() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_show_game_info_view_android, 1);
        if (this.f106525s) {
            this.f106525s = false;
            if (iSa != 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1740, 0);
            }
        }
        String str = this.f106523q;
        if (iSa == 0) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.e(str, "show_game_info_view is 0, hide gameInfo entrance", null);
            return;
        }
        if (v0()) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.e(str, "now not support landscape, hide gameInfo entrance", null);
            return;
        }
        if (this.f106529w) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "paused, return", null);
            return;
        }
        dk1 dk1Var = ((zd2.v0) P0(zd2.v0.class)).G2;
        if (dk1Var == null) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.e(str, "liveGameData is null", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1740, 5);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "liveGameData visibility:%d", Integer.valueOf(dk1Var.getInteger(0)));
        vb2.e eVar = this.f106526t;
        FinderLiveGameInfoView finderLiveGameInfoView = this.f106522p;
        finderLiveGameInfoView.setSurfaceMgr(eVar);
        if (dk1Var.getInteger(0) == 0) {
            K0(8);
            return;
        }
        if (u0() != 0) {
            K0(0);
            t1(true);
            com.tencent.mm.sdk.platformtools.m2.j(str, "show game data", null);
            finderLiveGameInfoView.setup((zd2.v0) S0().a(zd2.v0.class));
        }
        com.tencent.mm.protobuf.g byteString = dk1Var.getByteString(1);
        String strH = byteString != null ? byteString.h(com.tencent.mapsdk.internal.rv.f32703b) : null;
        if (!kotlin.jvm.internal.o.b(finderLiveGameInfoView.f109551u, strH) && strH != null) {
            finderLiveGameInfoView.f109551u = strH;
            finderLiveGameInfoView.f(strH);
        }
        if (this.f106524r) {
            aa0.t tVar = (aa0.t) bv4.n0.c(aa0.t.class);
            ((aa0.t) bv4.n0.c(aa0.t.class)).getClass();
            ((z90.r) tVar).getClass();
            p34.a.f324097a.b("portrait_game_outfits_data_available");
            this.f106524r = false;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1740, 10);
        }
    }

    public final void t1(boolean z16) {
        FinderLiveGameInfoView finderLiveGameInfoView = this.f106522p;
        ViewGroup.LayoutParams layoutParams = finderLiveGameInfoView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        ViewGroup viewGroup = this.f3734d;
        if (z16) {
            layoutParams2.bottomMargin = viewGroup.getContext().getResources().getDimensionPixelOffset(R.dimen.br);
            finderLiveGameInfoView.setSurfaceMgr(this.f106526t);
            finderLiveGameInfoView.setup((zd2.v0) S0().a(zd2.v0.class));
        } else {
            layoutParams2.bottomMargin = viewGroup.getContext().getResources().getDimensionPixelOffset(R.dimen.cz);
        }
        finderLiveGameInfoView.setLayoutParams(layoutParams2);
    }

    public final void u1(int i16, View preview, int i17) {
        kotlin.jvm.internal.o.g(preview, "preview");
        if (v0()) {
            return;
        }
        FinderLiveGameInfoView finderLiveGameInfoView = this.f106522p;
        ViewGroup.LayoutParams layoutParams = finderLiveGameInfoView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (i17 > 0) {
            layoutParams2.topMargin = i16 + i17;
            this.f106528v = i17;
        } else {
            int i18 = this.f106528v;
            if (i18 > 0) {
                layoutParams2.topMargin = i18 + i16;
            } else {
                layoutParams2.topMargin = preview.getHeight() + i16;
            }
        }
        finderLiveGameInfoView.setLayoutParams(layoutParams2);
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(preview.getHeight()), Integer.valueOf(layoutParams2.topMargin), Integer.valueOf(i16), Integer.valueOf(i17)};
        String str = this.f106523q;
        com.tencent.mm.sdk.platformtools.m2.j(str, "y:%d, preview.height:%d, topMargin:%d\uff0c topMarginPreviewParent:%d, previewHeight:%d", objArr);
        if (this.f106527u == null) {
            this.f106527u = preview;
        }
        v1();
        this.f106530x = new di(this);
        finderLiveGameInfoView.getViewTreeObserver().addOnGlobalLayoutListener(this.f106530x);
        com.tencent.mm.sdk.platformtools.m2.j(str, "gameInfoLayoutListener:" + this.f106530x + " attach", null);
    }

    public final void v1() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f106523q, "gameInfoLayoutListener:" + this.f106530x + " deAttach", null);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f106530x;
        if (onGlobalLayoutListener != null) {
            this.f106522p.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        this.f106530x = null;
    }
}
