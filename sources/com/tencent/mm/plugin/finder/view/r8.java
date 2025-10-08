package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.graphics.Point;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class r8 {
    public r8(kotlin.jvm.internal.i iVar) {
    }

    public final FinderFavDrawer a(final Context context, Window window, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(window, "window");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFavDrawer", "createDrawerToAttachWindow ", null);
        final FinderFavDrawer finderFavDrawer = new FinderFavDrawer(context);
        finderFavDrawer.setScene(i16);
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.Z7).getValue()).p()).intValue() == 1) {
            finderFavDrawer.setChangeBackgroundAlpha(false);
            finderFavDrawer.setBackgroundColorRes(R.color.a9e);
        }
        float fA = 1 - eo2.a.f222480a.a(context);
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z16) {
            if (i18 >= i17) {
                i17 = i18;
            }
            i18 = i17;
        }
        finderFavDrawer.setTopOffset((int) (i18 * fA));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (i16 == 0) {
            h0Var.f292782d = new tn2.c(new com.tencent.mm.plugin.finder.feed.e8(context));
        } else {
            h0Var.f292782d = new tn2.c(new com.tencent.mm.plugin.finder.feed.e8(context));
        }
        tn2.c cVar = (tn2.c) h0Var.f292782d;
        cVar.getClass();
        Context context2 = finderFavDrawer.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        cVar.f365991p = context2;
        ((com.tencent.mm.plugin.finder.feed.e8) cVar.f365982d).getClass();
        finderFavDrawer.setId(R.id.edy);
        cVar.f365986h = finderFavDrawer;
        finderFavDrawer.setSquaresBackgroundResource(R.drawable.xo);
        finderFavDrawer.setEnableClickBackgroundToCloseDrawer(true);
        finderFavDrawer.h(cVar);
        finderFavDrawer.setBuilder((tn2.c) h0Var.f292782d);
        window.getDecorView().post(new q8(context, layoutParams, window, finderFavDrawer, h0Var));
        if (context instanceof MMFragmentActivity) {
            ((MMFragmentActivity) context).getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.view.FinderFavDrawer$Companion$createDrawerToAttachWindow$2
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public final void onDestroy() {
                    finderFavDrawer.b();
                    ((MMFragmentActivity) context).getLifecycle().c(this);
                }
            });
        }
        return finderFavDrawer;
    }
}
