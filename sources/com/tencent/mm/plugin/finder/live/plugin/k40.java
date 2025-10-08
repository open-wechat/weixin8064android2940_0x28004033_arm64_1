package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class k40 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f107128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f107129e;

    public k40(v40 v40Var, Bundle bundle) {
        this.f107128d = v40Var;
        this.f107129e = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ul0 ul0Var = this.f107128d.f108632u;
        if (ul0Var != null) {
            ul0Var.p0(this.f107129e, 0L);
        }
    }
}
