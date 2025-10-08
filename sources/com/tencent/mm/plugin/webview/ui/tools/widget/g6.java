package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class g6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.m f177070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f177071e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f177072f;

    public g6(gj4.m mVar, com.tencent.mm.plugin.webview.permission.v vVar, Bundle bundle) {
        this.f177070d = mVar;
        this.f177071e = vVar;
        this.f177072f = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        gj4.m mVar = this.f177070d;
        if (mVar == null || (vVar = this.f177071e) == null || !vVar.c().f(42)) {
            return;
        }
        mVar.B(this.f177072f, "download_start");
    }
}
