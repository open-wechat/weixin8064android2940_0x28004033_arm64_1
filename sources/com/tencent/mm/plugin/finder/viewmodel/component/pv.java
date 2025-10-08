package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class pv implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostRemindUIC f127447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f127448e;

    public pv(FinderPostRemindUIC finderPostRemindUIC, RecyclerView recyclerView) {
        this.f127447d = finderPostRemindUIC;
        this.f127448e = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderPostRemindUIC.B3(this.f127447d, this.f127448e, vi2.u.f382391d);
    }
}
