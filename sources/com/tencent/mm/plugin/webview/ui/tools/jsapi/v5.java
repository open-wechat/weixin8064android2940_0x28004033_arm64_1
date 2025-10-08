package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;

/* loaded from: classes.dex */
public class v5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f175371d;

    public v5(y0 y0Var, Intent intent) {
        this.f175371d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "voip_cs", ".ui.VoipCSMainUI", this.f175371d, null);
    }
}
