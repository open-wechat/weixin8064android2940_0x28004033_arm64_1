package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderCountDownTextView;
import wq4.bj2;

/* loaded from: classes2.dex */
public final class tb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f98895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f98897f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ bj2 f98898g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderCountDownTextView f98899h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(int i16, BaseFinderFeed baseFinderFeed, od odVar, bj2 bj2Var, FinderCountDownTextView finderCountDownTextView) {
        super(0);
        this.f98895d = i16;
        this.f98896e = baseFinderFeed;
        this.f98897f = odVar;
        this.f98898g = bj2Var;
        this.f98899h = finderCountDownTextView;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f98895d;
        BaseFinderFeed baseFinderFeed = this.f98896e;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "startUnlock ".concat(ah0.v.t(baseFinderFeed.getItemId())), null);
            ((d42.g) this.f98897f.f98484f).r0(this.f98898g, baseFinderFeed.getItemId());
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "countDownFinish " + baseFinderFeed.getItemId(), null);
        baseFinderFeed.l1(true);
        FinderCountDownTextView finderCountDownTextView = this.f98899h;
        if (finderCountDownTextView != null) {
            finderCountDownTextView.setCountDownFinishCallback(null);
        }
        return oh5.f0.f319900a;
    }
}
