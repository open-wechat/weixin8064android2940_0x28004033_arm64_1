package com.tencent.mm.plugin.appbrand.backgroundrunning.service;

import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class AppBrandForegroundNotificationService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public NotificationManager f72574d;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MicroMsg.AppBrandForegroundNotificationService", "onCreate", null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.AppBrandForegroundNotificationService", "onDestroy", null);
        stopForeground(false);
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a2  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onStartCommand(android.content.Intent r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 797
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.backgroundrunning.service.AppBrandForegroundNotificationService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        m2.j("MicroMsg.AppBrandForegroundNotificationService", "onTaskRemoved", null);
        ((NotificationManager) a3.f181960a.getSystemService("notification")).cancel(1025);
        stopSelf();
    }
}
