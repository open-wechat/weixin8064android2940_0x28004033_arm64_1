package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.FinderPostRefFeedCommentEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class BaseFinderFeedLoader$postRefFeedCommentEvent$1$callback$1 extends kotlin.jvm.internal.q implements di5.a {
    final /* synthetic */ FinderPostRefFeedCommentEvent $event;
    final /* synthetic */ BaseFinderFeedLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFinderFeedLoader$postRefFeedCommentEvent$1$callback$1(BaseFinderFeedLoader baseFinderFeedLoader, FinderPostRefFeedCommentEvent finderPostRefFeedCommentEvent) {
        super(0);
        this.this$0 = baseFinderFeedLoader;
        this.$event = finderPostRefFeedCommentEvent;
    }

    @Override // di5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m108invoke();
        return oh5.f0.f319900a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m108invoke() {
        List dataList = this.this$0.getDataList();
        FinderPostRefFeedCommentEvent finderPostRefFeedCommentEvent = this.$event;
        Iterator it = dataList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            sf2.j5 j5Var = (sf2.j5) it.next();
            if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getId() == finderPostRefFeedCommentEvent.f51660g.f214151a) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 != -1) {
            this.this$0.getDispatcher().c(i16, 1, new oh5.l(41, this.$event));
        }
    }
}
