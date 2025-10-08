package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class sa0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f108244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f108245e;

    public sa0(za0 za0Var, boolean z16) {
        this.f108244d = za0Var;
        this.f108245e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "[showOrDismissAnimView] call true", null);
        za0.G1(this.f108244d, this.f108245e, true);
    }
}
