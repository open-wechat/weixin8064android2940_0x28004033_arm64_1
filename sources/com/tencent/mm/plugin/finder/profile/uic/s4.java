package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117313d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117313d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f117313d.getIntent().getLongExtra("finder_read_feed_id", -1L));
    }
}
