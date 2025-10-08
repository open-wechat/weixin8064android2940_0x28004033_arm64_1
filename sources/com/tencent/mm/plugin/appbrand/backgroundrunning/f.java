package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.app.NotificationManager;
import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f72553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandAudioOfVideoBackgroundPlayNotificationLogic f72554e;

    public f(AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic, Bitmap bitmap) {
        this.f72554e = appBrandAudioOfVideoBackgroundPlayNotificationLogic;
        this.f72553d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic = this.f72554e;
        NotificationManager notificationManager = appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72497g;
        int iB = appBrandAudioOfVideoBackgroundPlayNotificationLogic.b();
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic2 = this.f72554e;
        notificationManager.notify(iB, appBrandAudioOfVideoBackgroundPlayNotificationLogic2.d(appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72496f, appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72500m, this.f72553d));
    }
}
