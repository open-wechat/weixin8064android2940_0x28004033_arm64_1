package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class l40 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f107277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f107278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f107279f;

    public l40(v40 v40Var, Bundle bundle, long j16) {
        this.f107277d = v40Var;
        this.f107278e = bundle;
        this.f107279f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ul0 ul0Var = this.f107277d.f108632u;
        if (ul0Var != null) {
            ul0Var.p0(this.f107278e, this.f107279f);
        }
    }
}
