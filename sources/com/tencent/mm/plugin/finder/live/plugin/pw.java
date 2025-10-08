package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class pw implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yw f107899d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f107900e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f107901f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f107902g;

    public pw(yw ywVar, Bundle bundle, Object obj, long j16) {
        this.f107899d = ywVar;
        this.f107900e = bundle;
        this.f107901f = obj;
        this.f107902g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yw ywVar = this.f107899d;
        if (ywVar.Z0()) {
            com.tencent.mm.sdk.platformtools.m2.j(ywVar.f109176q, "goToFinderProfileImpl delayMs:" + this.f107902g + ",isFinished!", null);
            return;
        }
        qb2.dd ddVarV0 = ywVar.V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).X(this.f107900e, this.f107901f, ywVar.f109178s);
        }
    }
}
