package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.util.CommonCircleIndicator;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class tx extends i {

    /* renamed from: p, reason: collision with root package name */
    public final CommonCircleIndicator f108470p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f108471q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        View viewFindViewById = root.findViewById(R.id.bwo);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f108470p = (CommonCircleIndicator) viewFindViewById;
        super.K0(8);
        nx nxVar = new nx(this, root);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.d1.u(root, nxVar);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (ox.f107758a[status.ordinal()] == 1) {
            ((zd2.x6) P0(zd2.x6.class)).f444338o.observe(this, new px(this));
            ((zd2.x6) P0(zd2.x6.class)).f444333g.observe(this, new qx(this));
            ((zd2.x6) P0(zd2.x6.class)).f444339p.observe(this, new rx(this));
            ((zd2.w) P0(zd2.w.class)).f444284o.observe(this, new sx(this));
            boolean zB3 = ((zd2.w) P0(zd2.w.class)).B3();
            CommonCircleIndicator commonCircleIndicator = this.f108470p;
            if (zB3) {
                commonCircleIndicator.setAlpha(0.0f);
            } else {
                commonCircleIndicator.setAlpha(1.0f);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        super.K0(8);
        this.f108471q = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1(int i16, int i17, int i18) {
        RelativeLayout.LayoutParams layoutParams;
        Resources resources;
        int i19;
        int iN3;
        boolean zV0 = v0();
        ViewGroup viewGroup = this.f3734d;
        if (!zV0) {
            if (!((zd2.v0) P0(zd2.v0.class)).N4()) {
                ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                layoutParams = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams != null) {
                    layoutParams.addRule(12);
                    layoutParams.topMargin = 0;
                    layoutParams.bottomMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 14) + com.tencent.mm.ui.nk.c(viewGroup.getContext());
                }
            } else if (!v0()) {
                if (md2.k4.f304092a.A1()) {
                    resources = viewGroup.getContext().getResources();
                    i19 = R.dimen.f36518cz;
                } else {
                    resources = viewGroup.getContext().getResources();
                    i19 = R.dimen.f36535df;
                }
                float dimension = resources.getDimension(i19);
                ei eiVar = (ei) W0(ei.class);
                if (eiVar != null && eiVar.u0() == 0) {
                    iN3 = eiVar.f3734d.getHeight();
                } else {
                    y62.ze zeVar = (y62.ze) T0(y62.ze.class);
                    iN3 = zeVar != null ? zeVar.N3() : 0;
                    com.tencent.mm.sdk.platformtools.m2.j("MultiStreamIndicatorPlugin", "requestLayout gameBannerHeight:" + iN3, null);
                }
                ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                layoutParams = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams != null) {
                    layoutParams.removeRule(12);
                    layoutParams.topMargin = (int) (i17 + i18 + iN3 + ((dimension - this.f108470p.getF109374h()) / 2));
                    layoutParams.bottomMargin = 0;
                }
            }
        }
        viewGroup.requestLayout();
        this.f108471q = true;
        Integer num = (Integer) ((zd2.x6) P0(zd2.x6.class)).f444338o.getValue();
        if (num == null) {
            num = 0;
        }
        if (num.intValue() > 1) {
            super.K0(0);
            i.a1(this, this.f3734d, "MultiStreamIndicatorPlugin", false, 4, null);
        }
    }
}
