package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class BaseFinderFeedLoader$onPostStart$1$1$1 extends kotlin.jvm.internal.q implements di5.a {
    final /* synthetic */ BaseFinderFeed $feed;
    final /* synthetic */ BaseFinderFeedLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFinderFeedLoader$onPostStart$1$1$1(BaseFinderFeedLoader baseFinderFeedLoader, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.this$0 = baseFinderFeedLoader;
        this.$feed = baseFinderFeed;
    }

    @Override // di5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m107invoke();
        return oh5.f0.f319900a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m107invoke() {
        this.this$0.getDataList().add(1, this.$feed);
        this.this$0.getDispatcher().d(1, 1);
    }
}
