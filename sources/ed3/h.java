package ed3;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RingtoneResUpdateEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.util.List;
import nt0.f8;
import nt0.w7;

@cv4.b
/* loaded from: classes9.dex */
public class h extends w implements gd3.j {

    /* renamed from: d */
    public w7 f220517d;

    /* renamed from: e */
    public f8 f220518e;

    public static boolean aa(String str) throws Throwable {
        String str2 = vj0.b.e() + "newmsgringtone";
        if (!w6.k(str2)) {
            w6.v(str2);
        }
        if (w6.k(ho.b.k(1))) {
            m2.e("MicroMsg.PluginNotification", "file exits", null);
            return true;
        }
        int iR = w6.R(str, str2);
        if (iR < 0) {
            m2.e("MicroMsg.PluginNotification", "unzip fail, ret = " + iR + ", zipFilePath = " + str + ", unzipPath = " + str2, null);
        } else {
            m2.j("MicroMsg.PluginNotification", "unzip success!!", null);
            new RingtoneResUpdateEvent().e();
        }
        return true;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        if (a3.q() && eo.h.c(26)) {
            Context context2 = a3.f181960a;
            NotificationManager notificationManager = (NotificationManager) context2.getSystemService(NotificationManager.class);
            SharedPreferences sharedPreferencesW = rg0.m.w();
            m2.j("MicroMsg.PluginNotification", "deleteNoWeChatSetNotification", null);
            try {
                List<NotificationChannel> notificationChannels = notificationManager.getNotificationChannels();
                if (notificationChannels != null && notificationChannels.size() >= 1) {
                    for (NotificationChannel notificationChannel : notificationChannels) {
                        if (notificationChannel != null && notificationChannel.getId() != null) {
                            if (!x8.D0(notificationChannel.getId(), "message_dnd_mode_channel_id") && !x8.D0(notificationChannel.getId(), "reminder_channel_id") && !notificationChannel.getId().startsWith("message_channel") && !notificationChannel.getId().contains("voip_notify_channel_new_id") && !notificationChannel.getId().contains("voip_norify_channel_silent")) {
                                if (!notificationChannel.getId().contains("voip_ringtone_channel_")) {
                                    m2.j("MicroMsg.PluginNotification", "deleteNoWeChatSetNotification id:%s", notificationChannel.getId());
                                    notificationManager.deleteNotificationChannel(notificationChannel.getId());
                                }
                            }
                        }
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.PluginNotification", "deleteNoWeChatSetNotification exception:%s", e16.getMessage());
            }
            String strA = po4.a.a();
            m2.j("MicroMsg.PluginNotification", "deleteNoNumberNotification channelId:" + strA + " startsWith:message_channel", null);
            try {
                List<NotificationChannel> notificationChannels2 = notificationManager.getNotificationChannels();
                if (notificationChannels2 != null && notificationChannels2.size() >= 1) {
                    for (NotificationChannel notificationChannel2 : notificationChannels2) {
                        if (notificationChannel2 != null && notificationChannel2.getId() != null && notificationChannel2.getId().startsWith("message_channel") && !x8.D0(notificationChannel2.getId(), strA)) {
                            notificationManager.deleteNotificationChannel(notificationChannel2.getId());
                        }
                    }
                }
            } catch (Exception e17) {
                m2.e("MicroMsg.PluginNotification", "deleteNoNumberNotification exception:%s", e17.getMessage());
            }
            boolean z16 = sharedPreferencesW.getBoolean("settings_sound", true);
            boolean z17 = sharedPreferencesW.getBoolean("settings_shake", true);
            try {
                m2.j("MicroMsg.NewMsgNotificationHelper", "isEnableMsgNotification:%s isSysEnableMsgNotification:%s sound:%s vibration:%s", Boolean.valueOf(ho.b.p()), Boolean.valueOf(ho.b.r()), Boolean.valueOf(z16), Boolean.valueOf(z17));
                boolean zC = f.c(context2, notificationManager, z17, z16, sharedPreferencesW);
                boolean zF = f.f(context2, notificationManager, z17, z16, sharedPreferencesW);
                if (!zC && !zF) {
                    NotificationChannel notificationChannel3 = new NotificationChannel(po4.a.a(), context2.getString(R.string.hb5), 4);
                    notificationChannel3.setDescription(context2.getString(R.string.hb4));
                    notificationChannel3.enableLights(true);
                    notificationChannel3.setLightColor(-16711936);
                    notificationChannel3.setVibrationPattern(x8.f182600b);
                    notificationChannel3.enableVibration(z17);
                    if (z16) {
                        String string = sharedPreferencesW.getString("settings.ringtone", null);
                        if (f.d(string)) {
                            notificationChannel3.setSound(Uri.parse(string), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                        }
                    } else {
                        notificationChannel3.setSound(null, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                    }
                    sharedPreferencesW.edit().putString("message_channel_id", po4.a.a()).commit();
                    notificationManager.createNotificationChannel(notificationChannel3);
                }
            } catch (Throwable th6) {
                m2.e("MicroMsg.NewMsgNotificationHelper", "createNewMsgNotificationChannel log error : " + th6.getMessage(), null);
            }
            NotificationChannel notificationChannel4 = new NotificationChannel("reminder_channel_id", context2.getString(R.string.hbg), 2);
            notificationChannel4.setDescription(context2.getString(R.string.hbf));
            notificationManager.createNotificationChannel(notificationChannel4);
            if (!ho.b.o()) {
                NotificationChannel notificationChannel5 = new NotificationChannel("message_dnd_mode_channel_id", context2.getString(R.string.hb7), 4);
                notificationChannel5.setDescription(context2.getString(R.string.hb6));
                notificationChannel5.enableLights(true);
                notificationChannel5.setLightColor(-16711936);
                notificationChannel5.enableVibration(false);
                notificationChannel5.setSound(null, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                notificationManager.createNotificationChannel(notificationChannel5);
            }
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    Context context3 = a3.f181960a;
                    NotificationManager notificationManager2 = (NotificationManager) context3.getSystemService(NotificationManager.class);
                    NotificationChannel notificationChannel6 = notificationManager2.getNotificationChannel(po4.b.a());
                    Uri sound = notificationChannel6 != null ? notificationChannel6.getSound() : null;
                    Uri uriB = i1.b(context3, r6.j(new File(vj0.b.Y() + "app_ringtone/phonering.mp3")));
                    StringBuilder sb6 = new StringBuilder("checkResetVoipSilentChannel originSound:");
                    sb6.append(sound != null ? sound.toString() : "null");
                    m2.j("MicroMsg.PluginNotification", sb6.toString(), null);
                    if (notificationChannel6 == null || !uriB.equals(sound)) {
                        m2.j("MicroMsg.PluginNotification", "silent channel not valid! try reset to:" + uriB.toString(), null);
                        boolean zShouldVibrate = notificationChannel6 == null || notificationChannel6.shouldVibrate();
                        NotificationChannel notificationChannel7 = notificationManager2.getNotificationChannel("voip_notify_channel_new_id");
                        if (notificationChannel7 != null) {
                            zShouldVibrate = notificationChannel7.shouldVibrate();
                        }
                        notificationManager2.deleteNotificationChannel("voip_channel_new_id");
                        notificationManager2.deleteNotificationChannel("voip_notify_channel_new_id");
                        notificationManager2.deleteNotificationChannel(po4.b.a());
                        String str = "voip_norify_channel_silent" + System.currentTimeMillis();
                        r4.H("mmkv_gpu_info").putString("channel_id", str);
                        NotificationChannel notificationChannel8 = new NotificationChannel(str, context3.getString(R.string.hc2), 4);
                        notificationChannel8.setDescription(context3.getString(R.string.hc1));
                        notificationChannel8.enableLights(true);
                        notificationChannel8.setLightColor(-16711936);
                        notificationChannel8.enableVibration(zShouldVibrate);
                        notificationChannel8.setLockscreenVisibility(0);
                        notificationChannel8.setSound(uriB, null);
                        notificationManager2.createNotificationChannel(notificationChannel8);
                        m2.j("MicroMsg.PluginNotification", "reset silent channel to " + str + ", set vibration to " + zShouldVibrate, null);
                    }
                }
            } catch (Exception e18) {
                m2.e("MicroMsg.PluginNotification", "checkResetVoipSilentChannel error:" + e18.getLocalizedMessage(), null);
            }
        }
    }
}
