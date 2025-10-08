package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f174876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f174877e;

    public b1(y0 y0Var, Intent intent) {
        this.f174877e = y0Var;
        this.f174876d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        oq4.l.j(this.f174877e.f175432d, "webview", ".ui.tools.WebViewUI", this.f174876d, null);
    }
}
