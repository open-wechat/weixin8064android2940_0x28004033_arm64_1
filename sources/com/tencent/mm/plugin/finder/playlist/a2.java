package com.tencent.mm.plugin.finder.playlist;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class a2 extends BaseFinderFeed {

    /* renamed from: d */
    public boolean f115352d;

    /* renamed from: e */
    public long f115353e;

    /* renamed from: f */
    public long f115354f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(FinderItem feedObject) {
        super(feedObject);
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return a2.class.getName().hashCode();
    }
}
