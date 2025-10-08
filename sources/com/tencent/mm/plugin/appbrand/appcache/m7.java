package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public class m7 implements Runnable {
    public m7(n7 n7Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (rg0.j1.b().f345558p) {
            try {
                ((b5) ((j11.l0) bv4.n0.c(j11.l0.class))).aa(false, null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaCommLibRuntimeReader", e16, "[NOT CRASH]", new Object[0]);
            }
        }
    }
}
