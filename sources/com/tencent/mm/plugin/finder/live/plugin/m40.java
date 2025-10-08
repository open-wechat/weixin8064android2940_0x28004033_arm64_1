package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class m40 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f107402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f107403e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f107404f;

    public m40(v40 v40Var, Bundle bundle, Object obj) {
        this.f107402d = v40Var;
        this.f107403e = bundle;
        this.f107404f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ul0 ul0Var = this.f107402d.f108632u;
        if (ul0Var != null) {
            ul0Var.B(this.f107403e, this.f107404f, 0L);
        }
    }
}
