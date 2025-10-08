package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class lp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107364d;

    public lp(nr nrVar) {
        this.f107364d = nrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_IS_ENTERING_COMMENT", false);
        this.f107364d.f107612p.statusChange(aj0.b.X, bundle);
    }
}
