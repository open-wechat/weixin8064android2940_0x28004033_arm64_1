package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public abstract class f7 {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0054 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #2 {, blocks: (B:90:0x0029, B:92:0x0044, B:100:0x0054), top: B:145:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x005a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.net.Uri a(android.content.Context r10, java.lang.String r11, android.net.Uri r12) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.f7.a(android.content.Context, java.lang.String, android.net.Uri):android.net.Uri");
    }

    public static Uri b(Context context, long j16, Uri uri) {
        if (uri == null) {
            return null;
        }
        if (MediaStore.Images.Media.EXTERNAL_CONTENT_URI.equals(uri) || MediaStore.Video.Media.EXTERNAL_CONTENT_URI.equals(uri) || MediaStore.Audio.Media.EXTERNAL_CONTENT_URI.equals(uri) || (Build.VERSION.SDK_INT >= 29 && (MediaStore.Downloads.EXTERNAL_CONTENT_URI.equals(uri) || MediaStore.Files.getContentUri("external").equals(uri)))) {
            return Uri.withAppendedPath(uri, String.valueOf(j16));
        }
        m2.s("MicroMsg.ScopedStorageUtil", "#pathToUri unsupported contentUri: " + uri, null);
        return null;
    }

    public static Uri c(Context context, Cursor cursor, String str, Uri uri) {
        if (!TextUtils.isEmpty(str) && uri != null) {
            if (!MediaStore.Images.Media.EXTERNAL_CONTENT_URI.equals(uri) && !MediaStore.Video.Media.EXTERNAL_CONTENT_URI.equals(uri) && !MediaStore.Audio.Media.EXTERNAL_CONTENT_URI.equals(uri) && (Build.VERSION.SDK_INT < 29 || (!MediaStore.Downloads.EXTERNAL_CONTENT_URI.equals(uri) && !MediaStore.Files.getContentUri("external").equals(uri)))) {
                m2.s("MicroMsg.ScopedStorageUtil", "#pathToUri unsupported contentUri: " + uri, null);
                return null;
            }
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        return Uri.withAppendedPath(uri, String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("_id"))));
                    }
                } catch (Throwable th6) {
                    m2.n("MicroMsg.ScopedStorageUtil", th6, "convert uri fail", new Object[0]);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:239:0x024a A[Catch: all -> 0x02ad, TryCatch #3 {all -> 0x02ad, blocks: (B:213:0x019b, B:215:0x01a5, B:218:0x01b3, B:219:0x01d7, B:221:0x01e3, B:237:0x023e, B:239:0x024a, B:241:0x0256, B:242:0x025b, B:252:0x028c, B:251:0x0288, B:261:0x029b, B:260:0x0298, B:262:0x029c, B:264:0x02a8, B:222:0x01f6, B:224:0x0202, B:226:0x0214, B:234:0x022f, B:227:0x0217, B:229:0x0220, B:230:0x0223, B:232:0x022b, B:246:0x026f, B:248:0x0279, B:250:0x0283, B:256:0x0292), top: B:296:0x019b, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x029c A[Catch: all -> 0x02ad, TryCatch #3 {all -> 0x02ad, blocks: (B:213:0x019b, B:215:0x01a5, B:218:0x01b3, B:219:0x01d7, B:221:0x01e3, B:237:0x023e, B:239:0x024a, B:241:0x0256, B:242:0x025b, B:252:0x028c, B:251:0x0288, B:261:0x029b, B:260:0x0298, B:262:0x029c, B:264:0x02a8, B:222:0x01f6, B:224:0x0202, B:226:0x0214, B:234:0x022f, B:227:0x0217, B:229:0x0220, B:230:0x0223, B:232:0x022b, B:246:0x026f, B:248:0x0279, B:250:0x0283, B:256:0x0292), top: B:296:0x019b, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(android.content.Context r17, java.lang.String r18, android.net.Uri r19, com.tencent.mm.sdk.platformtools.c7 r20) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.f7.d(android.content.Context, java.lang.String, android.net.Uri, com.tencent.mm.sdk.platformtools.c7):void");
    }
}
