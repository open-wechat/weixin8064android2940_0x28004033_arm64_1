package com.tencent.mm.plugin.appbrand.ui;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public class b7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f84343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c7 f84344e;

    public b7(c7 c7Var, di5.a aVar) {
        this.f84344e = c7Var;
        this.f84343d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c7 c7Var = this.f84344e;
        if (c7Var.getParent() instanceof ViewGroup) {
            c7Var.animate().alpha(0.0f).withEndAction(new a7(this, c7Var, (ViewGroup) c7Var.getParent())).withStartAction(new z6(this)).start();
        }
    }
}
