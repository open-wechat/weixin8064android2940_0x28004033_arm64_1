package com.tencent.mm.booter.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class z extends bv4.w implements gd3.i {
    public void aa(int i16) {
        if (j1.b().m()) {
            ((x) n8.f()).f(i16);
        } else {
            m2.j("MicroMsg.MMNotificationService", "cancel no login ", null);
        }
    }

    public void da() {
        m2.j("MicroMsg.NotificationChannelFactory", "createLoginChannel", null);
        try {
            if (eo.h.c(26)) {
                SharedPreferences sharedPreferencesW = rg0.m.w();
                Context context = a3.f181960a;
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                NotificationChannel notificationChannel = new NotificationChannel("login_channel_id", context.getString(R.string.f48458hb3), 4);
                notificationChannel.setDescription(context.getString(R.string.f48457hb2));
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(-16711936);
                notificationChannel.setVibrationPattern(x8.f182600b);
                notificationChannel.enableVibration(true);
                if (Build.VERSION.SDK_INT >= 29) {
                    notificationChannel.setAllowBubbles(true);
                }
                notificationChannel.setLockscreenVisibility(-1);
                notificationChannel.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                notificationManager.createNotificationChannel(notificationChannel);
                sharedPreferencesW.edit().putString("login_channel_id", "login_channel_id").commit();
                po4.a.f329281c = "login_channel_id";
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.NotificationChannelFactory", "createLoginChannel " + e16.getClass().getSimpleName() + ", " + e16.getMessage(), null);
        }
    }

    public String fa() {
        return ((x) n8.f()).f60610b;
    }

    public void ga(int i16, Notification notification) {
        if (j1.b().m()) {
            ((x) n8.f()).m(i16, notification, true);
        } else {
            m2.j("MicroMsg.MMNotificationService", "notify no login ", null);
        }
    }

    public void ma() {
        e0 e0Var = l0.f60595a.f60598a.f60592a;
        e0Var.getClass();
        boolean zH = ho.b.h();
        boolean zB = ho.b.b();
        m2.j("MicroMsg.Notification.AppMsg.Handle", "simulateMessageSoundVibrate vibrate:%s, sound:%s", Boolean.valueOf(zH), Boolean.valueOf(zB));
        if (zH) {
            x8.L1(e0Var.f60572b, true);
        }
        if (zB) {
            Pair pairH = ho.l.h();
            m2.j("MicroMsg.Notification.AppMsg.Handle", "notification.playSound: is simulateMessageSoundVibrate: %s", pairH.second);
            ql.z zVar = e0Var.f60571a;
            String str = (String) pairH.second;
            boolean zBooleanValue = ((Boolean) pairH.first).booleanValue();
            zVar.getClass();
            (ql.n.f337878c ? ql.n.f337877b : ql.n.f337876a).a(str, false, zBooleanValue);
        }
    }
}
