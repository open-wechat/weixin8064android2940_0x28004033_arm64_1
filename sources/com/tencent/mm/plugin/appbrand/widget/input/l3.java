package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public class l3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f86274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f86275e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t3 f86276f;

    public l3(t3 t3Var, int i16, boolean z16) {
        this.f86276f = t3Var;
        this.f86274d = i16;
        this.f86275e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        t3 t3Var = this.f86276f;
        int i17 = t3Var.f86410n;
        if (t3Var.isShown()) {
            t3Var.f86410n = this.f86274d;
        } else {
            t3Var.f86410n = 2;
        }
        q3 q3Var = t3Var.f86409m;
        if (q3Var == null || i17 == (i16 = t3Var.f86410n) || this.f86275e) {
            return;
        }
        q3Var.a(i16);
    }
}
