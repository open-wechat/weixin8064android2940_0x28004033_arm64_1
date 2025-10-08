package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class ed extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ld f116731d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(ld ldVar) {
        super(1);
        this.f116731d = ldVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        List incrementList = it.getIncrementList();
        int size = incrementList != null ? incrementList.size() : 0;
        ld ldVar = this.f116731d;
        if (size > 0) {
            d6.handleLoadState$default(ldVar, FinderProfileFeedLoader.State.LOADED, null, 2, null);
        } else {
            ldVar.handleLoadState(FinderProfileFeedLoader.State.EMPTY, "\u6ca1\u6709\u66f4\u591a\u5546\u54c1");
        }
        return oh5.f0.f319900a;
    }
}
