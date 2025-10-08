package com.tencent.mm.booter;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.x3;
import nt0.l8;

/* loaded from: classes11.dex */
public class MMReceivers$AlarmReceiver extends BroadcastReceiver {
    public static void a(Context context) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AlarmReceiver", "keep awaker", null);
        com.tencent.mm.network.u2[] u2VarArr = com.tencent.mm.network.u2.f68013j;
        String strA = l8.f314322c.a("login_user_name", "");
        if (strA != null) {
            strA = strA.replaceAll("[/\\\\]", "#").trim();
        }
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("notify_key_pref" + strA, 4);
        int i16 = sharedPreferences.getInt("wakeup_alarm_launch_cnt", 0);
        int i17 = sharedPreferences.getInt("wakeup_alarm_last_cnt", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPushCore", "isFrequentlyLaunch cnt:%d, thisCnt:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        long j16 = (i16 > 10) | (i17 > 10) ? 300000 : 900000;
        qj.b.e(context, 110, 0, System.currentTimeMillis() + j16, j16, new Intent(context, (Class<?>) MMReceivers$AlarmReceiver.class), eo.g0.a(268435456));
    }

    public static void b(Context context) {
        long jA = com.tencent.mm.sdk.platformtools.x2.a();
        if (jA > 1860000) {
            return;
        }
        if (jA < 30000) {
            jA = 30000;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AlarmReceiver", "reset bumper, interval=" + jA, null);
        qj.b.d(context, 109, 0, System.currentTimeMillis() + jA, new Intent(context, (Class<?>) MMReceivers$AlarmReceiver.class).putExtra("MMBoot_Bump", true), eo.g0.a(268435456), true);
    }

    public static void c(Context context) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AlarmReceiver", "stop awaker", null);
        PendingIntent pendingIntentB = qj.b.b(context, 110, new Intent(context, (Class<?>) MMReceivers$AlarmReceiver.class), eo.g0.a(536870912), true);
        if (pendingIntentB != null) {
            qj.b.a(context, 110, pendingIntentB);
            pendingIntentB.cancel();
        }
    }

    public static void d(Context context) {
        PendingIntent pendingIntentB = qj.b.b(context, 109, new Intent(context, (Class<?>) MMReceivers$AlarmReceiver.class).putExtra("MMBoot_Bump", true), eo.g0.a(536870912), true);
        if (pendingIntentB != null) {
            qj.b.a(context, 109, pendingIntentB);
            pendingIntentB.cancel();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        if (!rg0.m.w().getBoolean("keepaliveserviceswitch", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlarmReceiver", "onReceive() MMHandlerThread() publish PushKeepAliveEvent", null);
            x3.i(new f0(this), 10000L);
        }
        boolean booleanExtra = intent.getBooleanExtra("MMBoot_Bump", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlarmReceiver", "[ALARM NOTIFICATION] bump:" + booleanExtra, null);
        if (booleanExtra) {
            b(context);
        } else {
            if (n.a(context, "alarm", true)) {
                return;
            }
            c(context);
            com.tencent.mm.sdk.platformtools.m2.b();
        }
    }
}
