package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class t9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v9 f103209d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(v9 v9Var) {
        super(1);
        this.f103209d = v9Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        DataBuffer<T> dataListJustForAdapter;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            return null;
        }
        v9 v9Var = this.f103209d;
        BaseFeedLoader baseFeedLoader = v9Var.f101244s;
        if (iIntValue >= ((baseFeedLoader == null || (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) == 0) ? 0 : dataListJustForAdapter.size())) {
            return null;
        }
        BaseFeedLoader baseFeedLoader2 = v9Var.f101244s;
        sf2.j5 j5Var = baseFeedLoader2 != null ? (sf2.j5) baseFeedLoader2.get(iIntValue) : null;
        if (j5Var instanceof BaseFinderFeed) {
            return (BaseFinderFeed) j5Var;
        }
        return null;
    }
}
