package com.tencent.mm.plugin.performance.watchdogs;

import c70.s3;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class a0 {
    public static boolean a(s3 s3Var, boolean z16) {
        if (s3Var.f19905z <= 1024000) {
            return false;
        }
        if (!z16) {
            return true;
        }
        z.GLOBAL.f144361n++;
        if (!s3Var.f19890k ? s3Var.f19887h : s3Var.f19888i) {
            z.BACKGROUND.f144361n++;
            String str = s3Var.f19886g;
            if (str != null && (str.contains("default") || s3Var.f19886g.contains("LauncherUI"))) {
                z.LAUNCHER_BACKGROUND.f144361n++;
            }
        } else {
            z.FOREGROUND.f144361n++;
        }
        Iterator it = ((ArrayList) z.a(s3Var.f19886g)).iterator();
        while (it.hasNext()) {
            ((z) it.next()).f144361n++;
        }
        return true;
    }

    public static boolean b(s3 s3Var, boolean z16) {
        if (s3Var.f19895p - s3Var.f19896q <= 262144000) {
            return false;
        }
        if (!z16) {
            return true;
        }
        z.GLOBAL.f144356f++;
        if (!s3Var.f19890k ? s3Var.f19887h : s3Var.f19888i) {
            z.BACKGROUND.f144356f++;
            String str = s3Var.f19886g;
            if (str != null && (str.contains("default") || s3Var.f19886g.contains("LauncherUI"))) {
                z.LAUNCHER_BACKGROUND.f144356f++;
            }
        } else {
            z.FOREGROUND.f144356f++;
        }
        Iterator it = ((ArrayList) z.a(s3Var.f19886g)).iterator();
        while (it.hasNext()) {
            ((z) it.next()).f144356f++;
        }
        return true;
    }

    public static boolean c(s3 s3Var, boolean z16) {
        if (s3Var.f19893n <= 524288000) {
            return false;
        }
        if (!z16) {
            return true;
        }
        z.GLOBAL.f144357g++;
        if (!s3Var.f19890k ? s3Var.f19887h : s3Var.f19888i) {
            z.BACKGROUND.f144357g++;
            String str = s3Var.f19886g;
            if (str != null && (str.contains("default") || s3Var.f19886g.contains("LauncherUI"))) {
                z.LAUNCHER_BACKGROUND.f144357g++;
            }
        } else {
            z.FOREGROUND.f144357g++;
        }
        Iterator it = ((ArrayList) z.a(s3Var.f19886g)).iterator();
        while (it.hasNext()) {
            ((z) it.next()).f144357g++;
        }
        return true;
    }

    public static boolean d(s3 s3Var, boolean z16) {
        if (s3Var.A <= 2097152) {
            return false;
        }
        if (!z16) {
            return true;
        }
        z.GLOBAL.f144360m++;
        if (!s3Var.f19890k ? s3Var.f19887h : s3Var.f19888i) {
            z.BACKGROUND.f144360m++;
            String str = s3Var.f19886g;
            if (str != null && (str.contains("default") || s3Var.f19886g.contains("LauncherUI"))) {
                z.LAUNCHER_BACKGROUND.f144360m++;
            }
        } else {
            z.FOREGROUND.f144360m++;
        }
        Iterator it = ((ArrayList) z.a(s3Var.f19886g)).iterator();
        while (it.hasNext()) {
            ((z) it.next()).f144360m++;
        }
        return true;
    }

    public static boolean e(s3 s3Var, boolean z16) {
        if (s3Var.f19904y <= 1024000) {
            return false;
        }
        if (!z16) {
            return true;
        }
        z.GLOBAL.f144359i++;
        if (!s3Var.f19890k ? s3Var.f19887h : s3Var.f19888i) {
            z.BACKGROUND.f144359i++;
            String str = s3Var.f19886g;
            if (str != null && (str.contains("default") || s3Var.f19886g.contains("LauncherUI"))) {
                z.LAUNCHER_BACKGROUND.f144359i++;
            }
        } else {
            z.FOREGROUND.f144359i++;
        }
        Iterator it = ((ArrayList) z.a(s3Var.f19886g)).iterator();
        while (it.hasNext()) {
            ((z) it.next()).f144359i++;
        }
        return true;
    }

    public static boolean f(s3 s3Var, boolean z16) {
        if (com.tencent.mm.sdk.platformtools.z.f182626k || s3Var.f19884e <= 3879731.2d) {
            return false;
        }
        if (!z16) {
            return true;
        }
        z.GLOBAL.f144358h++;
        if (!s3Var.f19890k ? s3Var.f19887h : s3Var.f19888i) {
            z.BACKGROUND.f144358h++;
            String str = s3Var.f19886g;
            if (str != null && (str.contains("default") || s3Var.f19886g.contains("LauncherUI"))) {
                z.LAUNCHER_BACKGROUND.f144358h++;
            }
        } else {
            z.FOREGROUND.f144358h++;
        }
        Iterator it = ((ArrayList) z.a(s3Var.f19886g)).iterator();
        while (it.hasNext()) {
            ((z) it.next()).f144358h++;
        }
        return true;
    }

    public static int g(int i16) {
        return i16 < 102400 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 42 : 2 : i16 < 204800 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 43 : 3 : i16 < 307200 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 44 : 4 : i16 < 409600 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 45 : 5 : i16 < 512000 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 46 : 6 : i16 < 614400 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 47 : 7 : i16 < 716800 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 48 : 8 : i16 < 819200 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 49 : 9 : i16 < 921600 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 50 : 10 : i16 < 1024000 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 51 : 11 : i16 < 1126400 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 52 : 12 : i16 < 1228800 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 53 : 13 : i16 < 1331200 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 54 : 14 : i16 < 1433600 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 55 : 15 : com.tencent.mm.sdk.platformtools.z.f182626k ? 56 : 16;
    }

    public static void h(int i16, long j16, long j17, long j18, long j19, long j26, String str, int i17, long j27, long j28, long j29, long j36, String str2, String str3, String str4, String str5, long j37, String str6, JSONObject jSONObject) {
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr = new Object[22];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = com.tencent.mm.app.z.f51272c;
        objArr[2] = Long.valueOf(j16);
        objArr[3] = Long.valueOf(j17);
        objArr[4] = Long.valueOf(j18);
        objArr[5] = Long.valueOf(j19);
        objArr[6] = Long.valueOf(j26);
        objArr[7] = str;
        objArr[8] = Integer.valueOf(i17);
        objArr[9] = Long.valueOf(j27);
        objArr[10] = Long.valueOf(j28);
        objArr[11] = Integer.valueOf(com.tencent.mm.sdk.platformtools.z.f182626k ? 1 : 2);
        objArr[12] = Long.valueOf(j29);
        objArr[13] = Long.valueOf(j36);
        objArr[14] = str2;
        objArr[15] = str3;
        objArr[16] = str4;
        objArr[17] = str5;
        objArr[18] = Long.valueOf(j37);
        objArr[19] = str6;
        objArr[20] = com.tencent.mm.sdk.platformtools.z.f182620e;
        objArr[21] = jSONObject != null ? jSONObject.toString().replace(',', ';') : "";
        fVar.c(20731, objArr);
    }

    public static void i(s3 s3Var, boolean z16) {
        int i16 = a3.m() ? 1462 : a3.v() ? 1463 : -1;
        if (i16 <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IDKey(i16, 0, 1));
        arrayList.add(new IDKey(i16, z16 ? 1 : 2, 1));
        long j16 = s3Var.f19895p - s3Var.f19896q;
        IDKey iDKey = new IDKey();
        iDKey.SetID(i16);
        iDKey.SetValue(1L);
        if (j16 < 52428800) {
            iDKey.SetKey(z16 ? 3 : 16);
        } else if (j16 < DownloadHelper.SAVE_LENGTH) {
            iDKey.SetKey(z16 ? 4 : 17);
        } else if (j16 < 209715200) {
            iDKey.SetKey(z16 ? 5 : 18);
        } else if (j16 < 314572800) {
            iDKey.SetKey(z16 ? 6 : 19);
        } else if (j16 < 419430400) {
            iDKey.SetKey(z16 ? 7 : 20);
        } else if (j16 < 524288000) {
            iDKey.SetKey(z16 ? 8 : 21);
        } else if (j16 < 629145600) {
            iDKey.SetKey(z16 ? 9 : 22);
        } else if (j16 < 734003200) {
            iDKey.SetKey(z16 ? 10 : 23);
        } else if (j16 < 838860800) {
            iDKey.SetKey(z16 ? 11 : 24);
        } else if (j16 < 943718400) {
            iDKey.SetKey(z16 ? 12 : 25);
        } else if (j16 < 1048576000) {
            iDKey.SetKey(z16 ? 13 : 26);
        } else {
            iDKey.SetKey(z16 ? 14 : 27);
        }
        arrayList.add(iDKey);
        long j17 = s3Var.f19893n;
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(i16);
        iDKey2.SetValue(1L);
        if (j17 < DownloadHelper.SAVE_LENGTH) {
            iDKey2.SetKey(z16 ? 55 : 69);
        } else if (j17 < 209715200) {
            iDKey2.SetKey(z16 ? 56 : 70);
        } else if (j17 < 314572800) {
            iDKey2.SetKey(z16 ? 57 : 71);
        } else if (j17 < 419430400) {
            iDKey2.SetKey(z16 ? 58 : 72);
        } else if (j17 < 524288000) {
            iDKey2.SetKey(z16 ? 59 : 73);
        } else if (j17 < 629145600) {
            iDKey2.SetKey(z16 ? 60 : 74);
        } else if (j17 < 734003200) {
            iDKey2.SetKey(z16 ? 61 : 75);
        } else if (j17 < 838860800) {
            iDKey2.SetKey(z16 ? 62 : 76);
        } else if (j17 < 943718400) {
            iDKey2.SetKey(z16 ? 63 : 77);
        } else if (j17 < 1048576000) {
            iDKey2.SetKey(z16 ? 64 : 78);
        } else {
            iDKey2.SetKey(z16 ? 65 : 79);
        }
        arrayList.add(iDKey2);
        if (!com.tencent.mm.sdk.platformtools.z.f182626k) {
            IDKey iDKey3 = new IDKey();
            iDKey3.SetID(i16);
            iDKey3.SetValue(1L);
            long j18 = s3Var.f19884e;
            double d16 = j18;
            if (d16 < 1572864.0d) {
                iDKey3.SetKey(z16 ? 111 : 118);
            } else if (j18 < 2097152) {
                iDKey3.SetKey(z16 ? 112 : 119);
            } else if (d16 < 2621440.0d) {
                iDKey3.SetKey(z16 ? 113 : 120);
            } else if (j18 < 3145728) {
                iDKey3.SetKey(z16 ? 114 : 121);
            } else if (d16 < 3670016.0d) {
                iDKey3.SetKey(z16 ? 115 : 122);
            } else {
                iDKey3.SetKey(z16 ? 116 : 123);
            }
            arrayList.add(iDKey3);
        }
        IDKey iDKey4 = new IDKey();
        iDKey4.SetID(i16);
        iDKey4.SetValue(1L);
        int i17 = s3Var.f19904y;
        if (i17 < 102400) {
            iDKey4.SetKey(z16 ? 139 : ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS);
        } else if (i17 < 204800) {
            iDKey4.SetKey(z16 ? 140 : 154);
        } else if (i17 < 307200) {
            iDKey4.SetKey(z16 ? 141 : 155);
        } else if (i17 < 409600) {
            iDKey4.SetKey(z16 ? TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS : 156);
        } else if (i17 < 512000) {
            iDKey4.SetKey(z16 ? TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER : 157);
        } else if (i17 < 614400) {
            iDKey4.SetKey(z16 ? 144 : 158);
        } else if (i17 < 716800) {
            iDKey4.SetKey(z16 ? 145 : com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX);
        } else if (i17 < 819200) {
            iDKey4.SetKey(z16 ? 146 : 160);
        } else if (i17 < 921600) {
            iDKey4.SetKey(z16 ? 147 : 161);
        } else if (i17 < 1024000) {
            iDKey4.SetKey(z16 ? 148 : 162);
        } else {
            iDKey4.SetKey(z16 ? u1.CTRL_INDEX : 163);
        }
        arrayList.add(iDKey4);
        ql3.f.INSTANCE.b(arrayList, false);
    }
}
