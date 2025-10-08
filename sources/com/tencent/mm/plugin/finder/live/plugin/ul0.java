package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public interface ul0 {
    private default boolean E(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    qd2.t A();

    void B(Bundle bundle, Object obj, long j16);

    void U();

    int b0();

    void c0(Object obj);

    void g0();

    View getView();

    void j(Object obj);

    default Rect m(View view) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        int measuredHeight = view.getMeasuredHeight();
        View viewFindViewById = view.findViewById(R.id.hal);
        if (viewFindViewById == null) {
            return new Rect(0, 0, 0, 0);
        }
        int measuredWidth = viewFindViewById.getMeasuredWidth();
        viewFindViewById.getMeasuredHeight();
        int[] iArrS = ah0.v.s(view);
        int[] iArrS2 = ah0.v.s(viewFindViewById);
        float dimension = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cs);
        Rect rect = new Rect();
        if (md2.k4.f304092a.A1()) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
            s3 s3Var = k0Var != null ? (s3) k0Var.getPlugin(s3.class) : null;
            if (s3Var != null) {
                zk2.d dVar = s3Var.f108211x;
                int[] iArrS3 = ah0.v.s(dVar.b());
                int[] iArrS4 = ah0.v.s(dVar.f445452n);
                int measuredWidth2 = dVar.f445452n.getMeasuredWidth();
                rect.left = (iArrS4[0] - iArrS[0]) + ((int) ((measuredWidth2 / 2) - (((iArrS2[0] - r18) + (measuredWidth / 2)) * 0.3f)));
                int i16 = iArrS3[1] - iArrS[1];
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                rect.top = (int) ((i16 - ((layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null) != null ? r0.bottomMargin : 0)) - dimension);
                com.tencent.mm.sdk.platformtools.m2.j("IFinderLivePromoteItem", "get source rect, entrance loc = " + ph5.z.X(iArrS4, null, null, null, 0, null, null, 63, null) + " view loc = " + ph5.z.X(iArrS, null, null, null, 0, null, null, 63, null) + ", viewHeight = " + measuredHeight + ", top = " + rect.top, null);
            }
        } else {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = qb2.nc.f334687d;
            ld0 ld0Var = k0Var2 != null ? (ld0) k0Var2.getPlugin(ld0.class) : null;
            if (ld0Var != null) {
                int[] iArrS5 = ah0.v.s(ld0Var.f107311x.b());
                int[] iArrF1 = ld0Var.F1();
                int measuredWidth3 = ld0Var.f107311x.h().getMeasuredWidth();
                rect.left = (iArrF1[0] - iArrS[0]) + ((int) ((measuredWidth3 / 2) - (((iArrS2[0] - r18) + (measuredWidth / 2)) * 0.3f)));
                int i17 = iArrS5[1] - iArrS[1];
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                rect.top = (int) ((i17 - ((layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null) != null ? r0.bottomMargin : 0)) - dimension);
                com.tencent.mm.sdk.platformtools.m2.j("IFinderLivePromoteItem", "get source rect, entrance loc = " + ph5.z.X(iArrF1, null, null, null, 0, null, null, 63, null) + " view loc = " + ph5.z.X(iArrS, null, null, null, 0, null, null, 63, null) + ", viewHeight = " + measuredHeight + ", imgWidth = " + measuredWidth + ", top = " + rect.top, null);
            }
        }
        return rect;
    }

    int m0();

    default boolean n0() {
        if (md2.k4.f304092a.A1()) {
            qb2.nc ncVar = qb2.nc.f334681a;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
            s3 s3Var = k0Var != null ? (s3) k0Var.getPlugin(s3.class) : null;
            if (s3Var != null && s3Var.f108211x.isVisible()) {
                return true;
            }
        } else {
            qb2.nc ncVar2 = qb2.nc.f334681a;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = qb2.nc.f334687d;
            ld0 ld0Var = k0Var2 != null ? (ld0) k0Var2.getPlugin(ld0.class) : null;
            if (ld0Var != null && ld0Var.f107311x.isVisible()) {
                return true;
            }
        }
        return false;
    }

    default void onPause() {
    }

    default void onResume() {
    }

    default void p0(Bundle bundle, long j16) {
    }

    default void s() {
    }

    default void t(i plugin, di5.a callback) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (((Number) ((o32.g) ((oh5.n) x52.nl.f420505m6).getValue()).p()).intValue() == 1) {
            if (!n0()) {
                com.tencent.mm.sdk.platformtools.m2.e("IFinderLivePromoteItem", "runDelShopBubbleAnimateV2 when shopping not visible", null);
                callback.invoke();
                return;
            }
            View view = getView();
            if (view.findViewById(R.id.fm5) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("IFinderLivePromoteItem", "try del anim when bubble not attached", null);
                return;
            }
            Rect rectM = m(view);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            ld2.u.n(plugin, kotlinx.coroutines.internal.b0.f293133a, null, new ml0(this, view, rectM, callback, null), 2, null);
            return;
        }
        View view2 = getView();
        kotlin.jvm.internal.o.g(view2, "view");
        int measuredWidth = view2.getMeasuredWidth();
        int measuredHeight = view2.getMeasuredHeight();
        int[] iArrS = ah0.v.s(view2);
        Rect rect = new Rect();
        if (md2.k4.f304092a.A1()) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
            s3 s3Var = k0Var != null ? (s3) k0Var.getPlugin(s3.class) : null;
            if (s3Var != null) {
                int[] iArrS2 = ah0.v.s(s3Var.f108211x.f445452n);
                Context context = view2.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                if (E(context)) {
                    rect.left = (int) ((iArrS2[0] - ((measuredWidth * 0.8f) / 2)) - iArrS[0]);
                } else {
                    int i16 = iArrS2[0];
                    int i17 = measuredWidth / 2;
                    int i18 = i16 - i17;
                    rect.left = i18;
                    if (i16 >= i17) {
                        rect.left = i18 + ((int) ((measuredWidth * 0.2f) / 2));
                    }
                }
                rect.bottom = -((int) (measuredHeight * 0.6f));
            }
        } else {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = qb2.nc.f334687d;
            ld0 ld0Var = k0Var2 != null ? (ld0) k0Var2.getPlugin(ld0.class) : null;
            if (ld0Var != null) {
                int[] iArrF1 = ld0Var.F1();
                Context context2 = view2.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                if (E(context2)) {
                    rect.left = (int) ((iArrF1[0] - ((measuredWidth * 0.8f) / 2)) - iArrS[0]);
                } else {
                    int i19 = iArrF1[0];
                    int i26 = measuredWidth / 2;
                    int i27 = i19 - i26;
                    rect.left = i27;
                    if (i19 >= i26) {
                        rect.left = i27 + ((int) ((measuredWidth * 0.2f) / 2));
                    }
                }
                rect.bottom = -((int) (measuredHeight * 0.6f));
            }
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.2f, 1.0f).setDuration(300L);
        duration.addUpdateListener(new kl0(view2, rect));
        duration.addListener(new ll0(callback));
        duration.start();
    }
}
