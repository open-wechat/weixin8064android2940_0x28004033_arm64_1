package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;

/* loaded from: classes3.dex */
public final class x00 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f108933p;

    /* renamed from: q, reason: collision with root package name */
    public final String f108934q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f108935r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f108936s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f108937t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x00(ViewGroup rootView, aj0.c statusMonitor) {
        super(rootView, statusMonitor, null);
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108933p = rootView;
        this.f108934q = "FinderLiveOneClickGameTipsPlugin";
        this.f108935r = oh5.h.a(new w00(this));
        this.f108936s = oh5.h.a(new n00(this));
        this.f108937t = oh5.h.a(new k00(this));
        rootView.setOnTouchListener(new j00(this));
    }

    public static final void s1(x00 x00Var, View view) {
        x00Var.getClass();
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i16 = pointB.y;
        int i17 = pointB.x;
        int i18 = !x00Var.v0() ? i16 : i17;
        int i19 = !x00Var.v0() ? i17 : i16;
        int[] iArrS = ah0.v.s(view);
        int width = iArrS[0] + view.getWidth();
        int i26 = iArrS[1];
        ViewGroup viewGroup = x00Var.f108933p;
        float dimension = viewGroup.getContext().getResources().getDimension(R.dimen.f36459bj);
        float dimension2 = viewGroup.getContext().getResources().getDimension(R.dimen.f36490c9);
        float dimension3 = viewGroup.getContext().getResources().getDimension(R.dimen.f36506cn);
        float f16 = (i18 - i26) - dimension;
        if (!md2.k4.f304092a.A1()) {
            f16 -= dimension3;
        }
        oh5.g gVar = x00Var.f108935r;
        float f17 = 2;
        float width2 = ((i19 - width) + (view.getWidth() / 2)) - ((((TextView) ((oh5.n) gVar).getValue()).getPaint().measureText(((TextView) ((oh5.n) gVar).getValue()).getText().toString()) + viewGroup.getContext().getResources().getDimension(R.dimen.f36526d7)) / f17);
        if (width2 >= dimension2) {
            dimension2 = width2;
        }
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), (int) dimension2, (int) f16);
        LinearLayout linearLayout = viewGroup instanceof LinearLayout ? (LinearLayout) viewGroup : null;
        if (linearLayout != null) {
            linearLayout.setGravity(85);
        }
        float width3 = ((i19 - dimension2) - width) + ((view.getWidth() / 2) - (viewGroup.getContext().getResources().getDimension(R.dimen.f36550dv) / f17));
        oh5.g gVar2 = x00Var.f108937t;
        ViewGroup.LayoutParams layoutParams = ((View) ((oh5.n) gVar2).getValue()).getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.rightMargin = (int) width3;
            layoutParams2.bottomMargin = (int) viewGroup.getContext().getResources().getDimension(R.dimen.f36550dv);
            ((View) ((oh5.n) gVar2).getValue()).setLayoutParams(layoutParams2);
        }
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j(x00Var.f108934q, "targetView = " + view + ",targetViewLoc-x = " + iArrS[0] + ", screenHeightHardWare = " + i16 + ", screenWidthHardWare = " + i17 + ", targetViewRight = " + width + ", targetViewTop = " + i26 + ", paddingBottom = " + f16 + ", paddingEnd = " + dimension2 + ", ", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 123 || iOrdinal == 126) {
            t1();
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

    public final void t1() {
        com.tencent.mm.plugin.finder.live.widget.qi qiVar;
        ci ciVar = (ci) W0(ci.class);
        if ((ciVar == null || (qiVar = ciVar.f106240p) == null) ? false : kotlin.jvm.internal.o.b(qiVar.c(), Boolean.TRUE)) {
            u1();
            return;
        }
        if (u0() != 0) {
            String str = ((zd2.v0) P0(zd2.v0.class)).X5;
            if (str == null || str.length() == 0) {
                return;
            }
            w1(((zd2.v0) P0(zd2.v0.class)).X5, new m00(this));
            return;
        }
        View viewV1 = v1();
        if (viewV1 != null) {
            if (!viewV1.isShown()) {
                viewV1 = null;
            }
            if (viewV1 != null) {
                viewV1.post(new l00(this, viewV1));
                return;
            }
        }
        u1();
    }

    public final void u1() {
        K0(8);
    }

    public final View v1() {
        if (((zd2.v0) P0(zd2.v0.class)).Q) {
            ld0 ld0Var = (ld0) W0(ld0.class);
            if (ld0Var != null) {
                return ld0Var.E1();
            }
            return null;
        }
        if (md2.k4.f304092a.A1()) {
            s3 s3Var = (s3) W0(s3.class);
            if (s3Var != null) {
                return s3Var.C.f113759d;
            }
            return null;
        }
        ld0 ld0Var2 = (ld0) W0(ld0.class);
        if (ld0Var2 != null) {
            return ld0Var2.E1();
        }
        return null;
    }

    public final void w1(String str, di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (kotlin.jvm.internal.o.b(((zd2.v0) P0(zd2.v0.class)).f444260z2.getValue(), Boolean.TRUE)) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f108934q, "[refreshBubble] bubble confilct", null);
            return;
        }
        View viewV1 = v1();
        if (viewV1 != null) {
            View view = viewV1.isShown() ? viewV1 : null;
            if (view != null) {
                view.post(new t00(this, str, view, callback));
                return;
            }
        }
        u1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        super.y0();
        ((zd2.v0) P0(zd2.v0.class)).R5.observe(this, new q00(this));
        ((zd2.v0) P0(zd2.v0.class)).A2.observe(this, new r00(this));
        e72.d0 d0Var = (e72.d0) T0(e72.d0.class);
        if (d0Var == null || (liveMutableData = d0Var.f219530v) == null) {
            return;
        }
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new s00(this));
    }
}
