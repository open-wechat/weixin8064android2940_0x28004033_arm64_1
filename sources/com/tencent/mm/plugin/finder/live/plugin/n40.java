package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class n40 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v40 f107511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f107512e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f107513f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f107514g;

    public n40(v40 v40Var, Bundle bundle, Object obj, long j16) {
        this.f107511d = v40Var;
        this.f107512e = bundle;
        this.f107513f = obj;
        this.f107514g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ul0 ul0Var = this.f107511d.f108632u;
        if (ul0Var != null) {
            ul0Var.B(this.f107512e, this.f107513f, this.f107514g);
        }
    }
}
