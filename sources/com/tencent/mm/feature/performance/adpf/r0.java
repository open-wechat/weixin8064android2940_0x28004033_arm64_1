package com.tencent.mm.feature.performance.adpf;

import android.app.ActivityManager;

/* loaded from: classes5.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActivityManager.MemoryInfo f63525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63526e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(ActivityManager.MemoryInfo memoryInfo, long j16) {
        super(1);
        this.f63525d = memoryInfo;
        this.f63526e = j16;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdpfFeatureService", "low memory toggled: " + it + ", lowMemory=" + this.f63525d.lowMemory + ", threshold=" + this.f63526e, null);
        return oh5.f0.f319900a;
    }
}
