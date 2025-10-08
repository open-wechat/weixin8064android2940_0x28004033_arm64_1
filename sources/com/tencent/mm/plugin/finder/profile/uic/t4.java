package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117343d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117343d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f117343d.getIntent().getIntExtra("finder_from_feed_type", 0));
    }
}
