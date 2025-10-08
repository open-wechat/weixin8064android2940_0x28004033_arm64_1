package com.tencent.mm.live.core.mini;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import eo.g0;
import eo.h;
import gd3.j;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qi0.r;
import rg0.j1;
import s3.j0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/live/core/mini/LiveTRTCForegroundService;", "Landroid/app/Service;", "<init>", "()V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LiveTRTCForegroundService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public final e4 f64577d = new e4("check-live-alive", (d4) new r(this), true);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        m2.j("MicroMsg.LiveTRTCForegroundService", "foreground service onCreate", null);
        if (!j1.b().m()) {
            stopSelf();
            return;
        }
        if (h.c(26)) {
            j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Notification notification = j0Var.B;
            notification.when = jCurrentTimeMillis;
            notification.icon = R.drawable.c7v;
            j0Var.h(2, true);
            Notification notificationC = j0Var.c();
            o.f(notificationC, "build(...)");
            try {
                startForeground(46, notificationC);
            } catch (Exception e16) {
                m2.j("MicroMsg.LiveTRTCForegroundService", "start foreground service happened error %s", e16.getMessage());
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.LiveTRTCForegroundService", "foreground service onDestroy", null);
        try {
            stopForeground(true);
        } catch (Exception e16) {
            m2.e("MicroMsg.LiveTRTCForegroundService", "onDestroy happened error %s", e16);
        }
        ((x) ((ed3.h) ((j) n0.c(j.class))).f220517d).f(46);
        super.onDestroy();
        e4 e4Var = this.f64577d;
        e4Var.d();
        e4Var.quitSafely();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        m2.j("MicroMsg.LiveTRTCForegroundService", "foreground service onStartCommand", null);
        if (!j1.b().m()) {
            m2.e("MicroMsg.LiveTRTCForegroundService", "error called foreground service in onStartCommand process", null);
            stopSelf();
            return 2;
        }
        if (h.c(26) && intent != null) {
            m2.j("MicroMsg.LiveTRTCForegroundService", "startNotification", null);
            if (j1.b().m()) {
                intent.setClass(a3.f181960a, Class.forName(intent.getStringExtra("PARAM_ACTIVITY_NAME")));
                intent.setFlags(268435456);
                String stringExtra = intent.getStringExtra("PARAM_TITLE");
                String stringExtra2 = intent.getStringExtra("PARAM_CONTENT");
                String stringExtra3 = intent.getStringExtra("PARAM_TICKER");
                m2.j("MicroMsg.LiveTRTCForegroundService", "parseCreateNotification title: " + stringExtra + " content: " + stringExtra2 + " ticker: " + stringExtra3, null);
                if (stringExtra == null) {
                    stringExtra = "";
                }
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 46, intent, g0.a(134217728));
                j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
                j0Var.m(stringExtra3);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Notification notification = j0Var.B;
                notification.when = jCurrentTimeMillis;
                j0Var.g(stringExtra);
                j0Var.f(stringExtra2);
                j0Var.f351597g = activity;
                notification.icon = R.drawable.c7v;
                j0Var.h(2, true);
                Notification notificationC = j0Var.c();
                o.f(notificationC, "build(...)");
                ((x) ((ed3.h) ((j) n0.c(j.class))).f220517d).m(46, notificationC, false);
                e4 e4Var = this.f64577d;
                e4Var.c(10000L, 10000L);
                e4Var.setLogging(false);
            } else {
                m2.e("MicroMsg.LiveTRTCForegroundService", "error called foreground service in startNotification process", null);
                stopSelf();
            }
        }
        return 2;
    }
}
