package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.m f176979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f176980e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f176981f;

    public c6(gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f176979d = mVar;
        this.f176980e = vVar;
        this.f176981f = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        gj4.m mVar = this.f176979d;
        if (mVar == null || (vVar = this.f176980e) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f176981f, "download_fail");
    }
}
