package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class ty implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ cz f108472d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f108473e;

    /* renamed from: f */
    public final /* synthetic */ Object f108474f;

    /* renamed from: g */
    public final /* synthetic */ long f108475g;

    public ty(cz czVar, Bundle bundle, Object obj, long j16) {
        this.f108472d = czVar;
        this.f108473e = bundle;
        this.f108474f = obj;
        this.f108475g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cz czVar = this.f108472d;
        if (!czVar.Z0()) {
            qb2.dd ddVarV0 = czVar.V0();
            if (ddVarV0 != null) {
                ((qb2.e4) ddVarV0).X(this.f108473e, this.f108474f, "PORTRAIT_ACTION_KEY_FINDER_USERNAME");
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(czVar.f106287q, "goToFinderProfileImpl delayMs:" + this.f108475g + ",isFinished!", null);
    }
}
