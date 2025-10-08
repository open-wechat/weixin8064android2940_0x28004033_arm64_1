package ql;

import android.app.Notification;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.io.File;
import vn.v1;

/* loaded from: classes9.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public int f337857a = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public int a(Context context, boolean z16, boolean z17, Notification notification, String str) {
        int i16;
        boolean z18;
        boolean z19;
        boolean z26;
        int i17;
        Notification notification2 = notification;
        int i18 = 1;
        boolean z27 = true;
        if (eo.h.c(26)) {
            if (notification2 == null) {
                notification2 = new Notification();
            }
            m2.j("MicroMsg.NotificationDefaults", "begin initDefaults, isNeedSound: %B, isNeedShake: %B, n.defaults: %d, n.vibrate: %s, n.sound: %s", Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(notification2.defaults), z.a(notification2.vibrate), notification2.sound);
            if (z17) {
                notification2.vibrate = x8.f182600b;
            }
            if (z16) {
                Pair pairH = ho.l.h();
                String str2 = (String) pairH.second;
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                if (audioManager == null ? false : audioManager.isWiredHeadsetOn()) {
                    notification2.sound = null;
                } else if (str2 != null) {
                    notification2.sound = ((Boolean) pairH.first).booleanValue() ? i1.b(context, r6.j(new File((String) pairH.second))) : Uri.parse(str2);
                }
                i18 = 0;
            } else {
                i18 = 0;
            }
            m2.j("MicroMsg.NotificationDefaults", "end initDefaults, defaults: %d, n.vibrate: %s, n.sound: %s", Integer.valueOf(i18), z.a(notification2.vibrate), notification2.sound);
            this.f337857a = i18;
            return i18;
        }
        m2.j("MicroMsg.NotificationDefaults", "begin initDefaults, isNeedSound: %B, isNeedShake: %B, n.defaults: %d, n.vibrate: %s, n.sound: %s", Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(notification2.defaults), notification2.vibrate, notification2.sound);
        if (z16) {
            AudioManager audioManager2 = (AudioManager) context.getSystemService("audio");
            if (audioManager2 == null ? false : audioManager2.isWiredHeadsetOn()) {
                z18 = true;
                i16 = 0;
            } else {
                i16 = 1;
                z18 = false;
            }
        } else {
            i16 = 0;
            z18 = false;
        }
        if (z17) {
            i16 |= 2;
        }
        Pair pairH2 = ho.l.h();
        String str3 = (String) pairH2.second;
        boolean z28 = x8.f182599a;
        boolean z29 = v1.f384945m.f384867m != 2;
        if (z29) {
            if (((i16 & 2) > 0) == true) {
                i16 &= -3;
                x8.L1(context, true);
                z19 = true;
            } else {
                z19 = false;
            }
            if (!((i16 & 1) > 0) == true || z18) {
                z26 = false;
            } else {
                i16 &= -2;
                (n.f337878c ? n.f337877b : n.f337876a).a(str3, false, ((Boolean) pairH2.first).booleanValue());
                z26 = true;
            }
        } else {
            z19 = false;
            z26 = false;
        }
        if (z18) {
            i17 = i16 & (-2);
            (n.f337878c ? n.f337877b : n.f337876a).a(str3, false, ((Boolean) pairH2.first).booleanValue());
        } else {
            if (((i16 & 1) <= 0 ? 0 : 1) != 0 && str3 != null) {
                i16 &= -2;
                notification2.sound = ((Boolean) pairH2.first).booleanValue() ? i1.b(context, r6.j(new File((String) pairH2.second))) : Uri.parse(str3);
            }
            i17 = i16;
            z27 = z26;
        }
        this.f337857a = i17;
        m2.j("MicroMsg.NotificationDefaults", "end initDefaults, n.defaults: %d, n.vibrate: %s, n.sound: %s, soundUri: %s, headset&Play: %B, SrvDeviceInfo.mCommonInfo.mmnotify is Enable: %B, isMMShake: %B, isMMPlaySound: %B", Integer.valueOf(notification2.defaults), z.a(notification2.vibrate), notification2.sound, str3, Boolean.valueOf(z18), Boolean.valueOf(z29), Boolean.valueOf(z19), Boolean.valueOf(z27));
        return this.f337857a;
    }
}
