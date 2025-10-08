package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f175301d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175302e;

    public t3(y0 y0Var, Intent intent) {
        this.f175302e = y0Var;
        this.f175301d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        oq4.l.j(this.f175302e.f175432d, "webview", ".ui.tools.WebViewUI", this.f175301d, null);
    }
}
