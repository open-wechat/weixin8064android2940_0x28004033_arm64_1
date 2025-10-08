package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class bc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ fc f116628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc(fc fcVar) {
        super(1);
        this.f116628d = fcVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        List incrementList = it.getIncrementList();
        int size = incrementList != null ? incrementList.size() : 0;
        fc fcVar = this.f116628d;
        if (size > 0) {
            d6.handleLoadState$default(fcVar, FinderProfileFeedLoader.State.LOADED, null, 2, null);
        } else {
            d6.handleLoadState$default(fcVar, FinderProfileFeedLoader.State.EMPTY, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
