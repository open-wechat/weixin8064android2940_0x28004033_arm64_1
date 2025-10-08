package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;

/* loaded from: classes2.dex */
public final class cu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju f100650d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu(ju juVar) {
        super(0);
        this.f100650d = juVar;
    }

    @Override // di5.a
    public Object invoke() {
        ju juVar = this.f100650d;
        int size = juVar.f101280q.getSize();
        int iX = ((ou) juVar.c()).e().X();
        FinderTimelineFeedLoader finderTimelineFeedLoader = juVar.f101280q;
        finderTimelineFeedLoader.getDataListJustForAdapter().clear();
        ((ou) juVar.c()).f().onItemRangeRemoved(iX, size);
        finderTimelineFeedLoader.getDataListJustForAdapter().addAll(juVar.f101272f.A3(4).f366220c);
        ((ou) juVar.c()).f().onItemRangeInserted(iX, juVar.f101271e.getSize());
        return oh5.f0.f319900a;
    }
}
