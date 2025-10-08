package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class tk implements s65.v1 {

    /* renamed from: d */
    public final /* synthetic */ ll f108431d;

    public tk(ll llVar) {
        this.f108431d = llVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "onAnimationCancel", null);
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "onAnimationStart", null);
        this.f108431d.f107352p.setVisibility(0);
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "onAnimationEnd", null);
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "onAnimationRepeat", null);
    }
}
