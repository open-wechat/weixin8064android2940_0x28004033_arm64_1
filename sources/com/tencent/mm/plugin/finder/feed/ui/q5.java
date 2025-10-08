package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class q5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHorizontalVideoHalfFeedUI f104648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f104649e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f104650f;

    public q5(FinderHorizontalVideoHalfFeedUI finderHorizontalVideoHalfFeedUI, FinderLinearLayoutManager finderLinearLayoutManager, RecyclerView recyclerView) {
        this.f104648d = finderHorizontalVideoHalfFeedUI;
        this.f104649e = finderLinearLayoutManager;
        this.f104650f = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long longExtra = this.f104648d.getContext().getIntent().getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", 0L);
        if (longExtra > 0) {
            ah0.v.T(0L, new p5(this.f104649e, this.f104650f, longExtra));
        }
    }
}
