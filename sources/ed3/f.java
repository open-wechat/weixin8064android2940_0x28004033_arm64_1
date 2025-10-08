package ed3;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.Settings;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import nt0.sc;
import tq4.lf;

/* loaded from: classes9.dex */
public abstract class f {
    public static void a(Context context, NotificationManager notificationManager, String str, boolean z16, boolean z17, boolean z18, boolean z19, SharedPreferences sharedPreferences) {
        NotificationChannel notificationChannel = new NotificationChannel(str, context.getString(R.string.f48460hb5), 4);
        notificationChannel.setDescription(context.getString(R.string.f48459hb4));
        notificationChannel.enableLights(true);
        notificationChannel.setLightColor(-16711936);
        notificationChannel.setVibrationPattern(x8.f182600b);
        if (z16) {
            notificationChannel.enableVibration(true);
        } else {
            notificationChannel.enableVibration(z18);
        }
        if (z16) {
            if (z19) {
                String string = sharedPreferences.getString("settings.ringtone", null);
                if (d(string)) {
                    notificationChannel.setSound(Uri.parse(string), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
        } else if (z17) {
            if (z19) {
                String string2 = sharedPreferences.getString("settings.ringtone", null);
                if (d(string2)) {
                    notificationChannel.setSound(Uri.parse(string2), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            } else {
                notificationChannel.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
            }
        }
        sharedPreferences.edit().putString("message_channel_id", str).commit();
        notificationManager.createNotificationChannel(notificationChannel);
    }

    public static void b(Context context, NotificationManager notificationManager, String str, boolean z16, boolean z17, SharedPreferences sharedPreferences) {
        NotificationChannel notificationChannel = new NotificationChannel(str, context.getString(R.string.f48460hb5), 4);
        notificationChannel.setDescription(context.getString(R.string.f48459hb4));
        notificationChannel.enableLights(true);
        notificationChannel.setLightColor(-16711936);
        notificationChannel.setVibrationPattern(x8.f182600b);
        notificationChannel.enableVibration(z16);
        if (z17) {
            String string = sharedPreferences.getString("settings.ringtone", null);
            if (d(string)) {
                m2.e("MicroMsg.NotificationManufacturerCompatibility", "sound = %s", Uri.parse(string));
                notificationChannel.setSound(Uri.parse(string), Notification.AUDIO_ATTRIBUTES_DEFAULT);
            }
        }
        sharedPreferences.edit().putString("message_channel_id", str).commit();
        notificationManager.createNotificationChannel(notificationChannel);
    }

    public static boolean c(Context context, NotificationManager notificationManager, boolean z16, boolean z17, SharedPreferences sharedPreferences) {
        boolean zStartsWith = qt4.b.a().startsWith("emotionui_8");
        boolean zStartsWith2 = qt4.b.a().startsWith("emotionui_9");
        boolean z18 = false;
        if (!zStartsWith && !zStartsWith2) {
            return false;
        }
        String strA = po4.a.a();
        NotificationChannel notificationChannelE = e(notificationManager, strA);
        if (notificationChannelE == null) {
            a(context, notificationManager, strA, zStartsWith, zStartsWith2, z16, z17, sharedPreferences);
        } else {
            if (zStartsWith && (!notificationChannelE.shouldVibrate() || notificationChannelE.getSound() == null)) {
                z18 = true;
            }
            if (z18) {
                try {
                    if (notificationChannelE.getSound() != null) {
                        String string = notificationChannelE.getSound().toString();
                        ho.b.s().edit().putString("settings.ringtone", string).commit();
                        m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveSoundTone: %s", string);
                    }
                    notificationManager.deleteNotificationChannel(notificationChannelE.getId());
                    a(context, notificationManager, "message_channel_compatibility_id", zStartsWith, zStartsWith2, z16, z17, sharedPreferences);
                    po4.a.f329279a = "message_channel_compatibility_id";
                    ho.b.f263461b = "message_channel_compatibility_id";
                } catch (Exception e16) {
                    m2.e("MicroMsg.NotificationManufacturerCompatibility", "huaweiNotificationCompatibility exception:%s", e16.getMessage());
                }
            } else {
                a(context, notificationManager, strA, zStartsWith, zStartsWith2, z16, z17, sharedPreferences);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(java.lang.String r7) {
        /*
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            r1 = 1
            java.lang.String r2 = "MicroMsg.NotificationManufacturerCompatibility"
            r3 = 0
            if (r0 != 0) goto L57
            android.net.Uri r0 = android.net.Uri.parse(r7)
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38 java.lang.SecurityException -> L3a java.lang.NullPointerException -> L3c
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38 java.lang.SecurityException -> L3a java.lang.NullPointerException -> L3c
            java.lang.String r5 = "r"
            android.content.res.AssetFileDescriptor r4 = r4.openAssetFileDescriptor(r0, r5)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38 java.lang.SecurityException -> L3a java.lang.NullPointerException -> L3c
            sn.g r5 = new sn.g     // Catch: java.lang.Throwable -> L2a
            r5.<init>()     // Catch: java.lang.Throwable -> L2a
            r5.setDataSource(r4)     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L28
            r4.close()     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38 java.lang.SecurityException -> L3a java.lang.NullPointerException -> L3c
        L28:
            r0 = r1
            goto L58
        L2a:
            r5 = move-exception
            if (r4 == 0) goto L35
            r4.close()     // Catch: java.lang.Throwable -> L31
            goto L35
        L31:
            r4 = move-exception
            r5.addSuppressed(r4)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38 java.lang.SecurityException -> L3a java.lang.NullPointerException -> L3c
        L35:
            throw r5     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L38 java.lang.SecurityException -> L3a java.lang.NullPointerException -> L3c
        L36:
            r7 = move-exception
            throw r7
        L38:
            r4 = move-exception
            goto L3d
        L3a:
            r4 = move-exception
            goto L3d
        L3c:
            r4 = move-exception
        L3d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Couldn't open "
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = ": "
            r5.append(r0)
            r5.append(r4)
            java.lang.String r0 = r5.toString()
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.s(r2, r0, r4)
        L57:
            r0 = r3
        L58:
            r4 = 2
            java.lang.Object[] r4 = new java.lang.Object[r4]
            if (r7 != 0) goto L60
            java.lang.String r7 = "null"
        L60:
            r4[r3] = r7
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            r4[r1] = r7
            java.lang.String r7 = "sound = %s result = %s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r7, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ed3.f.d(java.lang.String):boolean");
    }

    public static NotificationChannel e(NotificationManager notificationManager, String str) {
        List<NotificationChannel> notificationChannels;
        try {
            notificationChannels = notificationManager.getNotificationChannels();
        } catch (Exception e16) {
            m2.e("MicroMsg.NotificationManufacturerCompatibility", "deleteNoNumberNotification exception:%s", e16.getMessage());
        }
        if (notificationChannels == null || notificationChannels.size() < 1) {
            return null;
        }
        for (NotificationChannel notificationChannel : notificationChannels) {
            if (notificationChannel != null && notificationChannel.getId() != null && x8.D0(notificationChannel.getId(), str)) {
                return notificationChannel;
            }
        }
        return null;
    }

    public static boolean f(Context context, NotificationManager notificationManager, boolean z16, boolean z17, SharedPreferences sharedPreferences) throws NumberFormatException {
        if (!qt4.d.c()) {
            return false;
        }
        String strA = po4.a.a();
        NotificationChannel notificationChannelE = e(notificationManager, strA);
        if (notificationChannelE == null) {
            b(context, notificationManager, strA, z16, z17, sharedPreferences);
            return true;
        }
        sc.c(vj0.b.e());
        String strA2 = sc.a(2);
        String[] strArrSplit = strA2.split(";");
        m2.j("MicroMsg.NotificationManufacturerCompatibility", "xiaomiNotificationCompatibility() lastVersion:%s curVersion:%s", strA2, Integer.valueOf(lf.f366626g));
        if (strArrSplit == null || strArrSplit.length != 2) {
            return true;
        }
        int i16 = Integer.parseInt(strArrSplit[0], 16);
        m2.j("MicroMsg.NotificationManufacturerCompatibility", "xiaomiNotificationCompatibility() lastVersion:%s", Integer.valueOf(i16));
        if (654311424 > i16 || i16 > 654312247 || x8.D0(notificationChannelE.getId(), "message_channel_compatibility_id")) {
            return true;
        }
        if (notificationChannelE.getSound() != null) {
            b(context, notificationManager, strA, z16, z17, sharedPreferences);
            return true;
        }
        try {
            notificationManager.deleteNotificationChannel(notificationChannelE.getId());
            b(context, notificationManager, "message_channel_compatibility_id", z16, z17, sharedPreferences);
            po4.a.f329279a = "message_channel_compatibility_id";
            ho.b.f263461b = "message_channel_compatibility_id";
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.NotificationManufacturerCompatibility", "huaweiNotificationCompatibility exception:%s", e16.getMessage());
            return true;
        }
    }
}
