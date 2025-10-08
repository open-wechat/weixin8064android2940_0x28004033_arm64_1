package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class ye implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f109127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f109128e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f109129f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f109130g;

    public ye(vf vfVar, Bundle bundle, Object obj, long j16) {
        this.f109127d = vfVar;
        this.f109128e = bundle;
        this.f109129f = obj;
        this.f109130g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vf vfVar = this.f109127d;
        if (vfVar.Z0()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "goToFinderProfileImpl delayMs:" + this.f109130g + ",isFinished!", null);
            return;
        }
        qb2.dd ddVarV0 = vfVar.V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).X(this.f109128e, this.f109129f, "PORTRAIT_ACTION_KEY_FINDER_USERNAME");
        }
    }
}
