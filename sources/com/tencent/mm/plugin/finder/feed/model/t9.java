package com.tencent.mm.plugin.finder.feed.model;

import java.util.List;

/* loaded from: classes2.dex */
public final class t9 {

    /* renamed from: a, reason: collision with root package name */
    public final int f102493a;

    /* renamed from: b, reason: collision with root package name */
    public final List f102494b;

    /* renamed from: c, reason: collision with root package name */
    public final String f102495c;

    public t9(int i16, List feedList) {
        kotlin.jvm.internal.o.g(feedList, "feedList");
        this.f102493a = i16;
        this.f102494b = feedList;
        this.f102495c = "Finder.LoaderCacheData";
    }

    public String toString() {
        return "position:" + this.f102493a + ",feed size:" + this.f102494b.size();
    }
}
