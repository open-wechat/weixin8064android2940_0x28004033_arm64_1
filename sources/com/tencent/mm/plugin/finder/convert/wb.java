package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderCountDownTextView;

/* loaded from: classes2.dex */
public final class wb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCountDownTextView f99172e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f99173f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(BaseFinderFeed baseFinderFeed, FinderCountDownTextView finderCountDownTextView, od odVar) {
        super(0);
        this.f99171d = baseFinderFeed;
        this.f99172e = finderCountDownTextView;
        this.f99173f = odVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("wait countDownFinish ");
        BaseFinderFeed baseFinderFeed = this.f99171d;
        sb6.append(baseFinderFeed.getItemId());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
        baseFinderFeed.l1(true);
        this.f99172e.setCountDownFinishCallback(null);
        ((e42.e) this.f99173f.f98484f).o0();
        return oh5.f0.f319900a;
    }
}
