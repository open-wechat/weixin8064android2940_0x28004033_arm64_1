package com.tencent.mm.plugin.appbrand.backgroundrunning;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAudioOfVideoBackgroundPlayNotificationLogic f72548d;

    public e(AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic) {
        this.f72548d = appBrandAudioOfVideoBackgroundPlayNotificationLogic;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f72548d.f72500m = false;
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic = this.f72548d;
        appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72497g.cancel(appBrandAudioOfVideoBackgroundPlayNotificationLogic.b());
        try {
            AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic2 = this.f72548d;
            appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72496f.unregisterReceiver(appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72503p);
        } catch (Exception unused) {
        }
        this.f72548d.f72501n = null;
        this.f72548d.f72502o = null;
    }
}
