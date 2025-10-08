package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class uj implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f104976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f104977e;

    public uj(zk zkVar, BaseFinderFeed baseFinderFeed) {
        this.f104976d = zkVar;
        this.f104977e = baseFinderFeed;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        kotlin.jvm.internal.o.d(g4Var);
        zk zkVar = this.f104976d;
        zkVar.getClass();
        BaseFinderFeed feed = this.f104977e;
        kotlin.jvm.internal.o.g(feed, "feed");
        if (j42.w.i(feed)) {
            return;
        }
        MMActivity mMActivity = zkVar.f105435d;
        g4Var.j(99, mMActivity.getString(R.string.gyz), R.raw.finder_feed_dislike_new, mMActivity.getResources().getColor(R.color.UN_BW_0_Alpha_0_8), false);
    }
}
