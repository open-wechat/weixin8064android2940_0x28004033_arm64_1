package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class n3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i4 f140931d;

    public n3(i4 i4Var) {
        this.f140931d = i4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140931d;
        if (i4Var.f140835p0) {
            return;
        }
        i4Var.f140835p0 = true;
        i4Var.f140852x0 = 0;
        g0.f140784c.SwitchAV(i4Var.M1 ? 1 : 0, 1, 0);
    }
}
