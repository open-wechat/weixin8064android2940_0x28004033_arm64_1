package com.tencent.mm.plugin.appbrand.utils;

import android.os.Looper;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes8.dex */
public abstract class e1 extends gt4.k {

    /* renamed from: g, reason: collision with root package name */
    public final d1 f85176g;

    /* renamed from: h, reason: collision with root package name */
    public final c1 f85177h;

    /* renamed from: i, reason: collision with root package name */
    public final String f85178i;

    /* renamed from: m, reason: collision with root package name */
    public final Queue f85179m;

    public e1(String str, Looper looper) {
        super(str, looper);
        d1 d1Var = new d1(this, null);
        this.f85176g = d1Var;
        c1 c1Var = new c1(this, null);
        this.f85177h = c1Var;
        this.f85179m = new LinkedList();
        this.f85178i = str;
        b(d1Var);
        b(c1Var);
        m(d1Var);
        n();
    }

    public static void r(e1 e1Var) {
        Object objPoll;
        synchronized (e1Var.f85179m) {
            objPoll = ((LinkedList) e1Var.f85179m).poll();
        }
        if (objPoll != null) {
            e1Var.p(e1Var.f85177h);
            com.tencent.mm.plugin.appbrand.jsapi.auth.j jVar = (com.tencent.mm.plugin.appbrand.jsapi.auth.j) objPoll;
            jVar.toString();
            com.tencent.mm.plugin.appbrand.jsapi.auth.i iVar = (com.tencent.mm.plugin.appbrand.jsapi.auth.i) jVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthJsApiQueue", "about to call AuthInvoke, api[%s]", iVar.f75116e.f255856d);
            boolean zIsRunning = iVar.f75112a.isRunning();
            com.tencent.mm.plugin.appbrand.jsapi.auth.l lVar = iVar.f75114c;
            com.tencent.mm.plugin.appbrand.jsapi.auth.n0 n0Var = iVar.f75113b;
            if (zIsRunning) {
                n0Var.C(iVar.f75115d, new com.tencent.mm.plugin.appbrand.jsapi.auth.a(lVar));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthJsApiQueue", "doAuth but component not running, api = %s", n0Var.k());
                lVar.k(2);
            }
        }
    }

    @Override // gt4.k
    public void g() {
        synchronized (this.f85179m) {
            ((LinkedList) this.f85179m).clear();
        }
    }
}
