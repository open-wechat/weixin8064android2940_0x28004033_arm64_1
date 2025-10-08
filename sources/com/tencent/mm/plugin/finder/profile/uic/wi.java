package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingAudioListLoader;

/* loaded from: classes2.dex */
public final class wi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTingAudioUIC f117453d;

    public wi(FinderProfileTingAudioUIC finderProfileTingAudioUIC) {
        this.f117453d = finderProfileTingAudioUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderProfileTingAudioUIC finderProfileTingAudioUIC = this.f117453d;
        FinderProfileTingAudioListLoader finderProfileTingAudioListLoader = finderProfileTingAudioUIC.f116551o;
        if (finderProfileTingAudioListLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        finderProfileTingAudioListLoader.requestRefresh();
        rg0.j1.d().a(8460, new ui(finderProfileTingAudioUIC));
    }
}
