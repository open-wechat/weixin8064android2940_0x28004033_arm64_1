package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class k5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175109d;

    public k5(y0 y0Var) {
        this.f175109d = y0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f175109d;
        ru0.e eVar = y0Var.N;
        if (eVar != null) {
            ((ru0.p) eVar).k(y0Var.P);
        }
        if (y0Var.P == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "already callback", null);
        } else {
            y0Var.P = null;
            y0Var.j5(y0Var.f175433e, "geo_location:fail_timeout", null);
        }
    }
}
