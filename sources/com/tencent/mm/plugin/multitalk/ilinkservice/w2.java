package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class w2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f141047d;

    /* renamed from: e */
    public final /* synthetic */ x2 f141048e;

    public w2(x2 x2Var, int i16) {
        this.f141048e = x2Var;
        this.f141047d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        x2 x2Var = this.f141048e;
        i4 i4Var = x2Var.f141058a;
        i4 i4Var2 = i4.INSTANCE;
        i4Var.u();
        x2Var.f141058a.o(null, -10086, -6, "accept callback failed: " + this.f141047d);
    }
}
