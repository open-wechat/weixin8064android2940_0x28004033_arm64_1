package com.tencent.mm.feature.performance.adpf;

/* loaded from: classes10.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final f f63470d = new f();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "onRestored: cpuLoadHigh", null);
        IAdpfState.Companion.d(IAdpfState.STATE_CPU_LOAD_HIGH).turnOffSync();
    }
}
