package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class kc implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveConfettiView f112306d;

    public kc(FinderLiveConfettiView finderLiveConfettiView) {
        this.f112306d = finderLiveConfettiView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        FinderLiveConfettiView finderLiveConfettiView = this.f112306d;
        if (finderLiveConfettiView.f111115m) {
            FinderLiveConfettiView.a(finderLiveConfettiView);
            return true;
        }
        long j16 = finderLiveConfettiView.f111116n;
        if (j16 <= 0) {
            return true;
        }
        finderLiveConfettiView.f111116n = j16 - 1;
        FinderLiveConfettiView.a(finderLiveConfettiView);
        return true;
    }
}
