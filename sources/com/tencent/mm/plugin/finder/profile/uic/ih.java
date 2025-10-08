package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.profile.FinderProfileFeedFragment;

/* loaded from: classes2.dex */
public final class ih extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116937d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f116937d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f116937d;
        if (!finderProfileTabUIC.m4(2)) {
            finderProfileTabUIC.w4(2, new FinderProfileFeedFragment());
        }
        return oh5.f0.f319900a;
    }
}
