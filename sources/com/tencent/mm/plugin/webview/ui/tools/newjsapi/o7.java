package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes.dex */
public final class o7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176289d;

    public o7(gj4.j jVar) {
        this.f176289d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f176289d.f247396a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }
}
