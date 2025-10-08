package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class e6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.m f177042d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f177043e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f177044f;

    public e6(gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f177042d = mVar;
        this.f177043e = vVar;
        this.f177044f = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        gj4.m mVar = this.f177042d;
        if (mVar == null || (vVar = this.f177043e) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f177044f, "download_pause");
    }
}
