package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;

/* loaded from: classes2.dex */
public final class n3 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFriendLikeTimelineUI f104554a;

    public n3(FinderFriendLikeTimelineUI finderFriendLikeTimelineUI) {
        this.f104554a = finderFriendLikeTimelineUI;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22010, this.f104554a.f103438y, 1);
    }
}
