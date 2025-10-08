package com.tencent.mm.plugin.finder.search;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class o1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedSearchUI f118358d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f118359e;

    public o1(FinderFeedSearchUI finderFeedSearchUI, BaseFinderFeed baseFinderFeed) {
        this.f118358d = finderFeedSearchUI;
        this.f118359e = baseFinderFeed;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 99) {
            FinderFeedSearchUI finderFeedSearchUI = this.f118358d;
            DataBuffer dataBuffer = finderFeedSearchUI.f118119z;
            BaseFinderFeed baseFinderFeed = this.f118359e;
            int iIndexOf = dataBuffer.indexOf(baseFinderFeed);
            if (iIndexOf < 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "[UNINTEREST] pos error " + iIndexOf, null);
                return;
            }
            RecyclerView recyclerView = finderFeedSearchUI.L;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
            androidx.recyclerview.widget.z zVar = new androidx.recyclerview.widget.z();
            zVar.f7810d = 2000L;
            RecyclerView recyclerView2 = finderFeedSearchUI.L;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            recyclerView2.setItemAnimator(zVar);
            RecyclerView recyclerView3 = finderFeedSearchUI.L;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            recyclerView3.postDelayed(new n1(finderFeedSearchUI, itemAnimator), zVar.f7810d);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "defaultItemAnimator.removeDuration =" + zVar.f7810d, null);
            c52.q qVar = c52.q.f19659a;
            AppCompatActivity context = finderFeedSearchUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            c52.q.e(qVar, context, baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getObjectNonceId(), false, 8, null);
        }
    }
}
