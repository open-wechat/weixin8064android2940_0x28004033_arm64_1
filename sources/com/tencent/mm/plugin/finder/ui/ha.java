package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderFavDrawer;

/* loaded from: classes2.dex */
public final class ha implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderMsgFeedDetailUI f121638d;

    public ha(FinderMsgFeedDetailUI finderMsgFeedDetailUI) {
        this.f121638d = finderMsgFeedDetailUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderMsgFeedDetailUI finderMsgFeedDetailUI = this.f121638d;
        BaseFinderFeed baseFinderFeed = finderMsgFeedDetailUI.B;
        if (baseFinderFeed != null) {
            com.tencent.mm.plugin.finder.feed.a9 a9Var = finderMsgFeedDetailUI.f120978t;
            if (a9Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            androidx.recyclerview.widget.h3 h3VarP0 = a9Var.getRecyclerView().p0(0, false);
            c75.s0 s0Var = h3VarP0 instanceof c75.s0 ? (c75.s0) h3VarP0 : null;
            if (s0Var != null) {
                AppCompatActivity context = finderMsgFeedDetailUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                com.tencent.mm.plugin.finder.viewmodel.component.f4 f4Var = (com.tencent.mm.plugin.finder.viewmodel.component.f4) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.f4.class);
                com.tencent.mm.plugin.finder.feed.a9 a9Var2 = finderMsgFeedDetailUI.f120978t;
                if (a9Var2 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                FinderFavDrawer finderFavDrawer = a9Var2.f103035i;
                if (finderFavDrawer == null) {
                    kotlin.jvm.internal.o.o("favDrawer");
                    throw null;
                }
                f4Var.getClass();
                com.tencent.mm.plugin.finder.viewmodel.component.f4.M3(f4Var, null, baseFinderFeed, s0Var, new com.tencent.mm.plugin.finder.viewmodel.component.x2(finderFavDrawer), new com.tencent.mm.plugin.finder.viewmodel.component.y2(finderFavDrawer), false, 32, null);
                Activity context2 = f4Var.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                com.tencent.mm.plugin.finder.viewmodel.component.xa xaVar = (com.tencent.mm.plugin.finder.viewmodel.component.xa) zVar.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.xa.class);
                com.tencent.mm.plugin.finder.viewmodel.component.z2 z2Var = new com.tencent.mm.plugin.finder.viewmodel.component.z2(finderFavDrawer);
                xaVar.getClass();
                finderFavDrawer.h(new com.tencent.mm.plugin.finder.viewmodel.component.va(z2Var, xaVar, 7, null));
            }
            com.tencent.mm.plugin.finder.feed.a9 a9Var3 = finderMsgFeedDetailUI.f120978t;
            if (a9Var3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            FinderFavDrawer finderFavDrawer2 = a9Var3.f103035i;
            if (finderFavDrawer2 == null) {
                kotlin.jvm.internal.o.o("favDrawer");
                throw null;
            }
            FinderItem feedObj = baseFinderFeed.getFeedObject();
            kotlin.jvm.internal.o.g(feedObj, "feedObj");
            if (finderFavDrawer2.q()) {
                return;
            }
            finderFavDrawer2.feedObj = feedObj;
            finderFavDrawer2.r(true, true, 0);
        }
    }
}
