package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class d5 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f106334p;

    /* renamed from: q, reason: collision with root package name */
    public final View f106335q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f106336r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f106337s;

    /* renamed from: t, reason: collision with root package name */
    public final tw4.t4 f106338t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(ViewGroup root, aj0.c statueMonitor) throws Resources.NotFoundException {
        super(root, statueMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statueMonitor, "statueMonitor");
        this.f106334p = statueMonitor;
        View viewFindViewById = root.findViewById(R.id.igy);
        this.f106335q = viewFindViewById;
        com.tencent.mm.ui.nk.c(root.getContext());
        this.f106338t = new z4(this, root);
        viewFindViewById.setOnClickListener(new y4(this));
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (v0() && root.getLayoutParams() != null && (root.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            int iS0 = s0();
            if (iS0 == 1) {
                ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(com.tencent.mm.ui.nk.c(root.getContext()));
            } else if (iS0 == 3) {
                ViewGroup.LayoutParams layoutParams2 = root.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd(com.tencent.mm.ui.lk.a(root.getContext(), 16));
            }
        }
        md2.k4 k4Var = md2.k4.f304092a;
        md2.k4.c(k4Var, root, this, false, false, 8, null);
        if (k4Var.A1()) {
            return;
        }
        k4Var.e(this);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void J0() {
        ViewGroup viewGroup = this.f3734d;
        if (com.tencent.mm.ui.nk.c(viewGroup.getContext()) == 0) {
            com.tencent.mm.ui.lk.a(viewGroup.getContext(), 16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 5) {
            if (iOrdinal == 7) {
                K0(0);
                return;
            }
            if (iOrdinal == 8) {
                if (!this.f106337s) {
                    y62.u uVar = (y62.u) T0(y62.u.class);
                    if (uVar != null) {
                        uVar.N3();
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ViewGroup viewGroup = this.f3734d;
                arrayList.add(viewGroup.getContext().getResources().getString(((zd2.v0) P0(zd2.v0.class)).O4 ? R.string.e3l : R.string.e_k));
                arrayList2.add(2);
                if (((zd2.v0) P0(zd2.v0.class)).Z2 && !((zd2.v0) P0(zd2.v0.class)).O4) {
                    arrayList.add(viewGroup.getContext().getResources().getString(R.string.gdu));
                    arrayList2.add(0);
                }
                if (this.f106336r == null) {
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(viewGroup.getContext(), 1, true);
                    this.f106336r = i1Var;
                    i1Var.f198461i = new b5(this, arrayList, arrayList2);
                    i1Var.f198469q = this.f106338t;
                    i1Var.p(new c5(this));
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = this.f106336r;
                if (i1Var2 != null) {
                    i1Var2.u();
                    return;
                }
                return;
            }
            if (iOrdinal != 27 && iOrdinal != 28) {
                return;
            }
        }
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        d5 d5Var;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorClosePlugin", "anchorCloseLive", null);
        if (!v0()) {
            t1(this.f106334p);
            return;
        }
        y62.xb xbVar = (y62.xb) T0(y62.xb.class);
        if (xbVar != null) {
            if (xbVar.I3()) {
                xbVar.f208503g = new y62.vb(xbVar);
                ((zd2.v0) xbVar.business(zd2.v0.class)).f444204q2 = true;
                xbVar.O3();
            } else {
                com.tencent.mm.plugin.finder.live.view.kc kcVar = xbVar.f208501e;
                if (kcVar == null || (d5Var = (d5) kcVar.getPlugin(d5.class)) == null) {
                    return;
                }
                com.tencent.mm.plugin.finder.live.view.kc kcVar2 = xbVar.f208501e;
                d5Var.t1(kcVar2 instanceof aj0.c ? (aj0.c) kcVar2 : null);
            }
        }
    }

    public final void t1(aj0.c cVar) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_MANUAL", true);
        bundle.putBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_IF_CLOSE_LIVE", true);
        if (cVar != null) {
            cVar.statusChange(aj0.b.H, bundle);
        }
        boolean z16 = this.f106337s;
        com.tencent.mm.plugin.finder.assist.z8 z8Var = com.tencent.mm.plugin.finder.assist.z8.f97262a;
        if (z16) {
            com.tencent.mm.plugin.finder.assist.u8 u8Var = com.tencent.mm.plugin.finder.assist.u8.f97112a;
            if (com.tencent.mm.plugin.finder.assist.s8.f97066b == 2) {
                com.tencent.mm.plugin.finder.assist.s8.f97066b = 0;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.u8.f97115d, 1130L);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportSecondaryManualClose but not record live!", null);
            }
            z8Var.b(S0(), com.tencent.mm.plugin.appbrand.jsapi.pay.z.CTRL_INDEX, 0, "secondaryManualClose", "0-vBitrate:" + sh0.w.f356156c);
            return;
        }
        if (((zd2.v0) P0(zd2.v0.class)).O4) {
            com.tencent.mm.plugin.finder.assist.u8 u8Var2 = com.tencent.mm.plugin.finder.assist.u8.f97112a;
            if (com.tencent.mm.plugin.finder.assist.s8.f97066b == 3) {
                com.tencent.mm.plugin.finder.assist.s8.f97066b = 0;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.u8.f97115d, 1140L);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportExternalManualClose but not record live!", null);
            }
            z8Var.b(S0(), com.tencent.mm.plugin.appbrand.jsapi.wccoin.u.CTRL_INDEX, 0, "externalManualClose", "0-vBitrate:" + sh0.w.f356156c);
            return;
        }
        com.tencent.mm.plugin.finder.assist.u8 u8Var3 = com.tencent.mm.plugin.finder.assist.u8.f97112a;
        if (com.tencent.mm.plugin.finder.assist.s8.f97066b == 1) {
            com.tencent.mm.plugin.finder.assist.s8.f97066b = 0;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(com.tencent.mm.plugin.finder.assist.u8.f97115d, 1120L);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportAnchorManualClose but not record live!", null);
        }
        com.tencent.mm.plugin.finder.assist.z8.f97267f = nt0.kc.a();
        z8Var.b(S0(), 1120, 0, "anchorManualClose", "0-vBitrate:" + sh0.w.f356156c);
    }
}
