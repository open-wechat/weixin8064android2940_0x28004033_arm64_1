package com.tencent.mm.plugin.webview.core;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes6.dex */
public final class j3 implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f171831d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f171832e;

    /* renamed from: f, reason: collision with root package name */
    public x0 f171833f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.webview.stub.v0 f171834g;

    public j3(boolean z16, Class stubService) {
        kotlin.jvm.internal.o.g(stubService, "stubService");
        this.f171831d = z16;
        this.f171832e = stubService;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        x0 x0Var;
        k3 k3Var = k3.f171845a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIConnectionPool", "connected:" + componentName, null);
        com.tencent.mm.plugin.webview.stub.v0 v0VarC = com.tencent.mm.plugin.webview.stub.t0.c(iBinder);
        this.f171834g = v0VarC;
        if (v0VarC == null || (x0Var = this.f171833f) == null) {
            return;
        }
        x0Var.a(new i3(this));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        k3 k3Var = k3.f171845a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIConnectionPool", "disconnected:" + componentName, null);
        this.f171834g = null;
        x0 x0Var = this.f171833f;
        Class cls = this.f171832e;
        if (x0Var != null && x0Var.b()) {
            k3.f171845a.a(this.f171831d, cls, x0Var);
        }
        this.f171833f = null;
        k3.f171845a.b(cls).remove(this);
    }
}
