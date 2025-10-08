package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.MemberStatusEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.AbstractCollection;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class BaseFinderFeedLoader$memberStatusListener$1$callback$1$1 extends kotlin.jvm.internal.q implements di5.a {
    final /* synthetic */ MemberStatusEvent $event;
    final /* synthetic */ BaseFinderFeedLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFinderFeedLoader$memberStatusListener$1$callback$1$1(BaseFinderFeedLoader baseFinderFeedLoader, MemberStatusEvent memberStatusEvent) {
        super(0);
        this.this$0 = baseFinderFeedLoader;
        this.$event = memberStatusEvent;
    }

    @Override // di5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m106invoke();
        return oh5.f0.f319900a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m106invoke() {
        AbstractCollection dataList = this.this$0.getDataList();
        MemberStatusEvent memberStatusEvent = this.$event;
        BaseFinderFeedLoader baseFinderFeedLoader = this.this$0;
        int i16 = 0;
        for (Object obj : dataList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) obj;
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (baseFinderFeed.getFeedObject().isMemberFeed()) {
                    b32.s1 contact = baseFinderFeed.getContact();
                    if (kotlin.jvm.internal.o.b(contact != null ? contact.O0() : null, memberStatusEvent.f51841g.f214101b)) {
                        baseFinderFeedLoader.getDispatcher().c(i16, 1, new oh5.l(39, 1));
                    }
                }
            }
            i16 = i17;
        }
    }
}
