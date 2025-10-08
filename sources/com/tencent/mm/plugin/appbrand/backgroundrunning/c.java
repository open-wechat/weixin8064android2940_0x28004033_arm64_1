package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.app.NotificationManager;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandAudioOfVideoBackgroundPlayNotificationLogic f72543d;

    public c(AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic) {
        this.f72543d = appBrandAudioOfVideoBackgroundPlayNotificationLogic;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic = this.f72543d;
        NotificationManager notificationManager = appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72497g;
        int iB = appBrandAudioOfVideoBackgroundPlayNotificationLogic.b();
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic2 = this.f72543d;
        notificationManager.notify(iB, appBrandAudioOfVideoBackgroundPlayNotificationLogic2.d(appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72496f, true, null));
        this.f72543d.f72500m = true;
    }
}
