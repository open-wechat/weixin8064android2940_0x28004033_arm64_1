package com.tencent.mm.plugin.backup.roambackup.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import gh1.c;
import gh1.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s3.j0;
import tt.d0;
import tt.x;
import tt.z;
import ut.o1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/service/RoamForegroundService;", "Landroid/app/Service;", "<init>", "()V", "gh1/c", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RoamForegroundService extends Service {

    /* renamed from: g, reason: collision with root package name */
    public static Intent f87298g;

    /* renamed from: h, reason: collision with root package name */
    public static NotificationManager f87299h;

    /* renamed from: d, reason: collision with root package name */
    public j0 f87301d;

    /* renamed from: e, reason: collision with root package name */
    public final d f87302e = new d(this);

    /* renamed from: f, reason: collision with root package name */
    public static final c f87297f = new c(null);

    /* renamed from: i, reason: collision with root package name */
    public static final z f87300i = (z) n0.c(z.class);

    public final PendingIntent a() {
        d0 d0Var;
        Intent className;
        o1 o1Var = (o1) f87300i;
        synchronized (o1Var) {
            synchronized (o1Var.f375510d) {
                d0Var = (d0) o1Var.f375510d.peek();
            }
            m2.j("MicroMsg.RoamBackup.TaskStatusService", "[getIntentByInfo] topInfo=" + d0Var, null);
            if (((com.tencent.mm.plugin.backup.roambackup.o1) ((x) n0.c(x.class))).ya()) {
                className = new Intent().setClassName(a3.f181960a, "com.tencent.mm.ui.LauncherUI");
                o.f(className, "setClassName(...)");
                className.addFlags(335544320);
                className.putExtra("nofification_type", "back_foreground_service_click");
            } else {
                className = null;
            }
        }
        if (className == null) {
            return null;
        }
        return PendingIntent.getActivity(this, 0, className, 167772160);
    }

    public final void b(String text) {
        o.g(text, "text");
        j0 j0Var = this.f87301d;
        if (j0Var == null) {
            o.o("notificationBuilder");
            throw null;
        }
        j0Var.f(text);
        j0Var.f351597g = a();
        NotificationManager notificationManager = f87299h;
        if (notificationManager == null) {
            o.o("notificationManager");
            throw null;
        }
        j0 j0Var2 = this.f87301d;
        if (j0Var2 != null) {
            notificationManager.notify(539232009, j0Var2.c());
        } else {
            o.o("notificationBuilder");
            throw null;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MircoMsg.RoamForegroundService", "onCreate", null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MircoMsg.RoamForegroundService", "onDestroy", null);
        super.onDestroy();
        d listener = this.f87302e;
        o1 o1Var = (o1) f87300i;
        synchronized (o1Var) {
            o.g(listener, "listener");
            o1Var.f375511e.remove(listener);
        }
        NotificationManager notificationManager = f87299h;
        if (notificationManager == null) {
            o.o("notificationManager");
            throw null;
        }
        notificationManager.cancel(539232009);
        stopForeground(1);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        m2.j("MircoMsg.RoamForegroundService", "onStartCommand", null);
        int i18 = Build.VERSION.SDK_INT;
        if (i18 >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("ForegroundServiceChannel", "Roam Foreground Service Channel", 2);
            notificationChannel.enableLights(false);
            notificationChannel.enableVibration(false);
            Object systemService = getSystemService((Class<Object>) NotificationManager.class);
            o.f(systemService, "getSystemService(...)");
            NotificationManager notificationManager = (NotificationManager) systemService;
            f87299h = notificationManager;
            notificationManager.createNotificationChannel(notificationChannel);
        }
        j0 j0Var = new j0(this, "ForegroundServiceChannel");
        j0Var.g(a3.f181960a.getString(R.string.a7p));
        j0Var.B.icon = R.drawable.c7v;
        j0Var.f351597g = a();
        j0Var.h(2, true);
        j0Var.B.defaults = 0;
        this.f87301d = j0Var;
        if (i18 >= 31) {
            j0Var.f351616z = 1;
        }
        if (h.c(30)) {
            j0 j0Var2 = this.f87301d;
            if (j0Var2 == null) {
                o.o("notificationBuilder");
                throw null;
            }
            startForeground(539232009, j0Var2.c(), 1);
        } else {
            j0 j0Var3 = this.f87301d;
            if (j0Var3 == null) {
                o.o("notificationBuilder");
                throw null;
            }
            startForeground(539232009, j0Var3.c());
        }
        d listener = this.f87302e;
        o1 o1Var = (o1) f87300i;
        synchronized (o1Var) {
            o.g(listener, "listener");
            o1Var.f375511e.add(listener);
        }
        return 2;
    }
}
