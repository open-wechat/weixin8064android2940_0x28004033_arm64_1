package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class gg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f116823d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f116823d;
        if (!finderProfileTabUIC.m4(1)) {
            ag agVar = new ag(finderProfileTabUIC, 1);
            agVar.f329204b = 1;
            finderProfileTabUIC.k4(agVar, true);
        }
        return oh5.f0.f319900a;
    }
}
