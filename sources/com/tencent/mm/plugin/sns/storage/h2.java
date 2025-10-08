package com.tencent.mm.plugin.sns.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.text.TextUtils;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.gif.MMWXGFJNI;
import com.tencent.mm.plugin.sns.config.RCSnsUploadVideoThumbWxam;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.j84;
import wq4.t84;

/* loaded from: classes4.dex */
public class h2 extends ht4.q0 {

    /* renamed from: e */
    public static final String[] f156282e = {"CREATE TABLE IF NOT EXISTS SnsMedia ( local_id INTEGER PRIMARY KEY, seqId LONG, type INT, createTime LONG, userName VARCHAR(40), totallen INT, offset INT, local_flag INT, tmp_path TEXT, nums INT, try_times INT, StrId VARCHAR(40), upload_buf TEXT, reserved1 INT, reserved2 TEXT, reserved3 TEXT, reserved4 TEXT, reserved5 TEXT )", "CREATE INDEX IF NOT EXISTS serverSnsMediaTimeIndex ON SnsMedia ( createTime )"};

    /* renamed from: f */
    public static int f156283f = 0;

    /* renamed from: g */
    public static int f156284g = 0;

    /* renamed from: d */
    public final ht4.i0 f156285d;

    static {
        new Point();
    }

    public h2(ht4.i0 i0Var) {
        this.f156285d = i0Var;
    }

