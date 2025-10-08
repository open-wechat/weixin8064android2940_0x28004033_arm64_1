package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class hj implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uj f111990d;

    public hj(uj ujVar) {
        this.f111990d = ujVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "onAnimationCancel", null);
        ei0.v0 v0VarY0 = this.f111990d.f113319b.Y0();
        if (v0VarY0 != null) {
            v0VarY0.B0();
        }
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "onAnimationStart", null);
        this.f111990d.f113318a.setVisibility(0);
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "onAnimationEnd", null);
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "onAnimationRepeat", null);
    }
}
