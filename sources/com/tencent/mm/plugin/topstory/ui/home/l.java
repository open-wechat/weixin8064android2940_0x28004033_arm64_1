package com.tencent.mm.plugin.topstory.ui.home;

import android.content.Intent;

/* loaded from: classes9.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f165048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f165049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f165050f;

    public l(j jVar, String str, Intent intent) {
        this.f165050f = jVar;
        this.f165048d = str;
        this.f165049e = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f165048d;
        j jVar = this.f165050f;
        jVar.Q = j.a(jVar, str);
        oq4.l.n(jVar.f165004d, "webview", ".ui.tools.WebViewUI", this.f165049e, 16);
    }
}
