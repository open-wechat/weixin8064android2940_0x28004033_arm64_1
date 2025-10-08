package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.media.AudioManager;

/* loaded from: classes10.dex */
public abstract class z5 {

    /* renamed from: a */
    public static boolean f182646a = true;

    public static boolean a(Context context) {
        if (!f182646a) {
            m2.j("MicroMsg.PlaySound", "skip isNotificationMuted check", null);
            return false;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return false;
        }
        int ringerMode = audioManager.getRingerMode();
        return ringerMode == 0 || ringerMode == 1 || audioManager.getStreamVolume(5) == 0;
    }

    public static void b(Context context, int i16) {
        h6.d(context, i16, b6.f181989d, false, null);
    }

    public static void c(Context context, int i16, x5 x5Var) {
        h6.d(context, i16, b6.f181989d, false, new w5(x5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.media.MediaPlayer d(android.content.Context r17, int r18, com.tencent.mm.sdk.platformtools.y5 r19, int r20, boolean r21, com.tencent.mm.sdk.platformtools.x5 r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.z5.d(android.content.Context, int, com.tencent.mm.sdk.platformtools.y5, int, boolean, com.tencent.mm.sdk.platformtools.x5):android.media.MediaPlayer");
    }

    public static void e(Context context, int i16) {
        if (a(context)) {
            m2.s("MicroMsg.PlaySound", "device in ringer mode mute, no need to play sound", null);
        } else {
            b(context, i16);
        }
    }
}
