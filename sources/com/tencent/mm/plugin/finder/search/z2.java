package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f118551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(List list) {
        super(1);
        this.f118551d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BaseFinderFeed it = (BaseFinderFeed) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f118551d.add(it);
        return oh5.f0.f319900a;
    }
}
