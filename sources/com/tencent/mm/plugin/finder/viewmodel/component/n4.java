package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class n4 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedManageUIC f127160a;

    public n4(FinderAtFeedManageUIC finderAtFeedManageUIC) {
        this.f127160a = finderAtFeedManageUIC;
    }

    @Override // s65.o3
    public void b(int i16) {
        BaseFeedLoader.requestLoadMore$default(this.f127160a.D3(), false, 1, null);
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        FinderAtFeedManageUIC finderAtFeedManageUIC = this.f127160a;
        AppCompatActivity activity = finderAtFeedManageUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c5 c5Var = (c5) d05.z.f207384a.a(activity).a(c5.class);
        List<sf2.j5> list = finderAtFeedManageUIC.D3().f113909o;
        e eVar = c5Var.f125945m;
        if (eVar == null) {
            kotlin.jvm.internal.o.o("stateMachine");
            throw null;
        }
        d dVar = eVar.f126165c;
        if (dVar == d.f126046e || dVar == d.f126047f) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AtFeedSelectStateMachine", "onLoadMore update", null);
            if (list != null) {
                for (sf2.j5 j5Var : list) {
                    BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                    if (baseFinderFeed != null) {
                        eVar.f126166d.put(Long.valueOf(baseFinderFeed.getItemId()), Integer.valueOf(baseFinderFeed.getFeedObject().getMentionListSelected()));
                    }
                }
            }
        }
    }
}
