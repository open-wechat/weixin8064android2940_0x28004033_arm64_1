package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i4 f140938d;

    public o3(i4 i4Var) {
        this.f140938d = i4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140938d;
        if (i4Var.f140835p0) {
            i4Var.f140835p0 = false;
            boolean z16 = i4Var.M1;
            g0.f140784c.SwitchAV(z16 ? 1 : 0, 0, i4Var.f140852x0);
        }
    }
}
