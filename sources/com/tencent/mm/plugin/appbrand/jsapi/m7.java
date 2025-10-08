package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes.dex */
public class m7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f76782d;

    public m7(u7 u7Var, com.tencent.mm.plugin.appbrand.t8 t8Var) {
        this.f76782d = t8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f76782d;
        if (t8Var != null) {
            c71.b2.a(t8Var.getAppId());
        }
    }
}