    public static boolean D2(BitmapFactory.Options options) {
        SnsMethodCalculate.markStartTimeMs("isJpeg", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (options == null) {
            SnsMethodCalculate.markEndTimeMs("isJpeg", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
        String str = options.outMimeType;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("isJpeg", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.indexOf("jpg") >= 0) {
            SnsMethodCalculate.markEndTimeMs("isJpeg", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return true;
        }
        if (lowerCase.indexOf("jpeg") >= 0) {
            SnsMethodCalculate.markEndTimeMs("isJpeg", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isJpeg", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return false;
    }

    public static void F3(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("saveUserCommentExifInterface", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (fz3.d.f234378a.s()) {
            com.tencent.mm.sdk.platformtools.x.H0(com.tencent.mm.sdk.platformtools.x.T(str), str2);
        }
        SnsMethodCalculate.markEndTimeMs("saveUserCommentExifInterface", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
    }

    public static boolean G0(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("convertImg2WxamWithoutZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.snsMediaStorage", "convertImg2WxamWithoutZip >> origPath: %s destPath: %s", str, str2);
            Bitmap bitmapB = ew3.a.b(str, null, 0.0f);
            if (bitmapB == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.snsMediaStorage", "convertImg2WxamWithoutZip error.fileExist:%b origPath:%s", Boolean.valueOf(w6.k(str)), str);
                SnsMethodCalculate.markEndTimeMs("convertImg2WxamWithoutZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
                return false;
            }
            byte[] bArrQ0 = q0(bitmapB);
            byte[] bArrM1 = M1(str);
            bitmapB.recycle();
            boolean z16 = ((nt1.z) bv4.n0.c(nt1.z.class)).Ba(bArrQ0, str, str2, bitmapB.getWidth(), bitmapB.getHeight(), bitmapB.getWidth(), bitmapB.getHeight(), 2, 0, bArrM1) == 0;
            SnsMethodCalculate.markEndTimeMs("convertImg2WxamWithoutZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return z16;
        } catch (OutOfMemoryError unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.snsMediaStorage", "convertImg2WxamWithoutZip origPath:%s OutOfMemoryError! rollback", str);
            SnsMethodCalculate.markEndTimeMs("convertImg2WxamWithoutZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
    }

    public static Bitmap G1(String str) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("decodeBitmapWithSize", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
        int i16 = optionsJ0.outWidth;
        int i17 = optionsJ0.outHeight;
        int i18 = TAVPlayer.VIDEO_PLAYER_HEIGHT;
        int i19 = i16 >= i17 ? 960 : 640;
        if (i16 >= i17) {
            i18 = 640;
        }
        Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(str, Math.min(i18, optionsJ0.outHeight), Math.min(i19, i16), false);
        if (bitmapO == null) {
            SnsMethodCalculate.markEndTimeMs("decodeBitmapWithSize", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return null;
        }
        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapO, Exif.fromFile(str).getOrientationInDegree());
        SnsMethodCalculate.markEndTimeMs("decodeBitmapWithSize", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return bitmapS0;
    }

    public static boolean H2(BitmapFactory.Options options) {
        SnsMethodCalculate.markStartTimeMs("isSysSupportedPic", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (options == null) {
            SnsMethodCalculate.markEndTimeMs("isSysSupportedPic", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
        String str = options.outMimeType;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("isSysSupportedPic", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.indexOf("jpg") >= 0) {
            SnsMethodCalculate.markEndTimeMs("isSysSupportedPic", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return true;
        }
        if (lowerCase.indexOf("jpeg") >= 0) {
            SnsMethodCalculate.markEndTimeMs("isSysSupportedPic", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return true;
        }
        if (lowerCase.indexOf("png") >= 0) {
            SnsMethodCalculate.markEndTimeMs("isSysSupportedPic", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isSysSupportedPic", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return false;
    }

    public static boolean J2() {
        SnsMethodCalculate.markStartTimeMs("isUseHevcUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if ("hevc".equals(yy0.o1.Q)) {
            SnsMethodCalculate.markEndTimeMs("isUseHevcUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return true;
        }
        if (((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ca()) {
            boolean zJd = l4.Jd();
            SnsMethodCalculate.markEndTimeMs("isUseHevcUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return zJd;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.snsMediaStorage", "isUseHevcUpload: hevc not support", null);
        SnsMethodCalculate.markEndTimeMs("isUseHevcUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return false;
    }

    public static byte[] M1(String str) {
        SnsMethodCalculate.markStartTimeMs("getImageAigcData", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (!fz3.d.f234378a.s()) {
            byte[] bArr = new byte[0];
            SnsMethodCalculate.markEndTimeMs("getImageAigcData", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return bArr;
        }
        String strI = w6.i(str, false);
        if (strI == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.snsMediaStorage", "getImageAigcData get realPathError %s", str);
            byte[] bArr2 = new byte[0];
            SnsMethodCalculate.markEndTimeMs("getImageAigcData", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return bArr2;
        }
        ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).getClass();
        byte[] bArrNativeGetAigcInfoFromFile = MMWXGFJNI.nativeGetAigcInfoFromFile(strI);
        if (bArrNativeGetAigcInfoFromFile == null) {
            bArrNativeGetAigcInfoFromFile = new byte[0];
        }
        SnsMethodCalculate.markEndTimeMs("getImageAigcData", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return bArrNativeGetAigcInfoFromFile;
    }

    public static boolean N2() {
        SnsMethodCalculate.markStartTimeMs("isUseWebp", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        boolean zSa = ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).sa(64);
        SnsMethodCalculate.markEndTimeMs("isUseWebp", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return zSa;
    }

    public static boolean O0(Bitmap bitmap, String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("convertImg2WxamZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.snsMediaStorage", "convertImg2WxamZip >> origPath: %s destPath: %s", str, str2);
            boolean z16 = ((nt1.z) bv4.n0.c(nt1.z.class)).Ba(q0(bitmap), str, str2, bitmap.getWidth(), bitmap.getHeight(), i16, i17, 2, 0, M1(str)) == 0;
            SnsMethodCalculate.markEndTimeMs("convertImg2WxamZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return z16;
        } catch (OutOfMemoryError unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.snsMediaStorage", "convertImg2WxamZip bmp OutOfMemoryError! rollback", null);
            SnsMethodCalculate.markEndTimeMs("convertImg2WxamZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0377  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean R0(java.lang.String r24, java.lang.String r25, java.lang.String r26) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.h2.R0(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static boolean S0(String str, String str2, String str3, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("createPic", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        boolean zD1 = d1(str, str2, str3, z16, 0, 0);
        SnsMethodCalculate.markEndTimeMs("createPic", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return zD1;
    }

    public static boolean W2() {
        SnsMethodCalculate.markStartTimeMs("isUseWxamUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        boolean z16 = true;
        if ("wxam".equals(yy0.o1.Q)) {
            SnsMethodCalculate.markEndTimeMs("isUseWxamUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return true;
        }
        int i16 = l4.Y;
        SnsMethodCalculate.markStartTimeMs("isUploadUseWxamImg", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).Ca()) {
            SnsMethodCalculate.markEndTimeMs("isUploadUseWxamImg", "com.tencent.mm.plugin.sns.model.SnsCore");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "isUploadUseWxamImg: hevc not support", null);
            SnsMethodCalculate.markEndTimeMs("isUploadUseWxamImg", "com.tencent.mm.plugin.sns.model.SnsCore");
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("isUseWxamUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return z16;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r6v4 ??), method size: 2695
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public static boolean d1(java.lang.String r34, java.lang.String r35, java.lang.String r36, boolean r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 2695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.h2.d1(java.lang.String, java.lang.String, java.lang.String, boolean, int, int):boolean");
    }

    public static Bitmap e0(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("addWhiteBackgroundToBitmap", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (bitmap == null) {
            SnsMethodCalculate.markEndTimeMs("addWhiteBackgroundToBitmap", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("isAddWhiteBgToTransparentImg", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_add_white_bg_to_transparent_img, true));
        SnsMethodCalculate.markEndTimeMs("isAddWhiteBgToTransparentImg", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (!boolValueOf.booleanValue()) {
            SnsMethodCalculate.markEndTimeMs("addWhiteBackgroundToBitmap", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return bitmap;
        }
        if (!bitmap.hasAlpha()) {
            SnsMethodCalculate.markEndTimeMs("addWhiteBackgroundToBitmap", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/SnsMediaStorage", "addWhiteBackgroundToBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/storage/SnsMediaStorage", "addWhiteBackgroundToBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        SnsMethodCalculate.markEndTimeMs("addWhiteBackgroundToBitmap", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e1(java.lang.String r27, java.lang.String r28, java.lang.String r29, float r30) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.h2.e1(java.lang.String, java.lang.String, java.lang.String, float):boolean");
    }

    public static boolean g1(String str, int i16, int i17, Bitmap.CompressFormat compressFormat, int i18, String str2, String str3, boolean z16, boolean z17) throws IOException {
        int i19;
        int i26;
        SnsMethodCalculate.markStartTimeMs("createThumbNail", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
        if (optionsJ0 == null || (i19 = optionsJ0.outWidth) <= 0 || (i26 = optionsJ0.outHeight) <= 0) {
            SnsMethodCalculate.markEndTimeMs("createThumbNail", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
        boolean zM1 = m1(optionsJ0, str, i19, i26, i16, i17, compressFormat, i18, str2, str3, z16, z17);
        SnsMethodCalculate.markEndTimeMs("createThumbNail", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return zM1;
    }

    public static boolean i3() {
        SnsMethodCalculate.markStartTimeMs("isUseWxpcUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if ("wxpc".equals(yy0.o1.Q)) {
            SnsMethodCalculate.markEndTimeMs("isUseWxpcUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return true;
        }
        boolean zKd = l4.Kd();
        SnsMethodCalculate.markEndTimeMs("isUseWxpcUpload", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return zKd;
    }

    public static boolean k3(String str) throws Throwable {
        InputStream inputStreamF;
        SnsMethodCalculate.markStartTimeMs("isWebp", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        InputStream inputStream = null;
        try {
            inputStreamF = w6.F(str);
        } catch (Exception unused) {
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.graphics.e.g(inputStreamF, null, options);
            if (options.outMimeType.toLowerCase().indexOf("webp") >= 0) {
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (IOException unused2) {
                    }
                }
                SnsMethodCalculate.markEndTimeMs("isWebp", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
                return true;
            }
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused3) {
                }
            }
            SnsMethodCalculate.markEndTimeMs("isWebp", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        } catch (Exception unused4) {
            inputStream = inputStreamF;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused5) {
                }
            }
            SnsMethodCalculate.markEndTimeMs("isWebp", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        } catch (Throwable th7) {
            th = th7;
            inputStream = inputStreamF;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused6) {
                }
            }
            SnsMethodCalculate.markEndTimeMs("isWebp", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x02a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m1(android.graphics.BitmapFactory.Options r33, java.lang.String r34, int r35, int r36, int r37, int r38, android.graphics.Bitmap.CompressFormat r39, int r40, java.lang.String r41, java.lang.String r42, boolean r43, boolean r44) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 710
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.h2.m1(android.graphics.BitmapFactory$Options, java.lang.String, int, int, int, int, android.graphics.Bitmap$CompressFormat, int, java.lang.String, java.lang.String, boolean, boolean):boolean");
    }

    public static boolean m3(BitmapFactory.Options options) {
        SnsMethodCalculate.markStartTimeMs("isWxam", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (options == null) {
            SnsMethodCalculate.markEndTimeMs("isWxam", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
        String str = options.outMimeType;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("isWxam", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
        if (str.toLowerCase().indexOf("wxam") >= 0) {
            SnsMethodCalculate.markEndTimeMs("isWxam", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isWxam", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return false;
    }

    public static boolean p3(String str) throws Throwable {
        Throwable th6;
        InputStream inputStreamF;
        SnsMethodCalculate.markStartTimeMs("isWxam", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        InputStream inputStream = null;
        try {
            inputStreamF = w6.F(str);
        } catch (Exception unused) {
        } catch (Throwable th7) {
            th6 = th7;
            inputStreamF = null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.graphics.e.g(inputStreamF, null, options);
            boolean zM3 = m3(options);
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused2) {
                }
            }
            SnsMethodCalculate.markEndTimeMs("isWxam", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return zM3;
        } catch (Exception unused3) {
            inputStream = inputStreamF;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused4) {
                }
            }
            SnsMethodCalculate.markEndTimeMs("isWxam", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        } catch (Throwable th8) {
            th6 = th8;
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused5) {
                }
            }
            SnsMethodCalculate.markEndTimeMs("isWxam", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            throw th6;
        }
    }

    public static byte[] q0(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("bitmap2RgbA", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (bitmap == null) {
            SnsMethodCalculate.markEndTimeMs("bitmap2RgbA", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return null;
        }
        Bitmap bitmapE0 = e0(bitmap);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapE0.getByteCount());
        bitmapE0.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        SnsMethodCalculate.markEndTimeMs("bitmap2RgbA", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return bArrArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x0289 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean r1(android.graphics.BitmapFactory.Options r20, java.lang.String r21, int r22, int r23, int r24, android.graphics.Bitmap.CompressFormat r25, int r26, java.lang.String r27, java.lang.String r28, boolean r29, boolean r30) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 687
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.h2.r1(android.graphics.BitmapFactory$Options, java.lang.String, int, int, int, android.graphics.Bitmap$CompressFormat, int, java.lang.String, java.lang.String, boolean, boolean):boolean");
    }

    public static void t0(String str) {
        SnsMethodCalculate.markStartTimeMs("checkWxamThumbTransform", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        fz3.d dVar = fz3.d.f234378a;
        SnsMethodCalculate.markStartTimeMs("enableUploadVideoThumbWxam", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        RCSnsUploadVideoThumbWxam rCSnsUploadVideoThumbWxam = new RCSnsUploadVideoThumbWxam();
        int iG = v55.c1.f378898a.g(rCSnsUploadVideoThumbWxam);
        boolean z16 = true;
        if (iG != 2 && (iG == 3 || 1 != ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(rCSnsUploadVideoThumbWxam))) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("enableUploadVideoThumbWxam", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("checkWxamThumbTransform", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        } else {
            G0(str, str);
            SnsMethodCalculate.markEndTimeMs("checkWxamThumbTransform", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0228 A[Catch: Exception -> 0x02b7, OutOfMemoryError -> 0x02bd, TRY_LEAVE, TryCatch #5 {Exception -> 0x02b7, OutOfMemoryError -> 0x02bd, blocks: (B:161:0x021e, B:163:0x0228, B:157:0x0176, B:159:0x0192, B:160:0x01ac, B:156:0x016f), top: B:198:0x016f }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean v1(java.lang.String r29, java.lang.String r30, java.lang.String r31, float r32) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.h2.v1(java.lang.String, java.lang.String, java.lang.String, float):boolean");
    }

    public static boolean x0(Bitmap bitmap, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("convertImg2WxamWithoutZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.snsMediaStorage", "convertImg2WxamWithoutZip >> origPath: %s destPath: %s", str, str2);
            boolean z16 = ((nt1.z) bv4.n0.c(nt1.z.class)).Ba(q0(bitmap), str, str2, bitmap.getWidth(), bitmap.getHeight(), bitmap.getWidth(), bitmap.getHeight(), 2, 0, M1(str)) == 0;
            SnsMethodCalculate.markEndTimeMs("convertImg2WxamWithoutZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return z16;
        } catch (OutOfMemoryError unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.snsMediaStorage", "convertImg2WxamWithoutZip bmp OutOfMemoryError! rollback", null);
            SnsMethodCalculate.markEndTimeMs("convertImg2WxamWithoutZip", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return false;
        }
    }

    public boolean C3(String str, g2 g2Var) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("replaceMediaByStrId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        Cursor cursorK = this.f156285d.k("SnsMedia", null, "StrId=?", new String[]{"" + str}, null, null, null, 2);
        boolean zMoveToFirst = cursorK.moveToFirst();
        boolean z17 = false;
        ht4.i0 i0Var = this.f156285d;
        if (zMoveToFirst) {
            cursorK.close();
            SnsMethodCalculate.markStartTimeMs("insertMedia", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            if (g2Var == null) {
                SnsMethodCalculate.markEndTimeMs("insertMedia", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            } else {
                z16 = ((int) i0Var.c("SnsMedia", "local_id", g2Var.b())) != -1;
                SnsMethodCalculate.markEndTimeMs("insertMedia", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
                z17 = z16;
            }
            SnsMethodCalculate.markEndTimeMs("replaceMediaByStrId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return z17;
        }
        cursorK.close();
        SnsMethodCalculate.markStartTimeMs("updateMediaByStrId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        ContentValues contentValuesB = g2Var.b();
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(str);
        z16 = i0Var.e("SnsMedia", contentValuesB, "StrId=?", new String[]{sb6.toString()}) > 0;
        SnsMethodCalculate.markEndTimeMs("updateMediaByStrId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        SnsMethodCalculate.markEndTimeMs("replaceMediaByStrId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final pw3.u0 I3(pw3.u0 u0Var, String str) throws IOException {
        int orientationInDegree;
        String str2 = "setImageExtInfo failed: ";
        SnsMethodCalculate.markStartTimeMs("setImageExtInfo", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        int i16 = 0;
        InputStream inputStreamF = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                inputStreamF = w6.F(str);
                if (!inputStreamF.markSupported()) {
                    inputStreamF = new BufferedInputStream(inputStreamF);
                }
                inputStreamF.mark(1048576);
                com.tencent.mm.sdk.platformtools.x.F(str, options);
                inputStreamF.reset();
                Exif exif = new Exif();
                exif.parseFromStream(inputStreamF);
                orientationInDegree = exif.getOrientationInDegree();
                try {
                    if (orientationInDegree == 90 || orientationInDegree == 270) {
                        orientationInDegree = options.outWidth;
                        str2 = options.outHeight;
                    } else {
                        orientationInDegree = options.outHeight;
                        str2 = options.outWidth;
                    }
                    i16 = str2;
                } catch (Exception e16) {
                    e = e16;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.snsMediaStorage", e, str2 + str, new Object[i16]);
                    if (inputStreamF != null) {
                        inputStreamF.close();
                    }
                    u0Var.f331571g = i16;
                    u0Var.f331572h = orientationInDegree;
                    u0Var.f331573i = (int) w6.l(str);
                    SnsMethodCalculate.markEndTimeMs("setImageExtInfo", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
                    return u0Var;
                }
            } catch (Exception e17) {
                e = e17;
                orientationInDegree = 0;
            }
            try {
                inputStreamF.close();
            } catch (IOException unused) {
            }
            u0Var.f331571g = i16;
            u0Var.f331572h = orientationInDegree;
            u0Var.f331573i = (int) w6.l(str);
            SnsMethodCalculate.markEndTimeMs("setImageExtInfo", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return u0Var;
        } catch (Throwable th6) {
            if (0 != 0) {
                try {
                    inputStreamF.close();
                } catch (IOException unused2) {
                }
            }
            SnsMethodCalculate.markEndTimeMs("setImageExtInfo", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            throw th6;
        }
    }

    public g2 J1(long j16) {
        SnsMethodCalculate.markStartTimeMs("getByMediaLocalId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        g2 g2Var = new g2();
        Cursor cursorK = this.f156285d.k("SnsMedia", null, "local_id=?", new String[]{"" + j16}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            cursorK.close();
            SnsMethodCalculate.markEndTimeMs("getByMediaLocalId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return null;
        }
        g2Var.a(cursorK);
        cursorK.close();
        SnsMethodCalculate.markEndTimeMs("getByMediaLocalId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return g2Var;
    }

    public g2 K1(String str) {
        SnsMethodCalculate.markStartTimeMs("getByStrId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        g2 g2Var = new g2();
        Cursor cursorK = this.f156285d.k("SnsMedia", null, "StrId=?", new String[]{"" + str}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            cursorK.close();
            SnsMethodCalculate.markEndTimeMs("getByStrId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return null;
        }
        g2Var.a(cursorK);
        cursorK.close();
        SnsMethodCalculate.markEndTimeMs("getByStrId", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return g2Var;
    }

    public void P3(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setScreenSize", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        f156283f = i16;
        f156284g = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.snsMediaStorage", "SCREEN %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("setScreenSize", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
    }

    public String X1(String str) throws NoSuchAlgorithmException {
        String str2;
        SnsMethodCalculate.markStartTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        String str3 = "";
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return "";
        }
        String strG = rj.k.g(str.getBytes());
        if (strG.length() >= 1) {
            str2 = strG.charAt(0) + "/";
        } else {
            str2 = "";
        }
        if (strG.length() >= 2) {
            str3 = strG.charAt(1) + "/";
        }
        String str4 = l4.ga() + str2 + str3;
        SnsMethodCalculate.markEndTimeMs("getMediaPath", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return str4;
    }

    public int X3(int i16, g2 g2Var) {
        SnsMethodCalculate.markStartTimeMs("updateMediaByLocal", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        int iE = this.f156285d.e("SnsMedia", g2Var.b(), "local_id=?", new String[]{"" + i16});
        SnsMethodCalculate.markEndTimeMs("updateMediaByLocal", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return iE;
    }

    public int c2() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (oj.Q()) {
            i16 = f156283f;
        } else {
            i16 = f156283f;
            int i17 = f156284g;
            if (i16 > i17) {
                i16 = i17;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return i16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x01f4, code lost:
    
        r24 = r5;
        r22 = r11;
        r25 = r12;
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int i2(pw3.u0 r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2132
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.h2.i2(pw3.u0):int");
    }

    public List o2(List list) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("insertElment", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        LinkedList linkedList = new LinkedList();
        if (list == null || list.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("insertElment", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pw3.u0 u0Var = (pw3.u0) it.next();
            int iI2 = i2(u0Var);
            if (iI2 == -1) {
                SnsMethodCalculate.markEndTimeMs("insertElment", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
                return null;
            }
            pw3.u0 u0Var2 = new pw3.u0(iI2, u0Var.f331569e);
            u0Var2.f331572h = u0Var.f331572h;
            u0Var2.f331571g = u0Var.f331571g;
            u0Var2.f331573i = u0Var.f331573i;
            u0Var2.f331581q = u0Var.f331581q;
            u0Var2.f331582r = u0Var.f331582r;
            u0Var2.f331585u = u0Var.f331585u;
            u0Var2.f331583s = u0Var.f331583s;
            u0Var2.f331584t = u0Var.f331584t;
            u0Var2.f331586v = u0Var.f331586v;
            linkedList.add(u0Var2);
        }
        SnsMethodCalculate.markEndTimeMs("insertElment", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return linkedList;
    }

    public final void s0(String str) throws IOException {
        SnsMethodCalculate.markStartTimeMs("checkAndResizeThumb", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        fz3.d dVar = fz3.d.f234378a;
        SnsMethodCalculate.markStartTimeMs("enableVideoThumbSizeCheck", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_video_thumb_resize, false);
        SnsMethodCalculate.markEndTimeMs("enableVideoThumbSizeCheck", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        if (!w6.k(str)) {
            SnsMethodCalculate.markEndTimeMs("checkAndResizeThumb", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return;
        }
        if (!zNa) {
            SnsMethodCalculate.markEndTimeMs("checkAndResizeThumb", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return;
        }
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
        if (optionsJ0 == null) {
            SnsMethodCalculate.markEndTimeMs("checkAndResizeThumb", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return;
        }
        int iMin = Math.min(optionsJ0.outWidth, optionsJ0.outHeight);
        if (iMin <= 288) {
            SnsMethodCalculate.markEndTimeMs("checkAndResizeThumb", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
            return;
        }
        float f16 = (288 * 1.0f) / iMin;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.snsMediaStorage", "checkAndResizeThumb1 origin size:[%d %d] ratio:%f", Integer.valueOf(optionsJ0.outWidth), Integer.valueOf(optionsJ0.outHeight), Float.valueOf(f16));
        Bitmap bitmapB0 = com.tencent.mm.sdk.platformtools.x.B0(com.tencent.mm.sdk.platformtools.x.d0(str), f16, f16, true);
        if (bitmapB0 != null) {
            try {
                long jL = w6.l(str);
                com.tencent.mm.sdk.platformtools.x.z0(bitmapB0, 70, Bitmap.CompressFormat.JPEG, str, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.snsMediaStorage", "checkAndResizeThumb change size:%d to:size:%d", Long.valueOf(jL), Long.valueOf(w6.l(str)));
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.snsMediaStorage", e16, "checkAndResizeThumb error", new Object[0]);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkAndResizeThumb", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
    }

    public pw3.u0 v2(pw3.u0 u0Var, String str, String str2, String str3, String str4) {
        SnsMethodCalculate.markStartTimeMs("insertSight", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        g2 g2Var = new g2();
        long jI1 = (int) x8.i1();
        SnsMethodCalculate.markStartTimeMs("setCreateTime", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        g2Var.f156270e = jI1;
        SnsMethodCalculate.markEndTimeMs("setCreateTime", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i16 = u0Var.f331569e;
        SnsMethodCalculate.markStartTimeMs("setType", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        g2Var.f156268c = i16;
        SnsMethodCalculate.markEndTimeMs("setType", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        if (u0Var.f331580p != 7) {
            s0(str2);
        }
        t0(str2);
        t84 t84Var = new t84();
        t84Var.f410555f = u0Var.f331568d;
        t84Var.f410554e = u0Var.f331567c;
        t84Var.f410563q = u0Var.f331574j;
        t84Var.f410564r = u0Var.f331575k;
        t84Var.f410557h = 0;
        t84Var.f410556g = new j84();
        t84Var.f410559m = 0;
        t84Var.f410561o = u0Var.f331576l;
        t84Var.f410553d = u0Var.f331566b;
        t84Var.f410560n = 2;
        t84Var.f410566t = str;
        t84Var.f410567u = str2;
        t84Var.f410569w = u0Var.f331578n;
        try {
            g2Var.m(t84Var.toByteArray());
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.snsMediaStorage", "uploadInfo to byteArray error", null);
        }
        SnsMethodCalculate.markStartTimeMs("setUpload", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i17 = g2Var.f156274i | 4;
        SnsMethodCalculate.markStartTimeMs("setLocalFlag", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        g2Var.f156274i = i17;
        SnsMethodCalculate.markEndTimeMs("setLocalFlag", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        SnsMethodCalculate.markEndTimeMs("setUpload", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int iC = (int) this.f156285d.c("SnsMedia", "local_id", g2Var.b());
        String str5 = "Locall_path" + iC;
        String strZ = pw3.x0.Z(str5);
        String strD0 = pw3.x0.d0(str5);
        String strE0 = pw3.x0.e0(str5);
        String strB0 = pw3.x0.b0(str5);
        String strX1 = X1(str5);
        w6.v(strX1);
        w6.c(str2, strX1 + strZ);
        w6.c(str2, strX1 + strD0);
        w6.c(str2, strX1 + strE0);
        w6.c(str, strX1 + strB0);
        w6.c(str2, z04.c.f440988a.a() + strD0);
        t84Var.f410566t = strX1 + strB0;
        t84Var.f410567u = strX1 + strD0;
        t84Var.f410569w = u0Var.f331578n;
        try {
            g2Var.m(t84Var.toByteArray());
        } catch (Exception unused2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.snsMediaStorage", "uploadInfo to byteArray error", null);
        }
        g2Var.l(str5);
        SnsMethodCalculate.markStartTimeMs("setHasCdnUrl", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            SnsMethodCalculate.markEndTimeMs("setHasCdnUrl", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        } else {
            j84 j84Var = new j84();
            j84Var.f402166e = 1;
            j84Var.f402165d = str3;
            t84Var.f410556g = j84Var;
            t84Var.f410560n = 0;
            t84Var.A = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).fa(str);
            if (!x8.K0(str4)) {
                j84 j84Var2 = new j84();
                j84Var2.f402166e = 1;
                j84Var2.f402165d = str4;
                t84Var.f410558i.add(j84Var2);
            }
            try {
                g2Var.m(t84Var.toByteArray());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.snsMediaStorage", e16, "", new Object[0]);
            }
            g2Var.n();
            SnsMethodCalculate.markEndTimeMs("setHasCdnUrl", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        }
        X3(iC, g2Var);
        I3(u0Var, t84Var.f410567u);
        u0Var.f331570f = iC;
        SnsMethodCalculate.markEndTimeMs("insertSight", "com.tencent.mm.plugin.sns.storage.SnsMediaStorage");
        return u0Var;
    }
}
