package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class ce extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ge f104010d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(ge geVar) {
        super(1);
        this.f104010d = geVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        DataBuffer<T> dataListJustForAdapter;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            return null;
        }
        ge geVar = this.f104010d;
        BaseFeedLoader baseFeedLoader = geVar.f101244s;
        if (iIntValue >= ((baseFeedLoader == null || (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) == 0) ? 0 : dataListJustForAdapter.size())) {
            return null;
        }
        BaseFeedLoader baseFeedLoader2 = geVar.f101244s;
        sf2.j5 j5Var = baseFeedLoader2 != null ? (sf2.j5) baseFeedLoader2.get(iIntValue) : null;
        if (j5Var instanceof BaseFinderFeed) {
            return (BaseFinderFeed) j5Var;
        }
        return null;
    }
}
