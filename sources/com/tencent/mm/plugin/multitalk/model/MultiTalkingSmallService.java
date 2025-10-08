package com.tencent.mm.plugin.multitalk.model;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes8.dex */
public class MultiTalkingSmallService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkingSmallService", "MultiTalkingSmallService onBind", null);
        Notification notification = (Notification) intent.getParcelableExtra("notification");
        if (eo.h.c(26) && notification != null) {
            startForeground(43, notification);
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkingSmallService", "MultiTalkingSmallService onCreate", null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkingSmallService", "MultiTalkingSmallService onDestroy", null);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkingSmallService", "MultiTalkingSmallService onUnbind", null);
        stopSelf();
        return super.onUnbind(intent);
    }
}
