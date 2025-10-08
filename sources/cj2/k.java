package cj2;

import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class k extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderStreamTabPreloadCore f24119a;

    public k(FinderStreamTabPreloadCore finderStreamTabPreloadCore) {
        this.f24119a = finderStreamTabPreloadCore;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m2.j("Finder.StreamTabPreloadCore", "onEnterForeground: ", null);
        ah0.v.V(new i(this.f24119a));
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        m2.j("Finder.StreamTabPreloadCore", "onExitForeground: ", null);
        ah0.v.V(new j(this.f24119a));
    }
}
