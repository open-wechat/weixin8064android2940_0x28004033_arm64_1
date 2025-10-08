package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class bp extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gp f100537d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp(gp gpVar) {
        super(1);
        this.f100537d = gpVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            return null;
        }
        gp gpVar = this.f100537d;
        if (iIntValue >= gpVar.n().getDataListJustForAdapter().size()) {
            return null;
        }
        FinderProfileFeedLoader finderProfileFeedLoaderN = gpVar.n();
        sf2.j5 j5Var = finderProfileFeedLoaderN != null ? (sf2.j5) finderProfileFeedLoaderN.get(iIntValue) : null;
        if (j5Var instanceof BaseFinderFeed) {
            return (BaseFinderFeed) j5Var;
        }
        return null;
    }
}
