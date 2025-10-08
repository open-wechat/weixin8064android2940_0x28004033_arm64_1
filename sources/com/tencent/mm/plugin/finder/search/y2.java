package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f118544d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(List list) {
        super(1);
        this.f118544d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BaseFinderFeed it = (BaseFinderFeed) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f118544d.add(it);
        return oh5.f0.f319900a;
    }
}
