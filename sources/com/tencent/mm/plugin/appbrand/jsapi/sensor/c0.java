package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public class c0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public int f78088d = 0;

    /* renamed from: e */
    public final /* synthetic */ ViewTreeObserver f78089e;

    /* renamed from: f */
    public final /* synthetic */ d0 f78090f;

    public c0(b0 b0Var, ViewTreeObserver viewTreeObserver, d0 d0Var) {
        this.f78089e = viewTreeObserver;
        this.f78090f = d0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i16 = this.f78088d + 1;
        this.f78088d = i16;
        if (i16 < 2) {
            return;
        }
        ViewTreeObserver viewTreeObserver = this.f78089e;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        d0 d0Var = this.f78090f;
        if (d0Var.f78092d.getAndSet(true)) {
            return;
        }
        b0 b0Var = d0Var.f78094f;
        String str = b0Var.f78080b;
        b0Var.c(d0Var.f78093e);
    }
}
