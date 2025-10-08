package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class u5 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117377a;

    public u5(FinderProfileFeedUIC finderProfileFeedUIC) {
        this.f117377a = finderProfileFeedUIC;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        this.f117377a.getActionCallback().b();
    }
}
