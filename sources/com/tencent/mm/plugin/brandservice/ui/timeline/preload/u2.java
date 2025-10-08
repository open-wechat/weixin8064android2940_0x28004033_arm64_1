package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.HashMap;

/* loaded from: classes6.dex */
public final class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f89074d;

    public u2(long j16) {
        this.f89074d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = x2.f89098b;
        long j16 = this.f89074d;
        if (map.containsKey(Long.valueOf(j16))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherCallbackManager", "clearData session: %d", Long.valueOf(j16));
            x2.b(x2.f89097a, this.f89074d, true, 0L, 4, null);
        }
    }
}
