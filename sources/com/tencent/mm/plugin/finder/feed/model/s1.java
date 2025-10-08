package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ BaseFinderFeed f102450d;

    /* renamed from: e */
    public final /* synthetic */ y1 f102451e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(BaseFinderFeed baseFinderFeed, y1 y1Var) {
        super(1);
        this.f102450d = baseFinderFeed;
        this.f102451e = y1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject finderObject = (FinderObject) obj;
        long id6 = finderObject.getId();
        BaseFinderFeed baseFinderFeed = this.f102450d;
        boolean z16 = id6 == baseFinderFeed.getItemId();
        if (z16) {
            this.f102451e.b(baseFinderFeed, finderObject);
        }
        return Boolean.valueOf(z16);
    }
}
