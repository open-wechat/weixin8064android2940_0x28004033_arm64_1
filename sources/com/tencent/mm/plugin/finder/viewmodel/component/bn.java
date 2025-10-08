package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class bn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pn f125880d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLinearLayoutManager f125881e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f125882f;

    public bn(pn pnVar, FinderLinearLayoutManager finderLinearLayoutManager, RecyclerView recyclerView) {
        this.f125880d = pnVar;
        this.f125881e = finderLinearLayoutManager;
        this.f125882f = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long longExtra = this.f125880d.getContext().getIntent().getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", 0L);
        if (longExtra > 0) {
            ah0.v.T(0L, new an(this.f125881e, this.f125882f, longExtra));
        }
    }
}
