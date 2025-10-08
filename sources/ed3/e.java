package ed3;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.io.File;
import nt0.kc;

/* loaded from: classes9.dex */
public abstract class e {
    public static void a(String str) {
        Object[] objArr = new Object[1];
        boolean z16 = x8.f182599a;
        objArr[0] = str == null ? "" : str;
        m2.j("MicroMsg.NewMsgNotificationHelper", "reCreateNewMsgNotificationChannel ringtonePath:%s", objArr);
        try {
            int i16 = Build.VERSION.SDK_INT;
            if (i16 >= 26) {
                SharedPreferences sharedPreferencesW = rg0.m.w();
                Context context = a3.f181960a;
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel(po4.a.a());
                String str2 = "message_channel_" + kc.a();
                NotificationChannel notificationChannel2 = new NotificationChannel(str2, context.getString(R.string.hb5), notificationChannel.getImportance());
                notificationChannel2.setDescription(context.getString(R.string.hb4));
                notificationChannel2.enableLights(true);
                notificationChannel2.setLightColor(-16711936);
                notificationChannel2.setVibrationPattern(x8.f182600b);
                notificationChannel2.enableVibration(notificationChannel.shouldVibrate());
                if (i16 >= 29) {
                    notificationChannel2.setAllowBubbles(notificationChannel.canBubble());
                }
                notificationChannel2.setBypassDnd(notificationChannel.canBypassDnd());
                notificationChannel2.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
                notificationChannel2.setShowBadge(notificationChannel.canShowBadge());
                if (x8.K0(str)) {
                    notificationChannel2.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                } else {
                    Uri uriB = i1.b(context, r6.j(new File(str)));
                    context.grantUriPermission("com.android.systemui", uriB, 1);
                    notificationChannel2.setSound(uriB, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
                notificationManager.deleteNotificationChannel(po4.a.a());
                notificationManager.createNotificationChannel(notificationChannel2);
                sharedPreferencesW.edit().putString("message_channel_id", str2).commit();
                po4.a.f329279a = str2;
                ho.b.f263461b = str2;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.NewMsgNotificationHelper", "reCreateNewMsgNotificationChannel %s, %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}
