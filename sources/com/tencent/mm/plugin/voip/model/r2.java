package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class r2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f166745d;

    /* renamed from: e */
    public final /* synthetic */ i2 f166746e;

    public r2(i2 i2Var, String str) {
        this.f166746e = i2Var;
        this.f166745d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        yc4.a aVar = this.f166746e.f166575b;
        if (aVar != null) {
            String str = this.f166745d;
            d0 d0Var = (d0) aVar;
            if (d0Var.f166324g != null) {
                d0Var.L = str;
                d0Var.f166324g.e4(str);
            }
        }
    }
}
