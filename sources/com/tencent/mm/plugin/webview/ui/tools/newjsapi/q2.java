package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;

/* loaded from: classes.dex */
public final class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f176335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176336e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176337f;

    public q2(Activity activity, gj4.j jVar, gj4.y2 y2Var) {
        this.f176335d = activity;
        this.f176336e = jVar;
        this.f176337f = y2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ui.y9.M(this.f176335d);
        gj4.g gVar = this.f176336e.f247399d;
        gj4.y2 y2Var = this.f176337f;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
    }
}
