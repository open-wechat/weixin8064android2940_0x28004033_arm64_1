package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.profile.FinderProfileAllFragment;

/* loaded from: classes2.dex */
public final class ng extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117175d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f117175d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f117175d;
        if (!finderProfileTabUIC.m4(1)) {
            finderProfileTabUIC.w4(1, new FinderProfileAllFragment());
        }
        return oh5.f0.f319900a;
    }
}
