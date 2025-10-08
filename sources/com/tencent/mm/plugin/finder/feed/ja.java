package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class ja extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.c f101187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(c75.c cVar) {
        super(1);
        this.f101187d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BaseFinderFeed it = (BaseFinderFeed) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f101187d.getItemId() == it.getItemId());
    }
}
