package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public class n4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f71287d;

    /* renamed from: e */
    public final /* synthetic */ o4 f71288e;

    public n4(o4 o4Var, String str) {
        this.f71288e = o4Var;
        this.f71287d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f71287d, 1).show();
        this.f71288e.i();
    }
}
