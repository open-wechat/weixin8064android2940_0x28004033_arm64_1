package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class r4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117273d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117273d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f117273d.getIntent().getIntExtra("finder_from_feed_comment_scene", -1));
    }
}
