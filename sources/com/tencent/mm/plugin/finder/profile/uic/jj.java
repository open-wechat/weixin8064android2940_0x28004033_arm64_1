package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class jj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTingAudioWithCollectionUIC f117010d;

    public jj(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC) {
        this.f117010d = finderProfileTingAudioWithCollectionUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC = this.f117010d;
        AppCompatActivity activity = finderProfileTingAudioWithCollectionUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((FinderProfileTabUIC) d05.z.f207384a.a(activity).a(FinderProfileTabUIC.class)).p4();
        rg0.j1.d().a(8460, new ij(finderProfileTingAudioWithCollectionUIC));
    }
}
