package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.app.NotificationManager;
import android.content.IntentFilter;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandAudioOfVideoBackgroundPlayNotificationLogic f72546d;

    public d(AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic) {
        this.f72546d = appBrandAudioOfVideoBackgroundPlayNotificationLogic;
    }

    @Override // java.lang.Runnable
    public void run() {
        IntentFilter intentFilter = new IntentFilter("com.tencent.mm.Intent.ACTION_BACKGROUND_AUDIO_NOTIFICATION_CLICK");
        if (eo.h.a(33)) {
            AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic = this.f72546d;
            appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72496f.registerReceiver(appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72503p, intentFilter);
        } else {
            AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic2 = this.f72546d;
            appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72496f.registerReceiver(appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72503p, intentFilter, 2);
        }
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic3 = this.f72546d;
        NotificationManager notificationManager = appBrandAudioOfVideoBackgroundPlayNotificationLogic3.f72497g;
        int iB = appBrandAudioOfVideoBackgroundPlayNotificationLogic3.b();
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic4 = this.f72546d;
        notificationManager.notify(iB, appBrandAudioOfVideoBackgroundPlayNotificationLogic4.d(appBrandAudioOfVideoBackgroundPlayNotificationLogic4.f72496f, true, null));
        this.f72546d.f72500m = true;
    }
}
