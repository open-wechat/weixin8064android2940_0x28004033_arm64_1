package com.tencent.mm.util;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.widget.RemoteViews;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import ed3.g;
import eo.g0;
import eo.h;
import ho.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s3.j0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/util/FullScreenIntentService;", "Landroid/app/Service;", "<init>", "()V", "FullScreenOperationReceiver", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FullScreenIntentService extends Service {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/util/FullScreenIntentService$FullScreenOperationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes6.dex */
    public static final class FullScreenOperationReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        o.g(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        m2.j("MicroMsg.FullScreenIntentService", "FullScreenIntentService onCreate", null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.FullScreenIntentService", "FullScreenIntentService service onDestroy", null);
        ((x) g.f220516a).f(41);
        stopForeground(true);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        boolean z16;
        j0 j0Var;
        if ((h.b(28) || o.b(Build.VERSION.CODENAME, "Q")) && intent != null) {
            m2.j("MicroMsg.FullScreenIntentService", "FullScreenIntentService calling service is on bind MicroMsg.FullScreenIntentService" + intent.hasFileDescriptors(), null);
            if (h.b(28) || o.b(Build.VERSION.CODENAME, "Q")) {
                m2.j("MicroMsg.FullScreenIntentService", "FullScreenIntentService calling  service is on bind MicroMsg.FullScreenIntentService" + intent.hasFileDescriptors(), null);
                String packageName = getPackageName();
                String stringExtra = intent.getStringExtra("destClass");
                o.d(stringExtra);
                intent.setClassName(packageName, stringExtra);
                RemoteViews remoteViews = (RemoteViews) intent.getParcelableExtra("fullscreenRemoteview");
                String stringExtra2 = intent.getStringExtra("contentText");
                intent.setFlags(268435456);
                String stringExtra3 = intent.getStringExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID);
                boolean booleanExtra = intent.getBooleanExtra("notifyStill", false);
                PendingIntent activity = PendingIntent.getActivity(this, 0, intent, g0.a(134217728));
                if (Build.VERSION.SDK_INT >= 26) {
                    if (remoteViews != null) {
                        o.d(stringExtra3);
                        j0Var = new j0(this, stringExtra3);
                        j0Var.f351600j = 1;
                        j0Var.f351608r = "call";
                        z16 = booleanExtra;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Notification notification = j0Var.B;
                        notification.when = jCurrentTimeMillis;
                        j0Var.f351612v = remoteViews;
                        j0Var.f351613w = remoteViews;
                        notification.icon = R.drawable.c7v;
                        j0Var.f351597g = activity;
                        j0Var.g(getString(R.string.f46503xr));
                        j0Var.f(stringExtra2);
                        j0Var.i(activity, true);
                        j0Var.h(2, true);
                        j0Var.h(16, true);
                    } else {
                        z16 = booleanExtra;
                        j0Var = new j0(this, b.j());
                        j0Var.f351600j = 1;
                        j0Var.f351608r = "reminder";
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Notification notification2 = j0Var.B;
                        notification2.when = jCurrentTimeMillis2;
                        j0Var.f(stringExtra2);
                        j0Var.g(getString(R.string.f46503xr));
                        notification2.icon = R.drawable.c7v;
                        j0Var.f351597g = activity;
                        j0Var.i(activity, true);
                        j0Var.h(2, true);
                        j0Var.h(16, true);
                    }
                    Notification notificationC = j0Var.c();
                    o.f(notificationC, "build(...)");
                    if (z16) {
                        notificationC.flags |= 4;
                    }
                    try {
                        if (a3.p()) {
                            m2.j("MicroMsg.FullScreenIntentService", "current mmprocess is exits", null);
                        }
                        ((x) g.f220516a).m(41, notificationC, true);
                    } catch (Exception e16) {
                        m2.j("MicroMsg.FullScreenIntentService", "start foreground service happened error %s", e16.getMessage());
                    }
                }
            }
        }
        return super.onStartCommand(intent, i16, i17);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        o.g(rootIntent, "rootIntent");
        m2.j("MicroMsg.FullScreenIntentService", "onTaskRemoved: %s", rootIntent);
        super.onTaskRemoved(rootIntent);
        ((x) g.f220516a).f(41);
        stopSelf();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        o.g(intent, "intent");
        m2.j("MicroMsg.FullScreenIntentService", "FullScreenIntentService service onUnbind", null);
        return super.onUnbind(intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean stopService(Intent name) {
        o.g(name, "name");
        ((x) g.f220516a).f(41);
        stopForeground(true);
        return super.stopService(name);
    }
}
