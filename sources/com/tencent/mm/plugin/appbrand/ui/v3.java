package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.widget.Toast;

/* loaded from: classes6.dex */
public final class v3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f85035d;

    public v3(AppBrandDebugUI appBrandDebugUI) {
        this.f85035d = appBrandDebugUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Toast.makeText((Context) this.f85035d, (CharSequence) "fail", 0).show();
    }
}
