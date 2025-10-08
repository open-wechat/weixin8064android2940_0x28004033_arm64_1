package com.tencent.mm.plugin.gamelive.service;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ed3.h;
import gd3.j;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qb2.nc;
import rg0.j1;
import s00.x0;
import s3.j0;
import wq4.gj1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/gamelive/service/GameLiveForegroundService;", "Landroid/app/Service;", "<init>", "()V", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class GameLiveForegroundService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        m2.j("MicroMsg.GameLiveForegroundService", "foreground service onCreate", null);
        if (!j1.b().m()) {
            stopSelf();
            return;
        }
        ((v4) ((x0) n0.c(x0.class))).getClass();
        gj1 gj1Var = nc.f334693g.f334662b;
        String string = gj1Var != null ? gj1Var.getString(3) : null;
        String strR = a.r(this, R.string.a0r);
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(strR);
        j0Var.f(strR);
        j0Var.g(string);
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
            m2.j("MicroMsg.GameLiveForegroundService", "start foreground service happened error %s", e16.getMessage());
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.GameLiveForegroundService", "foreground service onDestroy", null);
        try {
            stopForeground(true);
        } catch (Exception e16) {
            m2.e("MicroMsg.GameLiveForegroundService", "onDestroy happened error %s", e16);
        }
        ((x) ((h) ((j) n0.c(j.class))).f220517d).f(46);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        m2.j("MicroMsg.GameLiveForegroundService", "foreground service onStartCommand", null);
        if (j1.b().m()) {
            return 3;
        }
        m2.e("MicroMsg.GameLiveForegroundService", "error called foreground service in onStartCommand process", null);
        stopSelf();
        return 2;
    }
}
