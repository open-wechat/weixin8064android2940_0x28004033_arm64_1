package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117395d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC) {
        super(0);
        this.f117395d = finderProfileAllLayoutUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f117395d.getIntent().getLongExtra("finder_from_feed_id", 0L));
    }
}
