package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class f8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h8 f100848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(h8 h8Var) {
        super(1);
        this.f100848d = h8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        DataBuffer<T> dataListJustForAdapter;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            return null;
        }
        h8 h8Var = this.f100848d;
        BaseFeedLoader baseFeedLoader = h8Var.f101244s;
        if (iIntValue >= ((baseFeedLoader == null || (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) == 0) ? 0 : dataListJustForAdapter.size())) {
            return null;
        }
        BaseFeedLoader baseFeedLoader2 = h8Var.f101244s;
        sf2.j5 j5Var = baseFeedLoader2 != null ? (sf2.j5) baseFeedLoader2.get(iIntValue) : null;
        if (j5Var instanceof BaseFinderFeed) {
            return (BaseFinderFeed) j5Var;
        }
        return null;
    }
}
