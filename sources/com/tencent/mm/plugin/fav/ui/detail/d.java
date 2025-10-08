package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f95113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f95114e;

    public d(o oVar, Intent intent) {
        this.f95114e = oVar;
        this.f95113d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f95114e;
        oq4.l.j(oVar.f95173e, "webview", ".ui.tools.WebViewUI", this.f95113d, null);
        oVar.f95173e.finish();
    }
}
