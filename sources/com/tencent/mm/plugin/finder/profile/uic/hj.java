package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class hj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTingAudioWithCollectionUIC f116878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC) {
        super(0);
        this.f116878d = finderProfileTingAudioWithCollectionUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC = this.f116878d;
        if (!finderProfileTingAudioWithCollectionUIC.getContext().isFinishing()) {
            finderProfileTingAudioWithCollectionUIC.G3();
        }
        return oh5.f0.f319900a;
    }
}
