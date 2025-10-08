package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONException;

/* loaded from: classes3.dex */
public final class oa0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f107709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f107710e;

    public oa0(za0 za0Var, long j16) {
        this.f107709d = za0Var;
        this.f107710e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        za0 za0Var = this.f107709d;
        if (!za0Var.Z0()) {
            za0Var.z1();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "goToFinderProfileImpl delayMs:" + this.f107710e + ",isFinished!", null);
    }
}
