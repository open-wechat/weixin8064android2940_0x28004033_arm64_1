package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g32.s2 f100224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100225e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(g32.s2 s2Var, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f100224d = s2Var;
        this.f100225e = baseFinderFeed;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("requestRedDotId = ");
        g32.s2 s2Var = this.f100224d;
        sb6.append(ah0.v.t(s2Var.d().getLong(12)));
        sb6.append(", respFeedId=");
        sb6.append(ah0.v.t(this.f100225e.getFeedObject().getFeedObject().getId()));
        sb6.append(", tabType = ");
        sb6.append(s2Var.d().getInteger(11));
        sb6.append(", requestRedDotTipsId = ");
        sb6.append(s2Var.d().f235666e);
        return sb6.toString();
    }
}
