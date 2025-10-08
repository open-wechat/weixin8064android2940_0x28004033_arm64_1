package com.tencent.mm.plugin.sport.model;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import s3.w1;

/* loaded from: classes11.dex */
public class SportForegroundService extends Service {

    /* renamed from: e, reason: collision with root package name */
    public static boolean f161880e;

    /* renamed from: d, reason: collision with root package name */
    public q3 f161881d;

    public static void a() {
        if (eo.h.c(26)) {
            m2.j("MicroMsg.Sport.SportForegroundService", "stopSportForegroundService", null);
            f161880e = false;
            try {
                a3.f181960a.stopService(new Intent(a3.f181960a, (Class<?>) SportForegroundService.class));
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.Sport.SportForegroundService", "onDestroy", null);
        q3 q3Var = this.f161881d;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        m2.j("MicroMsg.Sport.SportForegroundService", "onStartCommand %d", Integer.valueOf(i17));
        if (!eo.h.c(26)) {
            return 2;
        }
        m2.j("MicroMsg.Sport.SportForegroundService", "onStartCommand startForeground", null);
        f161880e = true;
        Notification.Builder builder = new Notification.Builder(getApplicationContext(), "reminder_channel_id");
        builder.setContentTitle(a3.f181964e.getString(R.string.jjj)).setWhen(System.currentTimeMillis());
        try {
            w1.a(this, 419430, builder.build(), Build.VERSION.SDK_INT >= 34 ? 256 : 0);
        } catch (Exception e16) {
            m2.j("MicroMsg.Sport.SportForegroundService", "start foreground service happened error %s", e16.getMessage());
        }
        ((l14.r) n0.c(l14.r.class)).fa().a();
        q3 q3Var = new q3(Looper.getMainLooper());
        this.f161881d = q3Var;
        q3Var.postDelayed(new v(this), 6000L);
        return 2;
    }
}
