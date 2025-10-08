package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.loader.FinderProfileLiveUserPageLoader;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ke extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileReplayLiveUIC f117030d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke(FinderProfileReplayLiveUIC finderProfileReplayLiveUIC) {
        super(1);
        this.f117030d = finderProfileReplayLiveUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.protobuf.g gVar;
        Intent it = (Intent) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderProfileReplayLiveUIC finderProfileReplayLiveUIC = this.f117030d;
        FinderProfileLiveUserPageLoader finderProfileLiveUserPageLoaderB3 = finderProfileReplayLiveUIC.B3();
        RecyclerView recyclerView = finderProfileReplayLiveUIC.C3();
        finderProfileLiveUserPageLoaderB3.getClass();
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        finderProfileLiveUserPageLoaderB3.initBackCache(it);
        com.tencent.mm.plugin.finder.feed.model.s9 backCache = finderProfileLiveUserPageLoaderB3.getBackCache();
        if (backCache != null) {
            ArrayList arrayList = backCache.f102466a;
            if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList) && (gVar = backCache.f102467b) != null && finderProfileLiveUserPageLoaderB3.getDataList().size() != arrayList.size()) {
                finderProfileLiveUserPageLoaderB3.getDataList().clear();
                finderProfileLiveUserPageLoaderB3.getDataList().addAll(arrayList);
                finderProfileLiveUserPageLoaderB3.setLastBuffer(gVar);
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
