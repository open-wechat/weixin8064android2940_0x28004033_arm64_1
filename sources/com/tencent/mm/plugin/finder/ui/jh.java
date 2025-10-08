package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class jh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f121730e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f121731f;

    public jh(FinderShareFeedRelUI finderShareFeedRelUI, FinderLinearLayoutManager finderLinearLayoutManager, RecyclerView recyclerView) {
        this.f121729d = finderShareFeedRelUI;
        this.f121730e = finderLinearLayoutManager;
        this.f121731f = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121729d;
        long longExtra = finderShareFeedRelUI.getIntent().getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", 0L);
        float floatExtra = finderShareFeedRelUI.getIntent().getFloatExtra("KEY_VIDEO_PLAY_SPEED_RATIO", 1.0f);
        boolean z16 = !finderShareFeedRelUI.getIntent().getBooleanExtra("KEY_VIDEO_IS_PAUSE", false);
        boolean booleanExtra = finderShareFeedRelUI.getIntent().getBooleanExtra("KEY_VIDEO_CLEAR_VIDEO_CACHE", false);
        if (longExtra > 0 || booleanExtra) {
            ah0.v.T(0L, new ih(this.f121730e, this.f121731f, this.f121729d, longExtra, floatExtra, z16));
        }
    }
}
