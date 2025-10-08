package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f113992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f113992d = baseFinderFeed;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((cf2.c) obj).getItemId() == this.f113992d.getItemId());
    }
}
