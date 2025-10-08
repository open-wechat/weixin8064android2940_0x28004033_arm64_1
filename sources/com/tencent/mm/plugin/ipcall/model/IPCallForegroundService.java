package com.tencent.mm.plugin.ipcall.model;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.ipcall.ui.IPCallTalkUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.g0;
import kotlin.Metadata;
import nd4.p0;
import rg0.j1;
import s3.j0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ipcall/model/IPCallForegroundService;", "Landroid/app/Service;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class IPCallForegroundService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        m2.j("MicroMsg.IPCallForegroundService", "onBind", null);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        m2.j("MicroMsg.IPCallForegroundService", "IPCallForegroundService onCreate", null);
        super.onCreate();
        if (!j1.b().m()) {
            stopSelf();
            return;
        }
        if (eo.h.c(26)) {
            j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Notification notification = j0Var.B;
            notification.when = jCurrentTimeMillis;
            notification.icon = R.drawable.c7v;
            j0Var.h(2, true);
            Notification notificationB = p0.b(j0Var);
            try {
                if (a3.p()) {
                    m2.j("MicroMsg.IPCallForegroundService", "current mmprocess is exits", null);
                }
                startForeground(42, notificationB);
            } catch (Exception e16) {
                m2.j("MicroMsg.IPCallForegroundService", "start foreground service happened error %s", e16.getMessage());
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.IPCallForegroundService", "IPCallForegroundService onDestroy", null);
        try {
            stopForeground(true);
        } catch (Exception e16) {
            m2.e("MicroMsg.IPCallForegroundService", "onDestroy happened error %s", e16);
        }
        ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(42);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        if (!j1.b().m()) {
            m2.e("MicroMsg.IPCallForegroundService", "error called ipcall foreground service in onStartCommand process", null);
            stopSelf();
            return 2;
        }
        if (!eo.h.c(26) || intent == null) {
            return 3;
        }
        m2.j("MicroMsg.IPCallForegroundService", "foreground service is on bind ", null);
        m2.j("MicroMsg.IPCallForegroundService", "setNotificationBind", null);
        intent.setClass(a3.f181960a, IPCallTalkUI.class);
        intent.setFlags(268435456);
        intent.putExtra("IPCallTalkUI_isFromMiniNotification", true);
        String string = a3.f181960a.getString(R.string.g40);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        m2.j("MicroMsg.IPCallForegroundService", "IPCallForegroundService notification type is 42", null);
        if (!j1.b().m()) {
            m2.e("MicroMsg.IPCallForegroundService", "error called ipcall foreground service in setNotification process", null);
            stopSelf();
            return 3;
        }
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 42, intent, g0.a(134217728));
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(string);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Notification notification = j0Var.B;
        notification.when = jCurrentTimeMillis;
        j0Var.g(a3.f181960a.getString(R.string.g3s));
        j0Var.f(string);
        notification.icon = R.drawable.c7v;
        j0Var.f351597g = activity;
        j0Var.h(2, true);
        Notification notificationB = p0.b(j0Var);
        notificationB.flags |= 32;
        ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).m(42, notificationB, false);
        return 3;
    }
}
