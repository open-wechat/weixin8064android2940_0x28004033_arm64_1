package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class a4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f174854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f174855e;

    public a4(y0 y0Var, Intent intent) {
        this.f174855e = y0Var;
        this.f174854d = intent;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        oq4.l.k(this.f174855e.f175432d, "scanner", ".ui.BaseScanUI", this.f174854d, false);
    }
}
