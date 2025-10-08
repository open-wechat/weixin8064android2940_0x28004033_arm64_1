package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class h3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f177082d;

    /* renamed from: e */
    public final /* synthetic */ o3 f177083e;

    public h3(o3 o3Var, Bundle bundle) {
        this.f177083e = o3Var;
        this.f177082d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        o3 o3Var = this.f177083e;
        t3 t3Var = o3Var.f177313f;
        if (t3Var.f177374g == null || (vVar = t3Var.f177372e) == null || !vVar.c().f(42)) {
            return;
        }
        o3Var.f177313f.f177374g.B(this.f177082d, "download_removed");
    }
}
