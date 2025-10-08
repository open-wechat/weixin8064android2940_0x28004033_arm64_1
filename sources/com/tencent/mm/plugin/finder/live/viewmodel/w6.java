package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes3.dex */
public final class w6 extends com.tencent.mm.network.b1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f111022d;

    public w6(w7 w7Var) {
        this.f111022d = w7Var;
    }

    @Override // com.tencent.mm.network.c1
    public void Nc(boolean z16, float f16, float f17, boolean z17, int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "onUploadAndRttDone rttSuccessful:" + z16 + " rtt:" + f16 + " jitter:" + f17 + " uploadSuccessful:" + z17 + " aveSpeed:" + i16 + " minSpeed:" + i17 + " maxSpeed:" + i18, null);
    }

    @Override // com.tencent.mm.network.c1
    public void R9(boolean z16, float f16, float f17, boolean z17, int i16, int i17, int i18, boolean z18, int i19, int i26, int i27) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "onSpeedTestDone rttSuccessful:" + z16 + " rtt:" + f16 + " jitter:" + f17 + " uploadSuccessful:" + z17 + " aveUpSpeed:" + i16 + " minUpSpeed:" + i17 + " maxUpSpeed:" + i18 + " downloadSuccessful:" + z18 + " aveDownSpeed:" + i19 + " minDownSpeed:" + i26 + " maxDownSpeed:" + i27, null);
        ah0.v.V(new v6(z17, this.f111022d, i16));
    }
}
