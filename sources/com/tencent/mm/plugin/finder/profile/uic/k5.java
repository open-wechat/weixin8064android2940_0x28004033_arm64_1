package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117019d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117019d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileFeedUIC finderProfileFeedUIC = this.f117019d;
        if (!finderProfileFeedUIC.f116525y) {
            boolean zV = finderProfileFeedUIC.getRlLayout().getCValues().f236637v ^ true ? finderProfileFeedUIC.getRlLayout().v() : false;
            return Boolean.valueOf(zV);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileFeedUIC", "disablePreload with directJump", null);
        return Boolean.valueOf(zV);
    }
}
