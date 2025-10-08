package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class m10 extends i {
    public final String A;
    public int B;

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f107381p;

    /* renamed from: q, reason: collision with root package name */
    public final String f107382q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f107383r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f107384s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f107385t;

    /* renamed from: u, reason: collision with root package name */
    public MMPAGView f107386u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f107387v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f107388w;

    /* renamed from: x, reason: collision with root package name */
    public z52.h f107389x;

    /* renamed from: y, reason: collision with root package name */
    public final String f107390y;

    /* renamed from: z, reason: collision with root package name */
    public final String f107391z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m10(ViewGroup rootView, aj0.c statusMonitor) {
        super(rootView, statusMonitor, null);
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107381p = rootView;
        this.f107382q = "FinderLiveOneClickGiftPlugin";
        this.f107383r = oh5.h.a(new l10(this));
        this.f107384s = oh5.h.a(new k10(this));
        this.f107385t = oh5.h.a(new e10(this));
        this.f107387v = oh5.h.a(new d10(this));
        this.f107388w = oh5.h.a(new c10(this));
        this.f107390y = "live_gift_bubble_gift_id";
        this.f107391z = "live_gift_bubble_text";
        this.A = "live_gift_bubble_flip_type";
        this.B = 8;
        rootView.setOnTouchListener(new y00(this));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(u1(), "live_gift_bubble");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(u1(), 32, 25561);
        u1().setOnClickListener(new a10(this, statusMonitor));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        ViewGroup viewGroupH1;
        kotlin.jvm.internal.o.g(status, "status");
        if (b10.f106040a[status.ordinal()] == 1 && u0() == 0) {
            ld0 ld0Var = (ld0) W0(ld0.class);
            oh5.f0 f0Var = null;
            if (ld0Var != null && (viewGroupH1 = ld0Var.H1()) != null) {
                if (!viewGroupH1.isShown()) {
                    viewGroupH1 = null;
                }
                if (viewGroupH1 != null) {
                    s1(viewGroupH1);
                    f0Var = oh5.f0.f319900a;
                }
            }
            if (f0Var == null) {
                t1();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1(View view) {
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i16 = pointB.y;
        int i17 = pointB.x;
        int i18 = (!v0() || com.tencent.mm.ui.oj.a0()) ? i16 : i17;
        int i19 = (!v0() || com.tencent.mm.ui.oj.a0()) ? i17 : i16;
        int[] iArrS = ah0.v.s(view);
        int width = iArrS[0] + view.getWidth();
        int i26 = iArrS[1];
        ViewGroup viewGroup = this.f107381p;
        float dimension = viewGroup.getContext().getResources().getDimension(R.dimen.f36550dv);
        float dimension2 = viewGroup.getContext().getResources().getDimension(R.dimen.f36490c9);
        float f16 = (i18 - i26) - dimension;
        float dimension3 = (i19 - width) - viewGroup.getContext().getResources().getDimension(R.dimen.f36543dn);
        if (dimension3 >= dimension2) {
            dimension2 = dimension3;
        }
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), (int) dimension2, (int) f16);
        LinearLayout linearLayout = viewGroup instanceof LinearLayout ? (LinearLayout) viewGroup : null;
        if (linearLayout != null) {
            linearLayout.setGravity(85);
        }
        float width2 = ((i19 - dimension2) - width) + ((view.getWidth() / 2) - (viewGroup.getContext().getResources().getDimension(R.dimen.f36506cn) / 2));
        oh5.g gVar = this.f107388w;
        ViewGroup.LayoutParams layoutParams = ((View) ((oh5.n) gVar).getValue()).getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.rightMargin = (int) width2;
            ((View) ((oh5.n) gVar).getValue()).setLayoutParams(layoutParams2);
        }
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f107382q, "targetView = " + view + ",targetViewLoc-x = " + iArrS[0] + ", screenHeightHardWare = " + i16 + ", screenWidthHardWare = " + i17 + ", targetViewRight = " + width + ", targetViewTop = " + i26 + ", paddingBottom = " + f16 + ", paddingEnd = " + dimension2 + ", ", null);
        }
    }

    public final void t1() {
        K0(8);
        this.B = 8;
        MMPAGView mMPAGView = this.f107386u;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
        this.f107386u = null;
    }

    public final View u1() {
        return (View) this.f107387v.getValue();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        LiveMutableData liveMutableData2;
        super.y0();
        ((h62.w) P0(h62.w.class)).f259317h.observe(this, new f10(this));
        ((zd2.v0) P0(zd2.v0.class)).f444168j3.observe(this, new h10(this));
        y62.r7 r7Var = (y62.r7) T0(y62.r7.class);
        if (r7Var != null && (liveMutableData2 = r7Var.A) != null) {
            liveMutableData2.observe(this, new i10(this));
        }
        e72.d0 d0Var = (e72.d0) T0(e72.d0.class);
        if (d0Var == null || (liveMutableData = d0Var.f219530v) == null) {
            return;
        }
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new j10(this));
    }
}
