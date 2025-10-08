package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f174986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f174987e;

    public f3(y0 y0Var, Intent intent) {
        this.f174987e = y0Var;
        this.f174986d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        oq4.l.j(this.f174987e.f175432d, "webview", ".ui.tools.WebViewUI", this.f174986d, null);
    }
}
