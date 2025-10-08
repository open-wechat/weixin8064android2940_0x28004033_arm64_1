package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.widget.Toast;

/* loaded from: classes6.dex */
public final class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDebugUI f85013d;

    public u3(AppBrandDebugUI appBrandDebugUI) {
        this.f85013d = appBrandDebugUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Toast.makeText((Context) this.f85013d, (CharSequence) oa.b.SUCCESS, 0).show();
    }
}
