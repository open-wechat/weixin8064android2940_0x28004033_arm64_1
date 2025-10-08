package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class d6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.m f177011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f177012e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f177013f;

    public d6(gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f177011d = mVar;
        this.f177012e = vVar;
        this.f177013f = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        gj4.m mVar = this.f177011d;
        if (mVar == null || (vVar = this.f177012e) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f177013f, "download_removed");
    }
}
