package com.tencent.mm.feature.performance.adpf;

/* loaded from: classes10.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final h f63478d = new h();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "onRestored: uiLagging", null);
        IAdpfState.Companion.d(IAdpfState.STATE_UI_LAGGING).turnOffSync();
    }
}
