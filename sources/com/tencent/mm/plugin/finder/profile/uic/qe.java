package com.tencent.mm.plugin.finder.profile.uic;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class qe extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileReplayLiveUIC f117258d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(FinderProfileReplayLiveUIC finderProfileReplayLiveUIC) {
        super(0);
        this.f117258d = finderProfileReplayLiveUIC;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView = this.f117258d.getRlLayout().getRecyclerView();
        kotlin.jvm.internal.o.d(recyclerView);
        return recyclerView;
    }
}
