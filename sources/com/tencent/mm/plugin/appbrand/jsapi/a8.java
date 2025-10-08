package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes8.dex */
public class a8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f74286d;

    public a8(d8 d8Var, com.tencent.mm.plugin.appbrand.y yVar) {
        this.f74286d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f74286d;
        if (yVar == null || yVar.getRuntime() == null) {
            return;
        }
        yVar.getRuntime().O();
    }
}
