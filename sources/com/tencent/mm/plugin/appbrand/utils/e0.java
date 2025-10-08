package com.tencent.mm.plugin.appbrand.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* loaded from: classes4.dex */
public enum e0 {
    ;

    /* JADX WARN: Removed duplicated region for block: B:124:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x032f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r25, java.lang.String r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 867
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.e0.a(java.lang.String, java.lang.String, int, int, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.lang.String r24, int r25, int r26, android.graphics.Bitmap.CompressFormat r27, int r28, java.lang.String r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.e0.b(java.lang.String, int, int, android.graphics.Bitmap$CompressFormat, int, java.lang.String):boolean");
    }

    public static Bitmap c(String str, BitmapFactory.Options options) {
        System.currentTimeMillis();
        try {
            Bitmap bitmapB = com.tencent.mm.memory.o.c().b(str, options);
            System.currentTimeMillis();
            return bitmapB;
        } catch (OutOfMemoryError e16) {
            ((com.tencent.mm.feature.performance.c2) ((c70.h3) bv4.n0.c(c70.h3.class))).getClass();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandImgUtil", "%s", com.tencent.mm.plugin.performance.watchdogs.b0.A.g());
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandImgUtil", "OutOfMemoryError e " + e16.getMessage(), null);
            return null;
        }
    }

    public static e0 valueOf(String str) {
        s.e.a(Enum.valueOf(e0.class, str));
        return null;
    }
}
