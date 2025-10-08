package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class kg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117032d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f117032d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f117032d;
        if (!finderProfileTabUIC.m4(7)) {
            boolean z16 = 8 == finderProfileTabUIC.getActivity().getIntent().getIntExtra("key_enter_profile_tab", 0);
            ag agVar = new ag(finderProfileTabUIC, 7);
            agVar.f329204b = 67;
            finderProfileTabUIC.k4(agVar, z16);
        }
        return oh5.f0.f319900a;
    }
}
