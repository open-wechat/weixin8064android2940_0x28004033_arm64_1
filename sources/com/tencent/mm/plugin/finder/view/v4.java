package com.tencent.mm.plugin.finder.view;

import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class v4 {
    public v4(kotlin.jvm.internal.i iVar) {
    }

    public static FinderCommentDrawer a(v4 v4Var, MMFragmentActivity context, View parent, t4 t4Var, boolean z16, boolean z17, int i16, int i17, Object obj) {
        int i18;
        if ((i17 & 4) != 0) {
            t4Var = new tn2.n(new com.tencent.mm.plugin.finder.feed.b7(context));
        }
        t4 builder = t4Var;
        if ((i17 & 8) != 0) {
            z16 = false;
        }
        if ((i17 & 32) != 0) {
            i16 = 58;
        }
        v4Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(builder, "builder");
        FinderCommentDrawer finderCommentDrawer = new FinderCommentDrawer(context);
        if (z17) {
            finderCommentDrawer.setTopOffset(com.tencent.mm.ui.oj.q(context));
            finderCommentDrawer.setBackgroundColorRes(R.color.a9e);
        }
        if (((Number) ((o32.g) ((oh5.n) a20.Z7).getValue()).p()).intValue() == 1) {
            finderCommentDrawer.setChangeBackgroundAlpha(false);
            finderCommentDrawer.setBackgroundColorRes(R.color.a9e);
        }
        float fA = 1 - eo2.a.f222480a.a(context);
        int iC = com.tencent.mm.ui.nk.c(context);
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i19 = pointB.x;
        int i26 = pointB.y;
        System.nanoTime();
        boolean z18 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z18) {
            i18 = i26 - iC;
        } else {
            if (i26 >= i19) {
                i19 = i26;
            }
            i18 = i19 - iC;
        }
        finderCommentDrawer.setTopOffset((int) (i18 * fA));
        ((tn2.n) builder).y(finderCommentDrawer);
        tn2.n nVar = builder instanceof tn2.n ? (tn2.n) builder : null;
        Object obj2 = nVar != null ? nVar.f366020d : null;
        com.tencent.mm.plugin.finder.feed.b7 b7Var = obj2 instanceof com.tencent.mm.plugin.finder.feed.b7 ? (com.tencent.mm.plugin.finder.feed.b7) obj2 : null;
        if (b7Var != null) {
            b7Var.f100474e = i16;
            b7Var.D = z16;
            finderCommentDrawer.setPresenter(b7Var);
        }
        final u4 u4Var = new u4(context, parent, finderCommentDrawer, new FrameLayout.LayoutParams(-1, -1), builder, z17);
        if (((Boolean) a20.f118939a.V().p()).booleanValue()) {
            u4Var.invoke();
        } else {
            parent.post(new Runnable(u4Var) { // from class: com.tencent.mm.plugin.finder.view.x4

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f125295d;

                {
                    kotlin.jvm.internal.o.g(u4Var, "function");
                    this.f125295d = u4Var;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f125295d.invoke();
                }
            });
        }
        return finderCommentDrawer;
    }
}
