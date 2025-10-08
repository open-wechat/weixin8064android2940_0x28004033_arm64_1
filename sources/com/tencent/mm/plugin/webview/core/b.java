package com.tencent.mm.plugin.webview.core;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class b implements x0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f171731a;

    public b(WeakReference weakController) {
        kotlin.jvm.internal.o.g(weakController, "weakController");
        this.f171731a = weakController;
    }

    @Override // com.tencent.mm.plugin.webview.core.x0
    public void a(w0 conn) {
        kotlin.jvm.internal.o.g(conn, "conn");
        q0 q0Var = (q0) this.f171731a.get();
        if (q0Var == null) {
            return;
        }
        if (q0Var.v0()) {
            com.tencent.mm.sdk.platformtools.m2.j(q0Var.U(), "WebView-Trace onConnected when destroyCalled", null);
            return;
        }
        sj4.n.f356857a.b(sj4.a.f356808m, q0Var.f171892g);
        q0Var.E0 = conn;
        com.tencent.mm.plugin.webview.stub.v0 v0Var = ((i3) conn).f171823d.f171834g;
        kotlin.jvm.internal.o.d(v0Var);
        q0Var.A = v0Var;
        q0Var.g0().f247435m = q0Var.e0();
        com.tencent.mm.plugin.webview.stub.v0 v0VarE0 = q0Var.e0();
        c3 c3Var = (c3) q0Var;
        com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "onServiceConnected, invoker == null ? %b", Boolean.FALSE);
        try {
            v0VarE0.Re(c3Var.j1(), c3Var.j1().e());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "addCallback fail, ex = %s", e16.getMessage());
        }
        com.tencent.mm.sdk.platformtools.m2.j(q0Var.U(), "WebView-Trace tryBindService#" + q0Var.V() + " checkStatus CONTROLLER_INVOKER_READY", null);
        vk4.l0 l0Var = q0Var.f171898j;
        if (l0Var != null) {
            l0Var.f384054i = System.currentTimeMillis();
        }
        if (q0Var.C0.contains(kotlin.jvm.internal.i0.a(BaseWebViewController$Bind.class).g())) {
            q0Var.C0();
        } else {
            q0Var.J(q0Var.f171891f0);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.x0
    public boolean b() {
        boolean z16;
        boolean z17;
        q0 q0Var = (q0) this.f171731a.get();
        if (q0Var == null) {
            return false;
        }
        c3 c3Var = (c3) q0Var;
        com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "edw onServiceDisconnected", null);
        Iterator it = c3Var.W.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (((g3) it.next()).u()) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            z17 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "maybe mm process crash, try rebind service", null);
            z17 = true;
        }
        return z17;
    }
}
