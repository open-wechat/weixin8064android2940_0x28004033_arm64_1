package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes8.dex */
public class s4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f173042d;

    public s4(t4 t4Var, Intent intent) {
        this.f173042d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        m90.h hVar = (m90.h) bv4.n0.c(m90.h.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((l90.e) hVar).getClass();
        qi1.c.a(context, this.f173042d, null, null, false);
    }
}
