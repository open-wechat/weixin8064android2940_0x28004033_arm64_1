package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class jg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g32.n6 f117005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IResponse f117006f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg(FinderProfileTabUIC finderProfileTabUIC, g32.n6 n6Var, IResponse iResponse) {
        super(0);
        this.f117004d = finderProfileTabUIC;
        this.f117005e = n6Var;
        this.f117006f = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f117004d;
        if (!finderProfileTabUIC.m4(7)) {
            finderProfileTabUIC.w4(7, new FinderProfileTingAudioFragment(this.f117005e, this.f117006f));
        }
        return oh5.f0.f319900a;
    }
}
