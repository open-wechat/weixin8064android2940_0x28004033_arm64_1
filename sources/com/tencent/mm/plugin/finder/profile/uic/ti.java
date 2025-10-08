package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class ti extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTingAudioUIC f117364d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti(FinderProfileTingAudioUIC finderProfileTingAudioUIC) {
        super(0);
        this.f117364d = finderProfileTingAudioUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTingAudioUIC finderProfileTingAudioUIC = this.f117364d;
        if (!finderProfileTingAudioUIC.getContext().isFinishing()) {
            finderProfileTingAudioUIC.G3();
        }
        return oh5.f0.f319900a;
    }
}
