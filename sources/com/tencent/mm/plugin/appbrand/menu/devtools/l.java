package com.tencent.mm.plugin.appbrand.menu.devtools;

/* loaded from: classes.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f80953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f80954e;

    public l(com.tencent.mm.plugin.appbrand.y yVar, String str) {
        this.f80953d = yVar;
        this.f80954e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f80953d;
        co.a.makeText(yVar.getF139119d(), this.f80954e, 0).show();
        yVar.getRuntime().O();
    }
}
