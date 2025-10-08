package sn;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Intent;
import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.i;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public abstract class a {
    public static void a(AudioManager audioManager, int i16, int i17, int i18) {
        if (!h.c(24)) {
            audioManager.adjustStreamVolume(i16, i17, i18);
            return;
        }
        m2.j("MicroMsg.AudioAdaptNHelp", "adjustStreamVolume()", null);
        try {
            audioManager.adjustStreamVolume(i16, i17, i18);
        } catch (Exception e16) {
            m2.e("MicroMsg.AudioAdaptNHelp", "adjustStreamVolume() Exception: %s", e16.getMessage());
            b();
        }
    }

    public static void b() {
        boolean zIsNotificationPolicyAccessGranted = ((NotificationManager) i.a().getSystemService("notification")).isNotificationPolicyAccessGranted();
        m2.j("MicroMsg.AudioAdaptNHelp", "requestPermission() result:%s", Boolean.valueOf(zIsNotificationPolicyAccessGranted));
        if (zIsNotificationPolicyAccessGranted) {
            return;
        }
        try {
            Intent intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", i.a().getPackageName());
            Application applicationA = i.a();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(applicationA, arrayList.toArray(), "com/tencent/mm/compatible/audio/AudioAdaptNHelp", "requestPermission", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            applicationA.startActivity((Intent) arrayList.get(0));
            ie0.a.f(applicationA, "com/tencent/mm/compatible/audio/AudioAdaptNHelp", "requestPermission", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e16) {
            m2.e("MicroMsg.AudioAdaptNHelp", "requestPermission() Exception:%s", e16.getMessage());
        }
    }

    public static void c(AudioManager audioManager, int i16, int i17, int i18) {
        if (!h.c(24)) {
            audioManager.setStreamVolume(i16, i17, i18);
            return;
        }
        m2.j("MicroMsg.AudioAdaptNHelp", "setStreamVolume()", null);
        try {
            audioManager.setStreamVolume(i16, i17, i18);
        } catch (Exception e16) {
            m2.e("MicroMsg.AudioAdaptNHelp", "setStreamVolume() Exception:%s", e16.getMessage());
            b();
        }
    }
}
