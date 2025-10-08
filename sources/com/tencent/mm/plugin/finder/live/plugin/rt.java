package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class rt implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f108163d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f108164e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f108165f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f108166g;

    public rt(bu buVar, Bundle bundle, Object obj, long j16) {
        this.f108163d = buVar;
        this.f108164e = bundle;
        this.f108165f = obj;
        this.f108166g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bu buVar = this.f108163d;
        if (buVar.Z0()) {
            com.tencent.mm.sdk.platformtools.m2.j(buVar.f106153r, "goToFinderProfileImpl delayMs:" + this.f108166g + ",isFinished!", null);
            return;
        }
        qb2.dd ddVarV0 = buVar.V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).X(this.f108164e, this.f108165f, buVar.f106157t);
        }
    }
}
