package com.tencent.luggage.sdk.jsapi.component.service;

/* loaded from: classes8.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f28898d;

    public b0(c0 c0Var) {
        this.f28898d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f28898d;
        c0Var.f28902d.f29066f.f28912a.notifySuspend();
        s0 s0Var = c0Var.f28902d.f29072o;
        if (s0Var != null) {
            nh5.a.e(0, Long.valueOf(s0Var.f29031a));
            s0Var.f29034d.cancelAllRequests(s0Var.f29031a);
        }
    }
}
