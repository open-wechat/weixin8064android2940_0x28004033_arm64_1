package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.profile.FinderProfileTemplateFragment;

/* loaded from: classes2.dex */
public final class ig extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f116936d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f116936d;
        if (!finderProfileTabUIC.m4(10)) {
            finderProfileTabUIC.w4(10, new FinderProfileTemplateFragment());
        }
        return oh5.f0.f319900a;
    }
}
