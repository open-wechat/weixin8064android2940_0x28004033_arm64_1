package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class u9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v9 f103301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(v9 v9Var) {
        super(2);
        this.f103301d = v9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        BaseFeedLoader baseFeedLoader;
        List dataListJustForAdapter;
        DataBuffer<T> dataListJustForAdapter2;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue >= 0) {
            v9 v9Var = this.f103301d;
            BaseFeedLoader baseFeedLoader2 = v9Var.f101244s;
            if (iIntValue2 < ((baseFeedLoader2 == null || (dataListJustForAdapter2 = baseFeedLoader2.getDataListJustForAdapter()) == 0) ? 0 : dataListJustForAdapter2.size()) && (baseFeedLoader = v9Var.f101244s) != null && (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) != null) {
                return new LinkedList(ph5.n0.A0(dataListJustForAdapter, new ji5.k(iIntValue, iIntValue2)));
            }
        }
        return null;
    }
}
