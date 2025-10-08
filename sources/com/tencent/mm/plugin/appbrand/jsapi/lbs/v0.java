package com.tencent.mm.plugin.appbrand.jsapi.lbs;

/* loaded from: classes8.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w0 f76687d;

    public v0(w0 w0Var) {
        this.f76687d = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w0 w0Var = this.f76687d;
        cb1.w0 w0Var2 = w0Var.f76692d.f76696b;
        if (w0Var2 != null) {
            w0Var2.dismiss();
            w0Var.f76692d.f76696b = null;
        }
        w0Var.f76692d.f76698d = null;
    }
}
