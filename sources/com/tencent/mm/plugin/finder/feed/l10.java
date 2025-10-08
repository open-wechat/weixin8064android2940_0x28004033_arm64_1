package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.List;
import wq4.oz1;

/* loaded from: classes2.dex */
public final class l10 extends sf2.f1 {

    /* renamed from: n, reason: collision with root package name */
    public final List f101388n;

    /* renamed from: o, reason: collision with root package name */
    public final oz1 f101389o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l10(FinderItem feedObject, List relateLiving, oz1 oz1Var) {
        super(feedObject);
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(relateLiving, "relateLiving");
        this.f101388n = relateLiving;
        this.f101389o = oz1Var;
    }

    @Override // com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.c
    public int h() {
        return 2021;
    }
}
