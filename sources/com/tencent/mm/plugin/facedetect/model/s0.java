package com.tencent.mm.plugin.facedetect.model;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import android.util.Base64;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import nt0.l8;

/* loaded from: classes6.dex */
public abstract class s0 {
    public static boolean a(Activity activity) {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(activity, "android.permission.CAMERA", 16, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.FaceUtils", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new c4(), activity);
        return zA;
    }

    public static boolean b(Activity activity) {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zD = pp4.u.d(activity, "android.permission.CAMERA", true);
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zD2 = pp4.u.d(activity, "android.permission.RECORD_AUDIO", true);
        boolean z16 = x8.f182599a;
        ArrayList arrayList = new ArrayList();
        if (!zD) {
            arrayList.add("android.permission.CAMERA");
        }
        if (!zD2) {
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        if (zD && zD2) {
            return true;
        }
        m2.j("MicroMsg.FaceUtils", "hy: above 23 and no permission. requesting...", null);
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(activity, (String[]) arrayList.toArray(new String[arrayList.size()]), 23, null, null);
        return false;
    }

    public static boolean c(boolean z16) {
        boolean z17;
        String strConcat = h().concat("/");
        String[] strArr = {"net1_18.rpnmodel", "net1_18_bin.rpnproto", "net2_36.rpnmodel", "net2_36_bin.rpnproto"};
        String[] strArr2 = {"align.rpdm", "align.stb", "align_bin.rpdc", "eye.rpdm", "eye_bin.rpdc"};
        String[] strArr3 = {"rotBasis.bin"};
        int i16 = 0;
        while (true) {
            if (i16 >= 4) {
                z17 = true;
                break;
            }
            String str = strArr[i16];
            String str2 = strConcat + str;
            String str3 = "detector/" + str;
            if (!w6.k(str2)) {
                if (!e(str2, "face_detect/" + str3).booleanValue()) {
                    z17 = false;
                    break;
                }
            }
            i16++;
        }
        int i17 = 0;
        while (true) {
            if (i17 >= 5) {
                break;
            }
            String str4 = strArr2[i17];
            String str5 = strConcat + str4;
            String str6 = "ufa/" + str4;
            if (!w6.k(str5)) {
                if (!e(str5, "face_detect/" + str6).booleanValue()) {
                    z17 = false;
                    break;
                }
            }
            i17++;
        }
        String str7 = strArr3[0];
        String str8 = "poseest/" + str7;
        String str9 = strConcat + str7;
        if (!w6.k(str9)) {
            if (!e(str9, "face_detect/" + str8).booleanValue()) {
                z17 = false;
            }
        }
        String strG = g();
        String strConcat2 = h().concat("/ufat.bin");
        if (x8.K0(strG) || x8.K0(strConcat2)) {
            m2.s("MicroMsg.FaceUtils", "hy: not valid model path. start ", null);
            return false;
        }
        z7 z7VarA = z7.a(strG);
        String str10 = z7VarA.f199965f;
        if (str10 != null) {
            String strK = e8.k(str10, false, false);
            if (!str10.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z7 z7VarA2 = z7.a(strConcat2);
        String str11 = z7VarA2.f199965f;
        if (str11 != null) {
            String strK2 = e8.k(str11, false, false);
            if (!str11.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) && !k(0)) {
            m2.e("MicroMsg.FaceUtils", "hy: no detect model in storage and sdcard", null);
            z17 = false;
        }
        z2 z2VarO2 = b3Var.o(z7VarA2, null);
        if ((!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) || k(1)) {
            return z17;
        }
        m2.e("MicroMsg.FaceUtils", "hy: no alignment model in storage and sdcard", null);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00b7 A[Catch: Exception -> 0x00bf, TRY_ENTER, TryCatch #1 {Exception -> 0x00bf, blocks: (B:102:0x0090, B:120:0x00b7, B:122:0x00bc), top: B:135:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00bc A[Catch: Exception -> 0x00bf, TRY_LEAVE, TryCatch #1 {Exception -> 0x00bf, blocks: (B:102:0x0090, B:120:0x00b7, B:122:0x00bc), top: B:135:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00c8 A[Catch: Exception -> 0x00cb, TRY_LEAVE, TryCatch #4 {Exception -> 0x00cb, blocks: (B:126:0x00c3, B:128:0x00c8), top: B:136:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(android.content.Context r11, java.lang.String r12, java.lang.String r13) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "copyFileFromAssets src: %s, dst: %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r12, r13}
            java.lang.String r2 = "MicroMsg.FaceUtils"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            if (r0 != 0) goto Lcc
            if (r11 != 0) goto L15
            goto Lcc
        L15:
            r0 = 0
            r1 = 0
            java.lang.String r3 = com.tencent.mm.vfs.w6.s(r13)     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lac
            com.tencent.mm.vfs.w6.v(r3)     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lac
            com.tencent.mm.vfs.z7 r13 = com.tencent.mm.vfs.z7.a(r13)     // Catch: java.lang.Throwable -> La3 java.lang.Exception -> La6
            java.lang.String r3 = r13.f199965f
            if (r3 == 0) goto L3f
            java.lang.String r7 = com.tencent.mm.vfs.e8.k(r3, r0, r0)     // Catch: java.lang.Throwable -> La3 java.lang.Exception -> La6
            boolean r3 = r3.equals(r7)     // Catch: java.lang.Throwable -> La3 java.lang.Exception -> La6
            if (r3 != 0) goto L3f
            com.tencent.mm.vfs.z7 r3 = new com.tencent.mm.vfs.z7     // Catch: java.lang.Throwable -> La3 java.lang.Exception -> La6
            java.lang.String r5 = r13.f199963d     // Catch: java.lang.Throwable -> La3 java.lang.Exception -> La6
            java.lang.String r6 = r13.f199964e     // Catch: java.lang.Throwable -> La3 java.lang.Exception -> La6
            java.lang.String r8 = r13.f199966g     // Catch: java.lang.Throwable -> La3 java.lang.Exception -> La6
            java.lang.String r9 = r13.f199967h     // Catch: java.lang.Throwable -> La3 java.lang.Exception -> La6
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> La3 java.lang.Exception -> La6
            r13 = r3
        L3f:
            android.content.res.AssetManager r11 = r11.getAssets()     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lac
            java.io.InputStream r11 = r11.open(r12)     // Catch: java.lang.Throwable -> La9 java.lang.Exception -> Lac
            com.tencent.mm.vfs.b3 r3 = com.tencent.mm.vfs.a3.f199467a     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            com.tencent.mm.vfs.z2 r3 = r3.o(r13, r1)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            java.io.OutputStream r1 = com.tencent.mm.vfs.w6.J(r13, r3, r0)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
        L55:
            int r5 = r11.read(r4)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            r6 = -1
            if (r5 == r6) goto L60
            r1.write(r4, r0, r5)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            goto L55
        L60:
            r1.flush()     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            java.lang.String r4 = "copyFileFromAssets %s successfully, file len: %d"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            r5[r0] = r12     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            com.tencent.mm.vfs.b3 r12 = com.tencent.mm.vfs.a3.f199467a     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            com.tencent.mm.vfs.z2 r12 = r12.o(r13, r3)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            boolean r13 = r12.a()     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            r6 = 0
            if (r13 != 0) goto L79
            goto L86
        L79:
            com.tencent.mm.vfs.q2 r13 = r12.f199952a     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            java.lang.String r12 = r12.f199953b     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            com.tencent.mm.vfs.x1 r12 = r13.m(r12)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            if (r12 != 0) goto L84
            goto L86
        L84:
            long r6 = r12.f199919c     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
        L86:
            java.lang.Long r12 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            r13 = 1
            r5[r13] = r12     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r5)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L99
            r11.close()     // Catch: java.lang.Exception -> Lbf
            r1.close()     // Catch: java.lang.Exception -> Lbf
            goto Lbf
        L97:
            r12 = move-exception
            goto L9b
        L99:
            r12 = move-exception
            goto L9f
        L9b:
            r10 = r1
            r1 = r11
            r11 = r10
            goto Lc1
        L9f:
            r10 = r1
            r1 = r11
            r11 = r10
            goto Lae
        La3:
            r11 = move-exception
            r12 = r11
            goto Laa
        La6:
            r11 = move-exception
            r12 = r11
            goto Lad
        La9:
            r12 = move-exception
        Laa:
            r11 = r1
            goto Lc1
        Lac:
            r12 = move-exception
        Lad:
            r11 = r1
        Lae:
            java.lang.String r13 = "copyFileFromAssets exception"
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> Lc0
            com.tencent.mm.sdk.platformtools.m2.n(r2, r12, r13, r0)     // Catch: java.lang.Throwable -> Lc0
            if (r1 == 0) goto Lba
            r1.close()     // Catch: java.lang.Exception -> Lbf
        Lba:
            if (r11 == 0) goto Lbf
            r11.close()     // Catch: java.lang.Exception -> Lbf
        Lbf:
            return
        Lc0:
            r12 = move-exception
        Lc1:
            if (r1 == 0) goto Lc6
            r1.close()     // Catch: java.lang.Exception -> Lcb
        Lc6:
            if (r11 == 0) goto Lcb
            r11.close()     // Catch: java.lang.Exception -> Lcb
        Lcb:
            throw r12
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.facedetect.model.s0.d(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public static Boolean e(String str, String str2) throws Throwable {
        m2.j("MicroMsg.FaceUtils", "SDPath: " + str + " assetPath: " + str2, null);
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).getClass();
        byte[] bArr = com.tencent.mm.plugin.expansions.i0.f94206a;
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        d(com.tencent.mm.sdk.platformtools.a3.f181960a, str2, str);
        return Boolean.valueOf(w6.k(str));
    }

    public static String f(String str) {
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(", ");
        sb6.append(str);
        return rj.k.g(sb6.toString().getBytes());
    }

    public static String g() {
        return h().concat("/ufdmtcc.bin");
    }

    public static String h() {
        String str = vj0.b.Y() + "face_detect";
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            m2.j("MicroMsg.FaceUtils", "hy: face dir not exist. mk dir", null);
            z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        return str;
    }

    public static Bitmap i(String str) throws Throwable {
        try {
            if (x8.K0(str)) {
                m2.j("MicroMsg.FaceUtils", "hy: username is null or nil. return", null);
                return null;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(a.f94448a);
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
            String string = sb6.toString();
            z7 z7VarA = z7.a(string);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                m2.s("MicroMsg.FaceUtils", "hy: no last file. return", null);
                return null;
            }
            byte[] bArrO = w6.O(string, 0, -1);
            if (bArrO == null) {
                m2.s("MicroMsg.FaceUtils", "hy: nothing in file", null);
                return null;
            }
            byte[] bArrA = r0.a(bArrO, j(str));
            if (bArrA.length > 0) {
                return BitmapFactory.decodeByteArray(bArrA, 0, bArrA.length);
            }
            m2.s("MicroMsg.FaceUtils", "hy: decrypt err. return null", null);
            return null;
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceUtils", e16, "hy: err in encrypt", new Object[0]);
            return null;
        }
    }

    public static String j(String str) {
        return Base64.encodeToString((str + str.hashCode()).getBytes(), 0);
    }

    public static boolean k(int i16) {
        String strG = "";
        String strA = i16 != 0 ? i16 != 1 ? "" : l8.f314322c.a("LAST_LOGIN_FACE_MODEL_SDCARD_PATH_ALIGNMENT", "") : l8.f314322c.a("LAST_LOGIN_FACE_MODEL_SDCARD_PATH_DETECT", "");
        if (x8.K0(strA)) {
            m2.s("MicroMsg.FaceUtils", "hy: no such path for type: %d", Integer.valueOf(i16));
            return false;
        }
        z7 z7VarA = z7.a(strA);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            m2.e("MicroMsg.FaceUtils", "originFile file not exist", null);
            return false;
        }
        r6 r6Var = new r6(i16 != 0 ? i16 != 1 ? "" : h().concat("/ufat.bin") : g());
        if (r6Var.m()) {
            r6Var.l();
        }
        if (i16 == 0) {
            strG = g();
        } else if (i16 == 1) {
            strG = h().concat("/ufat.bin");
        }
        w6.c(strA, strG);
        return true;
    }

    public static void l(byte[] bArr, String str) {
        try {
            w6.T(str, bArr, 0, bArr.length);
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceUtils", e16, "hy: err in save debug jpeg", new Object[0]);
        }
    }

    public static Bitmap m(Context context, String str, Bitmap bitmap) throws Throwable {
        long j16;
        boolean z16;
        boolean z17;
        Bitmap bitmap2;
        long j17;
        Bitmap bitmapI;
        int[] iArr;
        boolean z18;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (bitmap == null) {
            j16 = jCurrentTimeMillis;
            bitmapI = null;
            z17 = true;
            z16 = false;
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.1f), Math.round(bitmap.getHeight() * 0.1f), false);
            Bitmap.Config config = bitmapCreateScaledBitmap.getConfig();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Boolean.TRUE);
            arrayList.add(config);
            Collections.reverse(arrayList);
            ie0.a.d(bitmapCreateScaledBitmap, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/model/FaceBlurUtil", "fastblur", "(Landroid/graphics/Bitmap;FI)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
            ie0.a.e(bitmapCreateScaledBitmap, bitmapCopy, "com/tencent/mm/plugin/facedetect/model/FaceBlurUtil", "fastblur", "(Landroid/graphics/Bitmap;FI)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            int width = bitmapCopy.getWidth();
            int height = bitmapCopy.getHeight();
            int i16 = width * height;
            int[] iArr2 = new int[i16];
            m2.e("pix", width + " " + height + " " + i16, null);
            String str2 = " ";
            int i17 = i16;
            bitmapCopy.getPixels(iArr2, 0, width, 0, 0, width, height);
            int i18 = width + (-1);
            int i19 = height + (-1);
            int[] iArr3 = new int[i17];
            int[] iArr4 = new int[i17];
            int[] iArr5 = new int[i17];
            int[] iArr6 = new int[Math.max(width, height)];
            j16 = jCurrentTimeMillis;
            int[] iArr7 = new int[246016];
            int i26 = 0;
            for (int i27 = 246016; i26 < i27; i27 = 246016) {
                iArr7[i26] = i26 / 961;
                i26++;
            }
            int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 61, 3);
            int i28 = 0;
            int i29 = 0;
            int i36 = 0;
            while (true) {
                Bitmap bitmap3 = bitmapCopy;
                if (i28 >= height) {
                    int[] iArr9 = iArr7;
                    String str3 = str2;
                    int i37 = i17;
                    int i38 = 0;
                    while (i38 < width) {
                        int i39 = (-30) * width;
                        if (!r.a(jCurrentTimeMillis2)) {
                            int i46 = height;
                            int[] iArr10 = iArr6;
                            int i47 = -30;
                            int i48 = 0;
                            int i49 = 0;
                            int i56 = 0;
                            int i57 = 0;
                            int i58 = 0;
                            int i59 = 0;
                            int i66 = 0;
                            int i67 = 0;
                            int i68 = 0;
                            for (int i69 = 30; i47 <= i69; i69 = 30) {
                                int iMax = Math.max(0, i39) + i38;
                                int[] iArr11 = iArr8[i47 + 30];
                                iArr11[0] = iArr3[iMax];
                                iArr11[1] = iArr4[iMax];
                                iArr11[2] = iArr5[iMax];
                                int iAbs = 31 - Math.abs(i47);
                                i48 += iArr3[iMax] * iAbs;
                                i49 += iArr4[iMax] * iAbs;
                                i56 += iArr5[iMax] * iAbs;
                                if (i47 > 0) {
                                    i66 += iArr11[0];
                                    i67 += iArr11[1];
                                    i68 += iArr11[2];
                                } else {
                                    i57 += iArr11[0];
                                    i58 += iArr11[1];
                                    i59 += iArr11[2];
                                }
                                if (i47 < i19) {
                                    i39 += width;
                                }
                                i47++;
                            }
                            if (!r.a(jCurrentTimeMillis2)) {
                                int i76 = i38;
                                height = i46;
                                int i77 = 0;
                                int i78 = 30;
                                while (i77 < height) {
                                    iArr2[i76] = (iArr2[i76] & (-16777216)) | (iArr9[i48] << 16) | (iArr9[i49] << 8) | iArr9[i56];
                                    int i79 = i48 - i57;
                                    int i86 = i49 - i58;
                                    int i87 = i56 - i59;
                                    int[] iArr12 = iArr8[((i78 - 30) + 61) % 61];
                                    int i88 = i57 - iArr12[0];
                                    int i89 = i58 - iArr12[1];
                                    int i96 = i59 - iArr12[2];
                                    if (i38 == 0) {
                                        j17 = jCurrentTimeMillis2;
                                        iArr10[i77] = Math.min(i77 + 31, i19) * width;
                                    } else {
                                        j17 = jCurrentTimeMillis2;
                                    }
                                    int i97 = iArr10[i77] + i38;
                                    int i98 = iArr3[i97];
                                    iArr12[0] = i98;
                                    int i99 = iArr4[i97];
                                    iArr12[1] = i99;
                                    int i100 = iArr5[i97];
                                    iArr12[2] = i100;
                                    int i101 = i66 + i98;
                                    int i102 = i67 + i99;
                                    int i103 = i68 + i100;
                                    i48 = i79 + i101;
                                    i49 = i86 + i102;
                                    i56 = i87 + i103;
                                    i78 = (i78 + 1) % 61;
                                    int[] iArr13 = iArr8[i78];
                                    int i104 = iArr13[0];
                                    i57 = i88 + i104;
                                    int i105 = iArr13[1];
                                    i58 = i89 + i105;
                                    int i106 = iArr13[2];
                                    i59 = i96 + i106;
                                    i66 = i101 - i104;
                                    i67 = i102 - i105;
                                    i68 = i103 - i106;
                                    i76 += width;
                                    i77++;
                                    jCurrentTimeMillis2 = j17;
                                }
                                i38++;
                                iArr6 = iArr10;
                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                            }
                        }
                    }
                    z16 = false;
                    z17 = true;
                    m2.e("pix", width + str3 + height + str3 + i37, null);
                    bitmap3.setPixels(iArr2, 0, width, 0, 0, width, height);
                    bitmap2 = bitmap3;
                } else {
                    if (r.a(jCurrentTimeMillis2)) {
                        break;
                    }
                    int i107 = i17;
                    int i108 = -30;
                    int i109 = 0;
                    int i110 = 0;
                    int i111 = 0;
                    int i112 = 0;
                    int i113 = 0;
                    int i114 = 0;
                    int i115 = 0;
                    int i116 = 0;
                    int i117 = 0;
                    for (int i118 = 30; i108 <= i118; i118 = 30) {
                        String str4 = str2;
                        int i119 = iArr2[i29 + Math.min(i18, Math.max(i108, 0))];
                        int[] iArr14 = iArr8[i108 + 30];
                        iArr14[0] = (i119 & 16711680) >> 16;
                        iArr14[1] = (i119 & 65280) >> 8;
                        iArr14[2] = i119 & 255;
                        int iAbs2 = 31 - Math.abs(i108);
                        int i120 = iArr14[0];
                        i109 += i120 * iAbs2;
                        int i121 = iArr14[1];
                        i110 += i121 * iAbs2;
                        int i122 = iArr14[2];
                        i111 += iAbs2 * i122;
                        if (i108 > 0) {
                            i115 += i120;
                            i116 += i121;
                            i117 += i122;
                        } else {
                            i112 += i120;
                            i113 += i121;
                            i114 += i122;
                        }
                        i108++;
                        str2 = str4;
                    }
                    String str5 = str2;
                    if (r.a(jCurrentTimeMillis2)) {
                        break;
                    }
                    int i123 = 0;
                    int i124 = 30;
                    while (i123 < width) {
                        iArr3[i29] = iArr7[i109];
                        iArr4[i29] = iArr7[i110];
                        iArr5[i29] = iArr7[i111];
                        int i125 = i109 - i112;
                        int i126 = i110 - i113;
                        int i127 = i111 - i114;
                        int[] iArr15 = iArr8[((i124 - 30) + 61) % 61];
                        int i128 = i112 - iArr15[0];
                        int i129 = i113 - iArr15[1];
                        int i130 = i114 - iArr15[2];
                        if (i28 == 0) {
                            iArr = iArr7;
                            iArr6[i123] = Math.min(i123 + 30 + 1, i18);
                        } else {
                            iArr = iArr7;
                        }
                        int i131 = iArr2[i36 + iArr6[i123]];
                        int i132 = (i131 & 16711680) >> 16;
                        iArr15[0] = i132;
                        int i133 = (i131 & 65280) >> 8;
                        iArr15[1] = i133;
                        int i134 = i131 & 255;
                        iArr15[2] = i134;
                        int i135 = i115 + i132;
                        int i136 = i116 + i133;
                        int i137 = i117 + i134;
                        i109 = i125 + i135;
                        i110 = i126 + i136;
                        i111 = i127 + i137;
                        i124 = (i124 + 1) % 61;
                        int[] iArr16 = iArr8[i124 % 61];
                        int i138 = iArr16[0];
                        i112 = i128 + i138;
                        int i139 = iArr16[1];
                        i113 = i129 + i139;
                        int i140 = iArr16[2];
                        i114 = i130 + i140;
                        i115 = i135 - i138;
                        i116 = i136 - i139;
                        i117 = i137 - i140;
                        i29++;
                        i123++;
                        iArr7 = iArr;
                    }
                    i36 += width;
                    i28++;
                    bitmapCopy = bitmap3;
                    i17 = i107;
                    str2 = str5;
                }
            }
            bitmap2 = null;
            z16 = false;
            z17 = true;
            bitmapI = bitmap2;
        }
        m2.j("MicroMsg.FaceUtils", "hy: blur using %d", Long.valueOf(System.currentTimeMillis() - j16));
        if (bitmapI == null) {
            m2.s("MicroMsg.FaceUtils", "hy: null on blur. use default", null);
            bitmapI = i(str);
            if (bitmapI == null) {
                bitmapI = com.tencent.mm.sdk.platformtools.x.X(R.drawable.c1r);
            }
            z18 = z16;
        } else {
            z18 = z17;
        }
        if (z18) {
            ((rd5.t0) rd5.t0.f344539d).p(new q0(bitmapI, str));
        }
        return bitmapI;
    }
}
