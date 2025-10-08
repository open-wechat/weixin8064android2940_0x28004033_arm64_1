package com.tencent.mm.plugin.appbrand.jsapi.picker;

import android.view.View;

/* loaded from: classes14.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ke1.b f77845d;

    public f0(h0 h0Var, ke1.b bVar) {
        this.f77845d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ke1.b bVar = this.f77845d;
        if (bVar.getPicker() == null || !(bVar.getPicker() instanceof View)) {
            return;
        }
        ((View) bVar.getPicker()).requestLayout();
    }
}
