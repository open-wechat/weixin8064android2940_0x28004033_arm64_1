package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/SingleFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class SingleFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f121174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleFeedLoader(Activity activity) {
        super(null, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f121174d = activity;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new cl();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public void onDeleteFeed(long j16, long j17) {
        super.onDeleteFeed(j16, j17);
        this.f121174d.finish();
    }
}
