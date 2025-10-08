package com.tencent.mm.feature.performance.adpf;

/* loaded from: classes10.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final d f63464d = new d();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "onRestored: cpuLoadHighCritical", null);
        IAdpfState.Companion.d(IAdpfState.STATE_CPU_LOAD_HIGH_CRITICAL).turnOffSync();
    }
}
