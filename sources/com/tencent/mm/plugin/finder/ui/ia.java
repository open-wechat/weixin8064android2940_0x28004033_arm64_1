package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;

/* loaded from: classes2.dex */
public final class ia implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderMsgFeedDetailUI f121683d;

    /* renamed from: e */
    public final /* synthetic */ gl.dd f121684e;

    public ia(FinderMsgFeedDetailUI finderMsgFeedDetailUI, gl.dd ddVar) {
        this.f121683d = finderMsgFeedDetailUI;
        this.f121684e = ddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderMsgFeedDetailUI finderMsgFeedDetailUI = this.f121683d;
        BaseFinderFeed baseFinderFeed = finderMsgFeedDetailUI.B;
        if (baseFinderFeed != null) {
            boolean zIsLiveFeed = baseFinderFeed.getFeedObject().isLiveFeed();
            gl.dd ddVar = this.f121684e;
            if (zIsLiveFeed) {
                com.tencent.mm.plugin.finder.feed.a9 a9Var = finderMsgFeedDetailUI.f120978t;
                if (a9Var == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                FinderLikeDrawer finderLikeDrawer = a9Var.f103036m;
                if (finderLikeDrawer == null) {
                    kotlin.jvm.internal.o.o("liveLikeDrawer");
                    throw null;
                }
                FinderItem feedObject = baseFinderFeed.getFeedObject();
                String str = ddVar.field_username;
                FinderLikeDrawer.w(finderLikeDrawer, null, feedObject, null, 0, str == null ? "" : str, null, 40, null);
                return;
            }
            com.tencent.mm.plugin.finder.feed.a9 a9Var2 = finderMsgFeedDetailUI.f120978t;
            if (a9Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            androidx.recyclerview.widget.h3 h3VarP0 = a9Var2.getRecyclerView().p0(0, false);
            c75.s0 s0Var = h3VarP0 instanceof c75.s0 ? (c75.s0) h3VarP0 : null;
            if (s0Var != null) {
                AppCompatActivity context = finderMsgFeedDetailUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                com.tencent.mm.plugin.finder.viewmodel.component.f4 f4Var = (com.tencent.mm.plugin.finder.viewmodel.component.f4) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.f4.class);
                com.tencent.mm.plugin.finder.feed.a9 a9Var3 = finderMsgFeedDetailUI.f120978t;
                if (a9Var3 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                f4Var.E3(null, baseFinderFeed, s0Var, a9Var3.j());
            }
            com.tencent.mm.plugin.finder.feed.a9 a9Var4 = finderMsgFeedDetailUI.f120978t;
            if (a9Var4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            FinderLikeDrawer finderLikeDrawer2 = a9Var4.f103034h;
            if (finderLikeDrawer2 == null) {
                kotlin.jvm.internal.o.o("friendLikeDrawer");
                throw null;
            }
            FinderItem feedObject2 = baseFinderFeed.getFeedObject();
            String str2 = ddVar.field_username;
            FinderLikeDrawer.w(finderLikeDrawer2, null, feedObject2, null, 0, str2 == null ? "" : str2, null, 40, null);
        }
    }
}
