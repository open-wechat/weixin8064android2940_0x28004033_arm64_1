package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class kg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pg f126897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f126898e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f126899f;

    public kg(pg pgVar, FinderLinearLayoutManager finderLinearLayoutManager, RecyclerView recyclerView) {
        this.f126897d = pgVar;
        this.f126898e = finderLinearLayoutManager;
        this.f126899f = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long longExtra = this.f126897d.getIntent().getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", 0L);
        if (longExtra > 0) {
            ah0.v.T(0L, new jg(this.f126898e, this.f126899f, longExtra));
        }
    }
}
