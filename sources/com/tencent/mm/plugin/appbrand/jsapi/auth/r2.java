package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import wq4.hs3;

/* loaded from: classes8.dex */
public final class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e65.b f75242e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w2 f75243f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ hs3 f75244g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f75245h;

    public r2(com.tencent.mm.plugin.appbrand.y yVar, e65.b bVar, w2 w2Var, hs3 hs3Var, int i16) {
        this.f75241d = yVar;
        this.f75242e = bVar;
        this.f75243f = w2Var;
        this.f75244g = hs3Var;
        this.f75245h = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f75241d;
        boolean zIsRunning = yVar.isRunning();
        e65.b bVar = this.f75242e;
        if (!zIsRunning) {
            bVar.a(s.f75259d);
            return;
        }
        int i16 = this.f75245h;
        w2 w2Var = this.f75243f;
        q2 q2Var = new q2(i16, w2Var, bVar, yVar);
        wd1.g2 dialogContainer = yVar.getDialogContainer();
        kotlin.jvm.internal.o.d(dialogContainer);
        Context contextC = w2Var.c(yVar);
        hs3 hs3Var = this.f75244g;
        dialogContainer.b(new wd1.k(contextC, n0.I(hs3Var.f400996f), hs3Var.f400997g, hs3Var.f400998h, q2Var));
    }
}
