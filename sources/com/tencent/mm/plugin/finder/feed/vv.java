package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class vv implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f105074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105075e;

    public vv(yx yxVar, BaseFinderFeed baseFinderFeed) {
        this.f105074d = yxVar;
        this.f105075e = baseFinderFeed;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        yx yxVar = this.f105074d;
        yxVar.getClass();
        BaseFinderFeed baseFinderFeed = this.f105075e;
        if (!baseFinderFeed.C0()) {
            MMActivity mMActivity = yxVar.f105314g;
            g4Var.j(99, mMActivity.getString(R.string.gyz), R.raw.finder_feed_dislike_new, mMActivity.getResources().getColor(R.color.UN_BW_0_Alpha_0_8), false);
        }
        kotlin.jvm.internal.o.d(g4Var);
        yx.s0(yxVar, baseFinderFeed, g4Var);
    }
}
