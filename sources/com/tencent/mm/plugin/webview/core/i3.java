package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class i3 implements w0 {

    /* renamed from: d */
    public final /* synthetic */ j3 f171823d;

    public i3(j3 j3Var) {
        this.f171823d = j3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        j3 j3Var = this.f171823d;
        j3Var.f171833f = null;
        if (j3Var.f171831d) {
            k3 k3Var = k3.f171845a;
            Class cls = j3Var.f171832e;
            if (k3Var.b(cls).size() < k3.f171847c) {
                k3Var.b(cls).add(j3Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIConnectionPool", "detach with reuse service", null);
                return;
            }
        }
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unbindService(j3Var);
        } catch (IllegalArgumentException unused) {
        }
        k3 k3Var2 = k3.f171845a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIConnectionPool", "detach unbind service", null);
    }
}
