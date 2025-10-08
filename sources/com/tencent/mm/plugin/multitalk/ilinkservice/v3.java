package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class v3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f141037d;

    /* renamed from: e */
    public final /* synthetic */ w3 f141038e;

    public v3(w3 w3Var, int i16) {
        this.f141038e = w3Var;
        this.f141037d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        w3 w3Var = this.f141038e;
        i4 i4Var = w3Var.f141049a;
        i4 i4Var2 = i4.INSTANCE;
        i4Var.u();
        int i16 = this.f141037d;
        int i17 = (i16 == 15 || i16 == 7) ? i16 : -5;
        w3Var.f141049a.r(null, -10086, i17, "join room callback failed: " + i16);
    }
}
