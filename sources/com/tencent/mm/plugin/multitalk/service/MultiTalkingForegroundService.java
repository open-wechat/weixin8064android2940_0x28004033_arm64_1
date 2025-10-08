package com.tencent.mm.plugin.multitalk.service;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ed3.h;
import eo.g0;
import gd3.j;
import kb0.p;
import lb0.m;
import nd4.p0;
import rg0.j1;
import s3.j0;
import s3.w1;

/* loaded from: classes11.dex */
public class MultiTalkingForegroundService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public boolean f141420d = false;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m2.j("MicroMsg.MultiTalkingForegroundService", "onBind", null);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        m2.j("MicroMsg.MultiTalkingForegroundService", "MultiTalkingForegroundService onCreate", null);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.MultiTalkingForegroundService", "MultiTalkingForegroundService onDestroy", null);
        ((x) ((h) ((j) n0.c(j.class))).f220517d).f(43);
        m2.j("MicroMsg.MultiTalkingForegroundService", "VoipForegroundService onDestroy", null);
        try {
            stopForeground(true);
            this.f141420d = false;
        } catch (Exception e16) {
            m2.e("MicroMsg.MultiTalkingForegroundService", "onDestroy happened error %s", e16);
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m2.j("MicroMsg.MultiTalkingForegroundService", "onRebind", null);
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        if (intent == null) {
            m2.s("MicroMsg.MultiTalkingForegroundService", "null intent", null);
            stopSelf();
            e3.sa().H = false;
            m2.j("MicroMsg.MT.MultiTalkManager", "markForegroundServiceStartFailed isBindSmallService: false", null);
            return 2;
        }
        j1.i();
        if (!j1.b().m()) {
            m2.e("MicroMsg.MultiTalkingForegroundService", "error called voip foreground service in onStartCommand process", null);
            stopSelf();
            e3.sa().H = false;
            m2.j("MicroMsg.MT.MultiTalkManager", "markForegroundServiceStartFailed isBindSmallService: false", null);
            return 2;
        }
        if (eo.h.a(26)) {
            m2.j("MicroMsg.MultiTalkingForegroundService", "version below oreo", null);
            stopSelf();
            e3.sa().H = false;
            m2.j("MicroMsg.MT.MultiTalkManager", "markForegroundServiceStartFailed isBindSmallService: false", null);
            return 2;
        }
        m2.j("MicroMsg.MultiTalkingForegroundService", "foreground service is on bind ", null);
        m2.j("MicroMsg.MultiTalkingForegroundService", "setNotificationBind", null);
        m2.j("MicroMsg.MultiTalkingForegroundService", "voip notification type is 43", null);
        if (this.f141420d) {
            stopForeground(true);
            this.f141420d = false;
        }
        String string = a3.f181960a.getString(R.string.h0y);
        String string2 = a3.f181960a.getString(R.string.h2o);
        intent.setClass(a3.f181960a, MultiTalkMainUI.class);
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 43, intent, g0.a(134217728));
        int i18 = eo.h.a(19) ? R.drawable.c7u : R.drawable.c7v;
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(string2);
        j0Var.B.when = System.currentTimeMillis();
        j0Var.g(string);
        j0Var.f(string2);
        j0Var.h(2, true);
        j0Var.f351597g = activity;
        Notification notificationB = p0.b(j0Var);
        notificationB.icon = i18;
        notificationB.flags |= 32;
        int intExtra = intent.getIntExtra("enterMainUiWithPermission", 0);
        ((x) ((h) ((j) n0.c(j.class))).f220517d).m(43, notificationB, false);
        try {
            if (Build.VERSION.SDK_INT < 30) {
                intExtra = 0;
            }
            w1.a(this, 43, notificationB, intExtra);
            this.f141420d = true;
        } catch (SecurityException e16) {
            m2.n("MicroMsg.MultiTalkingForegroundService", e16, "startForeground error: %s", e16.getMessage());
            e3.sa().H = false;
            m2.j("MicroMsg.MT.MultiTalkManager", "markForegroundServiceStartFailed isBindSmallService: false", null);
        }
        ((p) ((m) n0.c(m.class))).aa();
        return 3;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m2.j("MicroMsg.MultiTalkingForegroundService", "MultiTalkingForegroundService onUnbind", null);
        stopSelf();
        return super.onUnbind(intent);
    }
}
