package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class ne extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderItem f98405a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe f98406b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f98407c;

    public ne(FinderItem finderItem, xe xeVar, Context context) {
        this.f98405a = finderItem;
        this.f98406b = xeVar;
        this.f98407c = context;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        StringBuilder sb6 = new StringBuilder("feedLiveExpose isExposed ");
        sb6.append(z16);
        sb6.append(" feedId: ");
        FinderItem finderItem = this.f98405a;
        sb6.append(finderItem.getId());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", sb6.toString(), null);
        xe xeVar = this.f98406b;
        if (!z16) {
            xeVar.Y.dead();
            return;
        }
        xeVar.Y.alive();
        xeVar.Q1(finderItem, 68, this.f98407c);
        com.tencent.mm.sdk.platformtools.m2.j(xeVar.V, "feedLiveExpose true curScrollFeedId:" + xeVar.X + " exposeFeedId: " + finderItem.getId(), null);
        if (xeVar.X == finderItem.getId()) {
            xe xeVar2 = this.f98406b;
            long j18 = xeVar2.X;
            jp1 liveInfo = finderItem.getFeedObject().getLiveInfo();
            xe.I1(xeVar2, j18, true, liveInfo != null ? Integer.valueOf(liveInfo.getInteger(2)) : null, null, 8, null);
        }
    }
}
