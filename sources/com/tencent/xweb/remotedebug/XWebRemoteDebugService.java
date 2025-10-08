package com.tencent.xweb.remotedebug;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.tencent.xwebsdk.R;
import gg5.w3;
import s3.j0;

/* loaded from: classes9.dex */
public class XWebRemoteDebugService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            String string = getString(R.string.xweb_remote_debug_notification_channel_name);
            String string2 = getString(R.string.xweb_remote_debug_notification_channel_desc);
            NotificationChannel notificationChannel = new NotificationChannel("channel_id_xweb_remote_debug", string, 3);
            notificationChannel.setDescription(string2);
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
                w3.f("XWebRemoteDebugService", "createNotificationChannel");
            }
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, new Intent(this, (Class<?>) XWebRemoteDebugServiceStopReceiver.class), 201326592);
        j0 j0Var = new j0(this, "channel_id_xweb_remote_debug");
        j0Var.B.icon = R.drawable.xweb_remote_debug_service_notification;
        j0Var.g(getString(R.string.xweb_remote_debug_notification_content_title));
        j0Var.f(getString(R.string.xweb_remote_debug_notification_content_desc));
        j0Var.f351597g = broadcast;
        j0Var.f351600j = 0;
        j0Var.h(16, true);
        w3.f("XWebRemoteDebugService", "createNotification");
        try {
            startForeground(-120410, j0Var.c());
        } catch (Exception e16) {
            w3.d("XWebRemoteDebugService", "startForeground error:", e16);
        }
    }
}
