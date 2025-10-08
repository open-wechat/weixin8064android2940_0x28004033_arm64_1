package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.FeedStickyEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tencent/mm/autogen/events/FeedStickyEvent;", "event", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/autogen/events/FeedStickyEvent;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileFeedLoader$handleStickyEvent$1 extends kotlin.jvm.internal.q implements di5.l {
    public static final FinderProfileFeedLoader$handleStickyEvent$1 INSTANCE = new FinderProfileFeedLoader$handleStickyEvent$1();

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader$handleStickyEvent$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements di5.a {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m112invoke() {
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m112invoke();
            return oh5.f0.f319900a;
        }
    }

    public FinderProfileFeedLoader$handleStickyEvent$1() {
        super(1);
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((FeedStickyEvent) obj);
        return oh5.f0.f319900a;
    }

    public final void invoke(FeedStickyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        ah0.v.V(AnonymousClass1.INSTANCE);
    }
}
