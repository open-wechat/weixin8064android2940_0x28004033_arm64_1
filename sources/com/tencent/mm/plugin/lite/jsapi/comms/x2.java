package com.tencent.mm.plugin.lite.jsapi.comms;

/* loaded from: classes6.dex */
public class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean[] f135199d;

    /* renamed from: e */
    public final /* synthetic */ z2 f135200e;

    public x2(z2 z2Var, boolean[] zArr) {
        this.f135200e = z2Var;
        this.f135199d = zArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f135199d) {
            if (!this.f135199d[0]) {
                com.tencent.mm.sdk.platformtools.m2.s("LiteAppJsApiLogin", "geta8key timeout", null);
                this.f135199d[0] = true;
                this.f135200e.f134947f.a("getA8Key timeout");
            }
        }
    }
}
