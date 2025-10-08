package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117188d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(j45.t.c(this.f117188d.getIntent()));
    }
}
