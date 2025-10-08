package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes2.dex */
public final class mc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f127101d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc(xc xcVar) {
        super(1);
        this.f127101d = xcVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BaseFinderFeed it = (BaseFinderFeed) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderObject feedObject = it.getFeedObject().getFeedObject();
        ConcurrentSkipListSet concurrentSkipListSet = xc.f128284x;
        return this.f127101d.N3(feedObject);
    }
}
