package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.graphics.Point;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class pb {
    public pb(kotlin.jvm.internal.i iVar) {
    }

    public final FinderLikeDrawer a(final Context context, Window window, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(window, "window");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLikeDrawer", "createDrawerToAttachWindow ", null);
        final FinderLikeDrawer finderLikeDrawer = new FinderLikeDrawer(context);
        finderLikeDrawer.setScene(i16);
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.Z7).getValue()).p()).intValue() == 1) {
            finderLikeDrawer.setChangeBackgroundAlpha(false);
            finderLikeDrawer.setBackgroundColorRes(R.color.a9e);
        }
        float fA = 1 - eo2.a.f222480a.a(context);
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z17 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z17) {
            if (i18 >= i17) {
                i17 = i18;
            }
            i18 = i17;
        }
        finderLikeDrawer.setTopOffset((int) (i18 * fA));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        tn2.f fVar = i16 == 1 ? new tn2.f(new com.tencent.mm.plugin.finder.feed.kb(context, z16)) : i16 == 2 ? new tn2.f(new com.tencent.mm.plugin.finder.feed.hd(context, z16)) : i16 == 3 ? new tn2.f(new com.tencent.mm.plugin.finder.feed.e7(context)) : i16 == 4 ? new tn2.f(new com.tencent.mm.plugin.finder.feed.dh(context)) : new tn2.f(new com.tencent.mm.plugin.finder.feed.hd(context, z16));
        h0Var.f292782d = fVar;
        Context context2 = finderLikeDrawer.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        fVar.f366002o = context2;
        int scene = fVar.f365994d.getScene();
        if (scene == 1) {
            finderLikeDrawer.setId(R.id.edz);
        } else if (scene == 2) {
            finderLikeDrawer.setId(R.id.edo);
        } else if (scene == 3) {
            finderLikeDrawer.setId(R.id.swg);
        } else if (scene == 4) {
            finderLikeDrawer.setId(R.id.szv);
        }
        fVar.f365997g = finderLikeDrawer;
        finderLikeDrawer.setSquaresBackgroundResource(R.drawable.xo);
        finderLikeDrawer.setEnableClickBackgroundToCloseDrawer(true);
        finderLikeDrawer.h(fVar);
        finderLikeDrawer.setBuilder((tn2.f) h0Var.f292782d);
        window.getDecorView().post(new ob(context, layoutParams, window, finderLikeDrawer, h0Var));
        if (context instanceof MMFragmentActivity) {
            ((MMFragmentActivity) context).getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.view.FinderLikeDrawer$Companion$createDrawerToAttachWindow$2
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public final void onDestroy() {
                    finderLikeDrawer.b();
                    ((MMFragmentActivity) context).getLifecycle().c(this);
                }
            });
        }
        return finderLikeDrawer;
    }
}
