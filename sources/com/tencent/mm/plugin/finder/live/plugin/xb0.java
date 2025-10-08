package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.LinkedHashMap;

/* loaded from: classes3.dex */
public final class xb0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f108981p;

    /* renamed from: q, reason: collision with root package name */
    public final ViewGroup f108982q;

    /* renamed from: r, reason: collision with root package name */
    public final aj0.c f108983r;

    /* renamed from: s, reason: collision with root package name */
    public final String f108984s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb0(ViewGroup root, ImageView videoOrientationBtn, ViewGroup videoOrientationBg, aj0.c statueMonitor) {
        super(root, statueMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(videoOrientationBtn, "videoOrientationBtn");
        kotlin.jvm.internal.o.g(videoOrientationBg, "videoOrientationBg");
        kotlin.jvm.internal.o.g(statueMonitor, "statueMonitor");
        this.f108981p = videoOrientationBtn;
        this.f108982q = videoOrientationBg;
        this.f108983r = statueMonitor;
        this.f108984s = "Finder.LiveVideoOrientationPlugin";
        ((zd2.v0) P0(zd2.v0.class)).F5 = false;
        root.setOnClickListener(new qb0(this, root));
        root.post(new rb0(root));
        if (root.getLayoutParams() != null && (root.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && v0()) {
            ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(com.tencent.mm.ui.lk.a(root.getContext(), 28));
        }
    }

    public static void v1(xb0 xb0Var, int i16, int i17, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        boolean zV0 = xb0Var.v0();
        ViewGroup viewGroup = xb0Var.f108982q;
        ViewGroup viewGroup2 = xb0Var.f3734d;
        if (zV0) {
            viewGroup.setBackground(null);
        } else {
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = i16;
            layoutParams2.rightMargin = i17;
            viewGroup2.setLayoutParams(layoutParams2);
            viewGroup2.setTag(Integer.valueOf(i16));
            viewGroup.setBackgroundResource(R.drawable.atp);
        }
        if (((zd2.v0) xb0Var.P0(zd2.v0.class)).M6()) {
            xb0Var.K0(0);
        }
        if (!((zd2.v0) xb0Var.S0().a(zd2.v0.class)).C4()) {
            Context context = viewGroup2.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            if (!((AppCompatActivity) context).getIntent().hasExtra("KEY_MINI_APP_AD_FLOW_INFO")) {
                return;
            }
        }
        xb0Var.K0(8);
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        int i16 = this.f3734d.getContext().getResources().getConfiguration().orientation;
        com.tencent.mm.sdk.platformtools.m2.j(this.f108984s, "onMicUserChanged: micUserMap.size:" + micUserMap.size() + ", curOrientation:" + i16, null);
        if (micUserMap.size() <= 1) {
            w1(((zd2.v0) P0(zd2.v0.class)).M6(), false);
            return;
        }
        K0(8);
        if (i16 == 2) {
            i.o1(this, "PORTRAIT_ACTION_CHANGE_VIDEO", null, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void J0() {
        s1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        boolean zA5 = ((zd2.v0) P0(zd2.v0.class)).a5();
        int i17 = (i16 == 0 && (com.tencent.mm.ui.oj.y() || zA5 || ((zd2.v0) P0(zd2.v0.class)).d5())) ? 8 : i16;
        com.tencent.mm.sdk.platformtools.m2.j(this.f108984s, "setVisible: isMicLinking:" + zA5 + ", visible:" + i16 + ", newVisible:" + i17, null);
        super.K0(i17);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 5) {
            if (iOrdinal == 7) {
                ((zd2.x6) P0(zd2.x6.class)).f444333g.observe(this, new tb0(this));
                ((zd2.x6) P0(zd2.x6.class)).f444339p.observe(this, new ub0(this));
                ((zd2.w) P0(zd2.w.class)).f444284o.observe(this, new vb0(this));
                s1();
                return;
            }
            if (iOrdinal != 27 && iOrdinal != 28 && iOrdinal != 191) {
                if (iOrdinal != 192) {
                    return;
                }
                w1(((zd2.v0) P0(zd2.v0.class)).M6(), true);
                s1();
                return;
            }
        }
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void f1(Configuration configuration) {
        if (com.tencent.mm.ui.oj.y()) {
            K0(8);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var;
        boolean zB3 = ((zd2.w) P0(zd2.w.class)).B3();
        ImageView imageView = this.f108981p;
        aj0.c cVar = this.f108983r;
        String str = this.f108984s;
        if (!zB3 && !((zd2.v0) P0(zd2.v0.class)).d5()) {
            n72.v vVar = (n72.v) T0(n72.v.class);
            boolean z16 = false;
            if (vVar != null && vVar.f309241m) {
                z16 = true;
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "checkAlpha 1", null);
                imageView.setAlpha(1.0f);
                k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
                if (k0Var != null) {
                    k0Var.enableRotation();
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "checkAlpha 0", null);
        k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        if (k0Var != null) {
            k0Var.disableRatation();
        }
        imageView.setAlpha(0.0f);
    }

    public final void t1(View view) {
        ViewGroup viewGroup;
        if (u0() != 0 || view == null) {
            return;
        }
        ViewGroup viewGroup2 = this.f3734d;
        if (!(viewGroup2.getTag() instanceof Integer) || v0()) {
            return;
        }
        ei eiVar = (ei) W0(ei.class);
        if (!(eiVar != null && eiVar.u0() == 0)) {
            y62.ze zeVar = (y62.ze) T0(y62.ze.class);
            iN3 = zeVar != null ? zeVar.N3() : 0;
            com.tencent.mm.sdk.platformtools.m2.j(this.f108984s, "checkLayoutParam gameBannerHeight:" + iN3, null);
        } else if (eiVar != null && (viewGroup = eiVar.f3734d) != null) {
            iN3 = viewGroup.getHeight();
        }
        Object tag = viewGroup2.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag).intValue() + iN3;
        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        Integer numValueOf = marginLayoutParams != null ? Integer.valueOf(marginLayoutParams.topMargin) : null;
        if (numValueOf != null && numValueOf.intValue() == iIntValue) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = iIntValue;
        }
        viewGroup2.requestLayout();
    }

    public final void u1(int i16, int i17, int i18) {
        int iN3;
        ViewGroup viewGroup;
        boolean zV0 = v0();
        ViewGroup viewGroup2 = this.f108982q;
        ViewGroup viewGroup3 = this.f3734d;
        if (zV0) {
            ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(com.tencent.mm.ui.lk.a(viewGroup3.getContext(), 28));
            viewGroup2.setBackground(null);
        } else {
            ei eiVar = (ei) W0(ei.class);
            if (eiVar != null && eiVar.u0() == 0) {
                iN3 = (eiVar == null || (viewGroup = eiVar.f3734d) == null) ? 0 : viewGroup.getHeight();
            } else {
                y62.ze zeVar = (y62.ze) T0(y62.ze.class);
                iN3 = zeVar != null ? zeVar.N3() : 0;
                com.tencent.mm.sdk.platformtools.m2.j(this.f108984s, "requestLayout gameBannerHeight:" + iN3, null);
            }
            ViewGroup.LayoutParams layoutParams2 = viewGroup3.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
            int i19 = i17 + i18;
            layoutParams3.topMargin = iN3 + i19;
            viewGroup3.setTag(Integer.valueOf(i19));
            layoutParams3.rightMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4);
            viewGroup3.setLayoutParams(layoutParams3);
            viewGroup2.setBackgroundResource(R.drawable.atp);
        }
        if (((zd2.v0) P0(zd2.v0.class)).M6()) {
            K0(0);
        }
        if (!((zd2.v0) S0().a(zd2.v0.class)).C4()) {
            Context context = viewGroup3.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            if (!((AppCompatActivity) context).getIntent().hasExtra("KEY_MINI_APP_AD_FLOW_INFO")) {
                return;
            }
        }
        K0(8);
    }

    public final void w1(boolean z16, boolean z17) {
        ViewGroup viewGroup = this.f3734d;
        int i16 = viewGroup.getContext().getResources().getConfiguration().orientation;
        String str = this.f108984s;
        com.tencent.mm.sdk.platformtools.m2.j(str, "setLayoutOrientation isFitRenderMode:" + z16 + ",orientaion:" + i16, null);
        if (!z16) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.j(str, "setLayoutOrientation gone 1", null);
            return;
        }
        if (!z17 && ah0.v.y(((zd2.v0) P0(zd2.v0.class)).W1, 524288)) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.j(str, "setLayoutOrientation gone 2", null);
            return;
        }
        ImageView imageView = this.f108981p;
        if (i16 == 1) {
            imageView.setImageDrawable(com.tencent.mm.ui.gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_outlined_vtoh_new, -1));
            K0(0);
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Je(0, 1, yc2.j3.f434051d);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434464v, ph5.c1.k(new oh5.l("screen_type", "1")), null, null, null, null, false, 124, null);
        } else if (i16 != 2) {
            K0(8);
            com.tencent.mm.sdk.platformtools.m2.j(str, "setLayoutOrientation gone 3", null);
        } else {
            imageView.setImageDrawable(com.tencent.mm.ui.gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_outlined_htov_new, -1));
            K0(0);
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Je(0, 2, yc2.j3.f434051d);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC2, yc2.r1.f434464v, ph5.c1.k(new oh5.l("screen_type", "2")), null, null, null, null, false, 124, null);
        }
        if (!((zd2.v0) S0().a(zd2.v0.class)).C4()) {
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            if (!((AppCompatActivity) context).getIntent().hasExtra("KEY_MINI_APP_AD_FLOW_INFO")) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "forbidSetLandscape: " + ((zd2.v0) P0(zd2.v0.class)).f444210r2, null);
                if (!((zd2.v0) P0(zd2.v0.class)).f444210r2) {
                    return;
                }
            }
        }
        K0(8);
        com.tencent.mm.sdk.platformtools.m2.j(str, "setLayoutOrientation gone 4", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        ((zd2.c6) P0(zd2.c6.class)).f443662t.observe(this, new wb0(this));
    }
}
