package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class pp implements xm2.p9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f127440d;

    public pp(FinderImmersiveVideoUIC finderImmersiveVideoUIC) {
        this.f127440d = finderImmersiveVideoUIC;
    }

    @Override // xm2.p9
    public void onVideoPause() {
    }

    @Override // xm2.p9
    public void onVideoPlay() {
    }

    @Override // xm2.p9
    public void x2(long j16, long j17) {
        if (j17 > 0) {
            this.f127440d.B3().f429298j.setProgress(fi5.d.b((j16 * 1000.0f) / j17));
        }
    }
}
