package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class mh0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ oh0 f107444d;

    public mh0(oh0 oh0Var) {
        this.f107444d = oh0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        l92.c cVar = (l92.c) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorPreviewPlugin", "micCoverDataChangeEvent: " + cVar.f296817a, null);
        ah0.v.V(new lh0(this.f107444d, cVar));
    }
}
