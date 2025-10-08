package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class j2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f75133d;

    /* renamed from: e */
    public final /* synthetic */ JsApiLogin$LoginTask f75134e;

    public j2(JsApiLogin$LoginTask jsApiLogin$LoginTask, LinkedList linkedList) {
        this.f75134e = jsApiLogin$LoginTask;
        this.f75133d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        i2 i2Var = new i2(this);
        JsApiLogin$LoginTask jsApiLogin$LoginTask = this.f75134e;
        jsApiLogin$LoginTask.f74894g.getDialogContainer().b(new wd1.k(jsApiLogin$LoginTask.f74893f.H(jsApiLogin$LoginTask.f74894g), n0.I(this.f75133d), jsApiLogin$LoginTask.f74907w, jsApiLogin$LoginTask.f74908x, i2Var));
    }
}
