package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ec extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f126225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f126226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec(xc xcVar, LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f126225d = xcVar;
        this.f126226e = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ec(this.f126225d, this.f126226e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ec) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        BaseFeedLoader baseFeedLoader = this.f126225d.f128290g;
        LinkedList linkedList = this.f126226e;
        if (baseFeedLoader == null) {
            return linkedList;
        }
        linkedList.addAll(baseFeedLoader.getListOfType(sf2.j5.class));
        return linkedList;
    }
}
