package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes8.dex */
public class ka implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ma f70816d;

    public ka(ma maVar) {
        this.f70816d = maVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeChatMultiProcessInitDelegateImpl", "<init> %s", com.tencent.mm.app.z.f51272c);
        ue.y.f372556b = com.tencent.mm.plugin.appbrand.utils.r3.f85288a;
        ia iaVar = new ia(this);
        synchronized (com.tencent.mm.plugin.appbrand.media.record.d0.class) {
            com.tencent.mm.plugin.appbrand.media.record.d0.f80867a = iaVar;
        }
        if (com.tencent.mm.sdk.platformtools.a3.v() || PluginAppBrand.isAppBrandProcess() || PluginAppBrand.isSupportProcess()) {
            this.f70816d.f70845b = new m91.a();
        } else {
            this.f70816d.f70845b = new ja(this);
        }
    }
}
