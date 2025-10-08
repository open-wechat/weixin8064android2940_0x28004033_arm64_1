package com.tencent.mm.sdk.platformtools;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.Vibrator;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.TouchDelegate;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mapsdk.internal.rv;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.Character;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public abstract class x8 {

    /* renamed from: a */
    public static boolean f182599a;

    /* renamed from: b */
    public static final long[] f182600b = {300, 200, 300, 200};

    /* renamed from: c */
    public static final long[] f182601c = {300, 50, 300, 50};

    /* renamed from: d */
    public static final BigInteger f182602d;

    /* renamed from: e */
    public static final char[] f182603e;

    /* renamed from: f */
    public static final String[] f182604f;

    /* renamed from: g */
    public static final Set f182605g;

    /* renamed from: h */
    public static HashSet f182606h;

    /* renamed from: i */
    public static long f182607i;

    /* renamed from: j */
    public static final String[] f182608j;

    /* renamed from: k */
    public static final String[] f182609k;

    static {
        TimeZone.getTimeZone("GMT");
        f182602d = BigInteger.ONE.shiftLeft(64);
        f182603e = new char[]{'<', '>', '\"', '\'', '&', '\r', '\n', ' ', '\t'};
        f182604f = new String[]{"&lt;", "&gt;", "&quot;", "&apos;", "&amp;", "&#x0D;", "&#x0A;", "&#x20;", "&#x09;"};
        f182605g = new HashSet();
        f182607i = 0L;
        f182608j = new String[]{ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LONGITUDE_REF, ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_DEVICE_SETTING_DESCRIPTION, ExifInterface.TAG_DATETIME, "CameraOwnerName", ExifInterface.TAG_MODEL, ExifInterface.TAG_MAKE};
        f182609k = new String[]{ExifInterface.TAG_GPS_DEST_LONGITUDE, ExifInterface.TAG_GPS_DEST_LONGITUDE_REF};
    }

    public static String A(String str) {
        if (str == null) {
            str = "";
        }
        return str.length() <= 16 ? rj.k.g(str.getBytes()) : rj.k.g(str.substring(0, 16).getBytes());
    }

    public static boolean A0(String str) {
        if (K0(str)) {
            return false;
        }
        return Pattern.compile("[\\u4e00-\\u9fa5]+").matcher(str).find();
    }

    public static double A1(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            if (str != null) {
                m2.e("MicroMsg.Util", "parseDouble error ".concat(str), null);
            }
            return 0.0d;
        }
    }

    public static long B() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        } catch (Exception e16) {
            m2.e("MicroMsg.Util", "getDataAvailableSize exception:%s", e16.getMessage());
            return 0L;
        }
    }

    public static boolean B0(long j16, long j17) {
        return j16 == j17;
    }

    public static float B1(String str) {
        try {
            return Float.parseFloat(str);
        } catch (Exception unused) {
            if (str != null) {
                m2.e("MicroMsg.Util", "parseFloat error ".concat(str), null);
            }
            return 0.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String C(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "_data"
            java.lang.String[] r4 = new java.lang.String[]{r1}
            android.content.ContentResolver r2 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r7 = 0
            r3 = r9
            r5 = r10
            r6 = r11
            android.database.Cursor r8 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            if (r8 == 0) goto L51
            boolean r10 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4f
            if (r10 == 0) goto L51
            int r10 = r8.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4f
            r11 = -1
            if (r10 != r11) goto L33
            java.lang.String r10 = "MicroMsg.Util"
            java.lang.String r11 = "getDataColumn : columnIdx is -1, column with columnName = _data does not exist"
            com.tencent.mm.sdk.platformtools.m2.e(r10, r11, r0)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4f
            r8.close()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4f
            r8.close()
            return r0
        L33:
            java.lang.String r10 = r8.getString(r10)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4f
            java.lang.String r11 = "media"
            java.lang.String r0 = r9.getAuthority()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4f
            boolean r11 = r11.equals(r0)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4f
            if (r11 == 0) goto L48
            com.tencent.mm.sdk.platformtools.q8 r11 = com.tencent.mm.sdk.platformtools.q8.f182454a     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4f
            r11.a(r9, r10)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4f
        L48:
            r8.close()
            return r10
        L4c:
            r9 = move-exception
            r0 = r8
            goto L78
        L4f:
            r0 = r8
            goto L59
        L51:
            if (r8 == 0) goto L56
            r8.close()
        L56:
            return r0
        L57:
            r9 = move-exception
            goto L78
        L59:
            java.lang.String r8 = r9.getPath()     // Catch: java.lang.Throwable -> L57
            r9 = 24
            boolean r9 = eo.h.c(r9)     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L70
            java.lang.String r9 = "external_files"
            java.lang.String r10 = ""
            java.lang.String r8 = r8.replace(r9, r10)     // Catch: java.lang.Throwable -> L76
            goto L70
        L6e:
            r9 = r8
            goto L78
        L70:
            if (r0 == 0) goto L75
            r0.close()
        L75:
            return r8
        L76:
            r8 = move-exception
            goto L6e
        L78:
            if (r0 == 0) goto L7d
            r0.close()
        L7d:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x8.C(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    public static boolean C0(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int C1(String str) {
        return D1(str, 0);
    }

    public static long D(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.totalMem / 1073741824;
        } catch (Throwable unused) {
            m2.e("MicroMsg.Util", "getDeviceTotalMem error", null);
            return 0L;
        }
    }

    public static boolean D0(String str, String str2) {
        if (K0(str) && K0(str2)) {
            return true;
        }
        if (K0(str) && !K0(str2)) {
            return false;
        }
        if (K0(str) || !K0(str2)) {
            return str.equals(str2);
        }
        return false;
    }

    public static int D1(String str, int i16) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e16) {
            if (f182599a || str == null) {
                return i16;
            }
            m2.e("MicroMsg.Util", "parserInt error ".concat(str), null);
            if (Math.random() >= 0.01d) {
                return i16;
            }
            m2.n("MicroMsg.Util", e16, "parserInt error", new Object[0]);
            return i16;
        }
    }

    public static final String E(String str) {
        if (K0(str)) {
            return null;
        }
        return Uri.parse(str).getHost();
    }

    public static boolean E0(String str) {
        if (K0(str)) {
            return true;
        }
        try {
            return S0(new File(com.tencent.mm.vfs.w6.i(str, false)).getCanonicalPath());
        } catch (IOException e16) {
            m2.n("MicroMsg.Util", e16, "[-] Fail to resolve canonical path of %s", str);
            return false;
        } catch (NullPointerException e17) {
            m2.n("MicroMsg.Util", e17, "[-] Fail to resolve canonical path of %s", str);
            return false;
        }
    }

    public static long E1(String str) {
        return F1(str, 0L);
    }

    public static double F(String str, double d16) {
        if (str == null) {
            return d16;
        }
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return d16;
        }
    }

    public static boolean F0(String str) {
        if (f182606h == null) {
            HashSet hashSet = new HashSet();
            f182606h = hashSet;
            hashSet.add("h264");
            f182606h.add("h26l");
            f182606h.add("264");
            f182606h.add("avc");
            f182606h.add("mov");
            f182606h.add("mp4");
            f182606h.add("m4a");
            f182606h.add("3gp");
            f182606h.add("3g2");
            f182606h.add("mj2");
            f182606h.add("m4v");
            f182606h.add("swf");
            f182606h.add("vob");
            f182606h.add("mpg");
            f182606h.add("rmvb");
        }
        return f182606h.contains(str);
    }

    public static long F1(String str, long j16) {
        try {
            return Long.parseLong(str);
        } catch (Exception e16) {
            if (f182599a || str == null) {
                return j16;
            }
            m2.e("MicroMsg.Util", "parseLong error ".concat(str), null);
            if (Math.random() >= 0.01d) {
                return j16;
            }
            m2.n("MicroMsg.Util", e16, "parseLong error", new Object[0]);
            return j16;
        }
    }

    public static String G(String str) {
        if (K0(str)) {
            return null;
        }
        try {
            Map mapC = da.c(str, "e", null);
            if (mapC != null && !mapC.isEmpty() && mapC.containsKey(".e.Content")) {
                return (String) mapC.get(".e.Content");
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "getErrMsgContent", new Object[0]);
        }
        return null;
    }

    public static boolean G0(String str) {
        if (K0(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.equals("webp")) {
            return true;
        }
        if (!lowerCase.equals("heic") || Build.VERSION.SDK_INT < 28) {
            return lowerCase.equals("jpg") || lowerCase.equals("gif") || lowerCase.equals("bmp") || lowerCase.equals("jpeg") || lowerCase.equals("png");
        }
        return true;
    }

    public static String G1(String str) {
        if (K0(str)) {
            return "";
        }
        int length = str.length();
        if (length < 4) {
            return "*~" + length;
        }
        if (length < 8) {
            return str.substring(0, 1) + "*" + str.substring(length - 2, length - 1) + "~" + length;
        }
        return str.substring(0, 2) + "*" + str.substring(length - 3, length - 1) + "~" + length;
    }

    public static String H(Throwable th6, boolean z16) {
        if (z16) {
            while (th6.getCause() != null) {
                try {
                    th6 = th6.getCause();
                } catch (Throwable unused) {
                    return null;
                }
            }
        }
        StringBuilder sb6 = new StringBuilder(81);
        ArrayList arrayList = new ArrayList(64);
        w8.a(new w8(null), th6, new t8(sb6, arrayList));
        if (arrayList.size() > 50) {
            int size = arrayList.size() - 50;
            sb6.append("\t... omit ");
            sb6.append(size);
            sb6.append(" lines\n");
            while (size < arrayList.size()) {
                sb6.append((String) arrayList.get(size));
                sb6.append('\n');
                size++;
            }
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
                sb6.append('\n');
            }
        }
        String string = sb6.toString();
        if (string == null) {
            return null;
        }
        char[] charArray = string.toCharArray();
        int i16 = 0;
        boolean z17 = false;
        while (i16 < charArray.length) {
            if (charArray[i16] > '\u007f') {
                charArray[i16] = '?';
                z17 = true;
            }
            i16++;
        }
        if (z17) {
            string = new String(charArray, 0, i16);
        }
        return string;
    }

    public static boolean H0(String str) {
        int iLastIndexOf;
        if (K0(str) || (iLastIndexOf = str.lastIndexOf(".")) == -1) {
            return false;
        }
        return G0(str.substring(iLastIndexOf + 1));
    }

    public static long H1(long j16) {
        return (System.currentTimeMillis() / 1000) - j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String I(android.content.Context r7, android.net.Uri r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x8.I(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static boolean I0(Context context, Intent intent, boolean z16, boolean z17) {
        if (z16 && v0(context)) {
            if (z17) {
                m2.j("MicroMsg.Util", "isIntentAvailable return true by force", null);
            }
            return true;
        }
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        boolean z18 = listQueryIntentActivities != null && listQueryIntentActivities.size() > 0;
        if (z17) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(z18);
            objArr[1] = Integer.valueOf(listQueryIntentActivities != null ? listQueryIntentActivities.size() : -1);
            m2.j("MicroMsg.Util", "isIntentAvailable res:%s listSize:%s", objArr);
        }
        return z18;
    }

    public static boolean I1(Context context, ComponentName componentName, int i16, int i17) {
        try {
            context.getPackageManager().setComponentEnabledSetting(componentName, i16, i17);
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "setComponentEnabledSetting fail", new Object[0]);
            return false;
        }
    }

    public static String J(String str) {
        if (str == null) {
            return null;
        }
        for (int length = str.length(); length > 0; length--) {
            int i16 = length - 1;
            if (str.charAt(i16) != '\n' && str.charAt(i16) != '\r') {
                return str.substring(0, length);
            }
        }
        return str;
    }

    public static boolean J0(CharSequence charSequence) {
        return charSequence == null || charSequence.length() <= 0;
    }

    public static String J1(Set set, String str) {
        StringBuilder sb6 = new StringBuilder("");
        Iterator it = set.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (i16 == set.size() - 1) {
                sb6.append(str2.trim());
            } else {
                sb6.append(str2.trim());
                sb6.append(str);
            }
            i16++;
        }
        return sb6.toString();
    }

    public static float K(String str, float f16) {
        if (str == null) {
            return f16;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return f16;
        }
    }

    public static boolean K0(String str) {
        return str == null || str.length() <= 0;
    }

    public static String K1(String str) throws NoSuchAlgorithmException {
        if (str != null && !str.isEmpty()) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(str.getBytes());
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb6 = new StringBuilder();
                for (byte b16 : bArrDigest) {
                    String hexString = Integer.toHexString(b16 & 255);
                    if (hexString.length() == 1) {
                        sb6.append('0');
                    }
                    sb6.append(hexString);
                }
                return sb6.toString();
            } catch (NoSuchAlgorithmException e16) {
                m2.n("MicroMsg.Util", e16, "sha256", new Object[0]);
            }
        }
        return "";
    }

    public static int L(String str, int i16) {
        if (str == null) {
            return i16;
        }
        try {
            return (int) (Long.decode(str).longValue() & KeyboardMap.kValueMask);
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return i16;
        }
    }

    public static boolean L0(List list) {
        return list == null || list.size() == 0;
    }

    public static void L1(Context context, boolean z16) {
        Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
        if (vibrator == null) {
            m2.s("MicroMsg.Util", "shake:vibrator is null!", null);
        } else if (z16) {
            vibrator.vibrate(f182600b, -1);
        } else {
            vibrator.cancel();
        }
    }

    public static final String M(String str) {
        if (K0(str)) {
            return "";
        }
        try {
            return new URL(str).getHost();
        } catch (MalformedURLException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            m2.s("MicroMsg.Util", "get host error", null);
            return str;
        }
    }

    public static boolean M0(byte[] bArr) {
        return bArr == null || bArr.length <= 0;
    }

    public static String M1(Throwable th6) {
        return c4.c(th6);
    }

    public static int N(Object obj, int i16) {
        if (obj == null) {
            return i16;
        }
        try {
            return O(obj.toString(), i16);
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return i16;
        }
    }

    public static boolean N0(String... strArr) {
        for (String str : strArr) {
            if (K0(str)) {
                return true;
            }
        }
        return false;
    }

    public static String N1(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i16 = inputStream.read(bArr);
                    if (i16 != -1) {
                        stringBuffer.append(new String(bArr, 0, i16));
                    } else {
                        try {
                            break;
                        } catch (IOException e16) {
                            m2.n("MicroMsg.Util", e16, "", new Object[0]);
                        }
                    }
                }
                inputStream.close();
            } catch (Exception unused) {
                inputStream.close();
            } catch (Throwable th6) {
                try {
                    inputStream.close();
                } catch (IOException e17) {
                    m2.n("MicroMsg.Util", e17, "", new Object[0]);
                }
                throw th6;
            }
        } catch (IOException e18) {
            m2.n("MicroMsg.Util", e18, "", new Object[0]);
        }
        return stringBuffer.toString();
    }

    public static int O(String str, int i16) {
        if (str == null) {
            return i16;
        }
        try {
            return str.length() <= 0 ? i16 : Integer.decode(str).intValue();
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return i16;
        }
    }

    public static boolean O0(char c16) {
        return c16 >= '0' && c16 <= '9';
    }

    public static List O1(String str, String str2) {
        String[] strArrSplit;
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(str2)) != null) {
            return Arrays.asList(strArrSplit);
        }
        return Collections.EMPTY_LIST;
    }

    public static int P(String str, int i16) {
        float fK = K(str, 0.0f);
        return fK == 0.0f ? i16 : Math.round(fK);
    }

    public static boolean P0(Context context) {
        if (!Locale.getDefault().getCountry().equalsIgnoreCase("CN")) {
            return true;
        }
        if (TimeZone.getDefault().getRawOffset() != TimeZone.getTimeZone("GMT+08:00").getRawOffset()) {
            return true;
        }
        if (context == null) {
            m2.s("MicroMsg.Util", "isOverseasUser context is null", null);
            return false;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!K0(networkCountryIso) && !networkCountryIso.contains("cn") && !networkCountryIso.contains("CN")) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList P1(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public static int Q(int i16, int i17) {
        nh5.a.g(null, i16 > i17);
        return new Random(System.currentTimeMillis()).nextInt((i16 - i17) + 1) + i17;
    }

    public static Boolean Q0(String str) {
        return Boolean.valueOf(Pattern.compile("^[+][0-9]{10,13}$").matcher(str).matches() || Pattern.compile("^1[0-9]{10}$").matcher(str).matches());
    }

    public static String Q1(String str) {
        int iLastIndexOf;
        return (str == null || str.length() <= 0 || (iLastIndexOf = str.lastIndexOf("@")) == -1) ? str : str.substring(0, iLastIndexOf);
    }

    public static int R(String str) {
        if (str == null) {
            return -1;
        }
        return str.length();
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0072 A[Catch: Exception -> 0x00d7, TryCatch #0 {Exception -> 0x00d7, blocks: (B:64:0x0003, B:67:0x0011, B:69:0x002c, B:70:0x003f, B:72:0x0045, B:74:0x004d, B:76:0x0053, B:77:0x005a, B:79:0x005d, B:81:0x0065, B:83:0x006f, B:99:0x00bf, B:84:0x0072, B:87:0x008a, B:88:0x008e, B:90:0x0094, B:92:0x009c, B:95:0x00a1, B:97:0x00a7), top: B:104:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean R0(android.content.Context r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "MicroMsg.Util"
            r1 = 0
            java.lang.String r2 = r8.getPackageName()     // Catch: java.lang.Exception -> Ld7
            boolean r2 = r9.equals(r2)     // Catch: java.lang.Exception -> Ld7
            r3 = 0
            java.lang.String r4 = "process "
            r5 = 1
            if (r2 != 0) goto L72
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld7
            r2.<init>()     // Catch: java.lang.Exception -> Ld7
            java.lang.String r6 = r8.getPackageName()     // Catch: java.lang.Exception -> Ld7
            r2.append(r6)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r6 = ":"
            r2.append(r6)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Ld7
            boolean r2 = r9.startsWith(r2)     // Catch: java.lang.Exception -> Ld7
            if (r2 != 0) goto L72
            java.lang.String r8 = "isProcessRunning, use ps command. process = %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r9}     // Catch: java.lang.Exception -> Ld7
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r2)     // Catch: java.lang.Exception -> Ld7
            java.util.List r8 = Y()     // Catch: java.lang.Exception -> Ld7
            java.util.ArrayList r8 = (java.util.ArrayList) r8     // Catch: java.lang.Exception -> Ld7
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Exception -> Ld7
        L3f:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Exception -> Ld7
            if (r2 == 0) goto Lbf
            java.lang.Object r2 = r8.next()     // Catch: java.lang.Exception -> Ld7
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Ld7
            if (r2 == 0) goto L3f
            boolean r6 = r2.contains(r9)     // Catch: java.lang.Exception -> Ld7
            if (r6 == 0) goto L3f
            java.lang.String r6 = "\\s+"
            java.lang.String[] r2 = r2.split(r6)     // Catch: java.lang.Exception -> Ld7
            r6 = r1
        L5a:
            int r7 = r2.length     // Catch: java.lang.Exception -> Ld7
            if (r6 >= r7) goto L3f
            r7 = r2[r6]     // Catch: java.lang.Exception -> Ld7
            boolean r7 = r9.equals(r7)     // Catch: java.lang.Exception -> Ld7
            if (r7 == 0) goto L6f
            java.lang.String r8 = "process %s is running"
            java.lang.Object[] r9 = new java.lang.Object[]{r9}     // Catch: java.lang.Exception -> Ld7
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r9)     // Catch: java.lang.Exception -> Ld7
            return r5
        L6f:
            int r6 = r6 + 1
            goto L5a
        L72:
            java.lang.String r2 = "isProcessRunning, use ActivityManager. process = %s"
            java.lang.Object[] r6 = new java.lang.Object[]{r9}     // Catch: java.lang.Exception -> Ld7
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r6)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r2 = "activity"
            java.lang.Object r8 = r8.getSystemService(r2)     // Catch: java.lang.Exception -> Ld7
            android.app.ActivityManager r8 = (android.app.ActivityManager) r8     // Catch: java.lang.Exception -> Ld7
            java.util.List r8 = r8.getRunningAppProcesses()     // Catch: java.lang.Exception -> Ld7
            if (r8 != 0) goto L8a
            return r1
        L8a:
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Exception -> Ld7
        L8e:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Exception -> Ld7
            if (r2 == 0) goto Lbf
            java.lang.Object r2 = r8.next()     // Catch: java.lang.Exception -> Ld7
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2     // Catch: java.lang.Exception -> Ld7
            if (r2 == 0) goto L8e
            java.lang.String r2 = r2.processName     // Catch: java.lang.Exception -> Ld7
            if (r2 != 0) goto La1
            goto L8e
        La1:
            boolean r2 = r2.equals(r9)     // Catch: java.lang.Exception -> Ld7
            if (r2 == 0) goto L8e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld7
            r8.<init>()     // Catch: java.lang.Exception -> Ld7
            r8.append(r4)     // Catch: java.lang.Exception -> Ld7
            r8.append(r9)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r9 = " is running"
            r8.append(r9)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> Ld7
            com.tencent.mm.sdk.platformtools.m2.s(r0, r8, r3)     // Catch: java.lang.Exception -> Ld7
            return r5
        Lbf:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld7
            r8.<init>()     // Catch: java.lang.Exception -> Ld7
            r8.append(r4)     // Catch: java.lang.Exception -> Ld7
            r8.append(r9)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r9 = " is not running"
            r8.append(r9)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> Ld7
            com.tencent.mm.sdk.platformtools.m2.s(r0, r8, r3)     // Catch: java.lang.Exception -> Ld7
            goto Ldf
        Ld7:
            r8 = move-exception
            java.lang.String r9 = ""
            java.lang.Object[] r2 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r8, r9, r2)
        Ldf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x8.R0(android.content.Context, java.lang.String):boolean");
    }

    public static long R1(long j16) {
        return SystemClock.elapsedRealtime() - j16;
    }

    public static String S(float f16) {
        return f16 < 1024.0f ? String.format("%.1fB", Float.valueOf(f16)) : f16 < 1048576.0f ? String.format("%.1fKB", Float.valueOf(f16 / 1024.0f)) : f16 < 1.0737418E9f ? String.format("%.1fMB", Float.valueOf((f16 / 1024.0f) / 1024.0f)) : String.format("%.1fGB", Float.valueOf(((f16 / 1024.0f) / 1024.0f) / 1024.0f));
    }

    public static boolean S0(String str) {
        String packageName = i.a().getPackageName();
        if (str.contains("/" + packageName + "/cache/")) {
            return true;
        }
        String str2 = "/" + packageName + "-";
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf >= 0 && str.startsWith("/cache/", str.indexOf("/", iIndexOf + str2.length()))) {
            return true;
        }
        if (!str.contains("/data/data/") && !str.contains("/data/user/")) {
            return true;
        }
        if (!str.contains("/" + packageName + "/")) {
            if (!str.contains("/" + packageName + "-")) {
                return true;
            }
        }
        return false;
    }

    public static String S1(long j16) {
        if ((j16 >> 30) > 0) {
            return d0(j16, 10.0d);
        }
        if ((j16 >> 20) > 0) {
            return h0(j16, 10.0d);
        }
        return "" + ((int) (Math.round((j16 * 10.0d) / 1024.0d) / 10.0d)) + " KB";
    }

    public static String T(Context context) {
        if (context == null) {
            return null;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                return (String) ie0.a.j(telephonyManager, "com/tencent/mm/sdk/platformtools/Util", "getLine1Number", "(Landroid/content/Context;)Ljava/lang/String;", "android/telephony/TelephonyManager", "getLine1Number", "()Ljava/lang/String;");
            }
            m2.e("MicroMsg.Util", "getLine1Number failed, null tm", null);
            return null;
        } catch (Exception e16) {
            m2.e("MicroMsg.Util", "getLine1Number failed:%s ", c4.c(e16));
            return null;
        }
    }

    public static boolean T0(long j16, long j17) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j16);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j17);
        return calendar.get(1) == calendar2.get(1) && calendar.get(5) == calendar2.get(5) && calendar.get(2) == calendar2.get(2);
    }

    public static String T1(String str) {
        return str.replaceAll("[\\.\\-]", "").trim();
    }

    public static long U(String str, long j16) {
        if (str == null) {
            return j16;
        }
        try {
            return str.length() <= 0 ? j16 : Long.decode(str).longValue();
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return j16;
        }
    }

    public static boolean U0(Context context) {
        return l0(context).equalsIgnoreCase(context.getClass().getName());
    }

    public static String U1(String str) {
        if (K0(str)) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder(str.length());
        int length = str.length();
        int i16 = 0;
        while (i16 < length) {
            char cCharAt = str.charAt(i16);
            if (cCharAt != '&') {
                sb6.append(cCharAt);
            } else if (str.startsWith("&amp;", i16)) {
                sb6.append('&');
                i16 += 5;
            } else {
                if (str.startsWith("&apos;", i16)) {
                    sb6.append('\'');
                } else if (str.startsWith("&quot;", i16)) {
                    sb6.append('\"');
                } else {
                    if (str.startsWith("&lt;", i16)) {
                        sb6.append('<');
                    } else if (str.startsWith("&gt;", i16)) {
                        sb6.append('>');
                    } else {
                        sb6.append(cCharAt);
                    }
                    i16 += 4;
                }
                i16 += 6;
            }
            i16++;
        }
        return sb6.toString();
    }

    public static String V(Context context, int i16) {
        m2.j("MicroMsg.Util", "getProcessNameByPid, pid = " + i16, null);
        m2.j("ProcessCache", "getProcessNameByPidFromCache", null);
        if (i16 != Process.myPid()) {
            return W(context, i16);
        }
        String str = i6.f182252a;
        if (str == null || str.isEmpty()) {
            i6.f182252a = W(context, i16);
        }
        return i6.f182252a;
    }

    public static boolean V0(Context context) {
        try {
            return ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1).get(0).topActivity.getClassName().contains(context.getPackageName());
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return false;
        }
    }

    public static void V1(String str) throws IOException {
        try {
            if (!com.tencent.mm.vfs.w6.k(str) || com.tencent.mm.vfs.w6.l(str) <= 0) {
                throw new IllegalArgumentException("clearExif error file not exist!");
            }
            String strI = com.tencent.mm.vfs.w6.i(str, true);
            if (strI == null) {
                throw new IllegalArgumentException("clearExif error null file path");
            }
            ExifInterface exifInterface = new ExifInterface(strI);
            if (exifInterface.hasAttribute(ExifInterface.TAG_DATETIME_ORIGINAL)) {
                exifInterface.setAttribute(ExifInterface.TAG_DATETIME_ORIGINAL, new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.getDefault()).format(new Date()));
                exifInterface.saveAttributes();
            }
        } catch (IOException e16) {
            m2.n("MicroMsg.Util", e16, "clearExif error", new Object[0]);
            throw e16;
        }
    }

    public static String W(Context context, int i16) throws Throwable {
        BufferedInputStream bufferedInputStream;
        int i17;
        String str;
        if (context == null || i16 <= 0) {
            return "";
        }
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == i16 && (str = runningAppProcessInfo.processName) != null && !str.equals("")) {
                    return runningAppProcessInfo.processName;
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
        }
        byte[] bArr = new byte[128];
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream("/proc/" + i16 + "/cmdline"));
                    try {
                        i17 = bufferedInputStream.read(bArr);
                    } catch (Exception e17) {
                        e = e17;
                        bufferedInputStream2 = bufferedInputStream;
                        m2.n("MicroMsg.Util", e, "", new Object[0]);
                        if (bufferedInputStream2 != null) {
                            bufferedInputStream2.close();
                        }
                        return "";
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedInputStream2 = bufferedInputStream;
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Exception e18) {
                e = e18;
            }
        } catch (Exception unused2) {
        }
        if (i17 <= 0) {
            bufferedInputStream.close();
            return "";
        }
        for (int i18 = 0; i18 < i17; i18++) {
            byte b16 = bArr[i18];
            if (b16 <= 128 && b16 > 0) {
            }
            i17 = i18;
            break;
        }
        String str2 = new String(bArr, 0, i17);
        try {
            bufferedInputStream.close();
        } catch (Exception unused3) {
        }
        return str2;
    }

    public static boolean W0(Uri uri) throws Throwable {
        String strI;
        if (uri == null) {
            return false;
        }
        if (((HashSet) f182605g).contains(uri.toString())) {
            return true;
        }
        if (!"file".equalsIgnoreCase(uri.getScheme()) && !"content".equalsIgnoreCase(uri.getScheme())) {
            return true;
        }
        if (eo.h.c(30)) {
            strI = uri.getPath();
            if (!new File(strI).exists()) {
                strI = I(i.a(), uri);
            }
        } else {
            strI = I(i.a(), uri);
        }
        return E0(strI);
    }

    public static int W1(long j16) {
        return Math.round(j16 / 1000.0f);
    }

    public static String X(int i16) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i17 = 0; i17 < i16; i17++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    public static boolean X0(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.length() < 6 || strTrim.length() > 20 || !x0(strTrim.charAt(0))) {
            return false;
        }
        for (int i16 = 0; i16 < strTrim.length(); i16++) {
            char cCharAt = strTrim.charAt(i16);
            if (!y0(cCharAt) && !O0(cCharAt) && cCharAt != '-' && cCharAt != '_') {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean X1(java.lang.String r5, byte[] r6) throws java.lang.Throwable {
        /*
            java.lang.String r0 = ""
            boolean r1 = K0(r5)
            r2 = 0
            java.lang.String r3 = "MicroMsg.Util"
            r4 = 0
            if (r1 != 0) goto L57
            boolean r1 = M0(r6)
            if (r1 == 0) goto L13
            goto L57
        L13:
            java.io.OutputStream r5 = com.tencent.mm.vfs.w6.L(r5, r4)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r5.write(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            r5.flush()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            r5.close()     // Catch: java.io.IOException -> L21
            goto L27
        L21:
            r5 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r5, r0, r6)
        L27:
            r5 = 1
            return r5
        L29:
            r6 = move-exception
            r2 = r5
            goto L4a
        L2c:
            r6 = move-exception
            goto L32
        L2e:
            r6 = move-exception
            goto L4a
        L30:
            r6 = move-exception
            r5 = r2
        L32:
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L29
            com.tencent.mm.sdk.platformtools.m2.n(r3, r6, r0, r1)     // Catch: java.lang.Throwable -> L29
            java.lang.String r6 = "write to file error"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r6, r2)     // Catch: java.lang.Throwable -> L29
            if (r5 == 0) goto L49
            r5.close()     // Catch: java.io.IOException -> L43
            goto L49
        L43:
            r5 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r5, r0, r6)
        L49:
            return r4
        L4a:
            if (r2 == 0) goto L56
            r2.close()     // Catch: java.io.IOException -> L50
            goto L56
        L50:
            r5 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r5, r0, r1)
        L56:
            throw r6
        L57:
            java.lang.String r5 = "write to file error, path is null or empty, or data is empty"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r5, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x8.X1(java.lang.String, byte[]):boolean");
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0084: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:80:0x0084 */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List Y() throws java.lang.Throwable {
        /*
            java.lang.String r0 = "getRunningProcessesByPs finally got ex = %s"
            java.lang.String r1 = "MicroMsg.Util"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.lang.String r5 = "ps"
            java.lang.Process r4 = r4.exec(r5)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.io.LineNumberReader r5 = new java.io.LineNumberReader     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.io.InputStream r7 = r4.getInputStream()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
        L22:
            java.lang.String r3 = r5.readLine()     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L83
            if (r3 == 0) goto L32
            int r6 = r3.length()     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L83
            if (r6 <= 0) goto L22
            r2.add(r3)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L83
            goto L22
        L32:
            r4.waitFor()     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L83
            r4.destroy()     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L83
            r5.close()     // Catch: java.lang.Exception -> L3c
            goto L71
        L3c:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r3)
            goto L71
        L49:
            r3 = move-exception
            goto L50
        L4b:
            r2 = move-exception
            goto L85
        L4d:
            r4 = move-exception
            r5 = r3
            r3 = r4
        L50:
            java.lang.String r4 = "getRunningAppProcessesByPs fail, ex = %s"
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L83
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Throwable -> L83
            r7 = 0
            r6[r7] = r3     // Catch: java.lang.Throwable -> L83
            com.tencent.mm.sdk.platformtools.m2.e(r1, r4, r6)     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L71
            r5.close()     // Catch: java.lang.Exception -> L65
            goto L71
        L65:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r3)
        L71:
            int r0 = r2.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r3 = "getRunningAppProcessesByPs, result list size = %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r0)
            return r2
        L83:
            r2 = move-exception
            r3 = r5
        L85:
            if (r3 == 0) goto L97
            r3.close()     // Catch: java.lang.Exception -> L8b
            goto L97
        L8b:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r3)
        L97:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x8.Y():java.util.List");
    }

    public static boolean Y0(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return str.trim().matches("^[a-zA-Z0-9][\\w\\.-]*@[a-zA-Z0-9][\\w\\.-]*[a-zA-Z0-9]\\.[a-zA-Z][a-zA-Z\\.]*[a-zA-Z]$");
    }

    public static boolean Y1(File file, byte[] bArr) {
        if (file == null || M0(bArr)) {
            m2.s("MicroMsg.Util", "write to file error, file is null, or data is empty", null);
            return false;
        }
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                return true;
            } finally {
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.Util", th6, "", new Object[0]);
            m2.s("MicroMsg.Util", "write to file error", null);
            return false;
        }
    }

    public static int Z(String str, int i16) {
        if (K0(str)) {
            return i16;
        }
        try {
            return (int) (new SimpleDateFormat("yyyy-MM-dd").parse(str).getTime() / 1000);
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return i16;
        }
    }

    public static boolean Z0(String str) throws NumberFormatException {
        if (str == null || str.length() < 8) {
            return false;
        }
        try {
            Long.parseLong(str);
            return false;
        } catch (NumberFormatException unused) {
            return true;
        }
    }

    public static byte[] a(Bitmap bitmap, boolean z16) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        if (z16) {
            m2.j("MicroMsg.Util", "recycle bitmap:%s", bitmap);
            bitmap.recycle();
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
        }
        return byteArray;
    }

    public static int a0(Context context) {
        if (context == null) {
            m2.j("MicroMsg.Util", "getSelfMemInMB context is null.", null);
            return -1;
        }
        Debug.MemoryInfo[] processMemoryInfo = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getProcessMemoryInfo(new int[]{Process.myPid()});
        if (processMemoryInfo == null || processMemoryInfo.length <= 0) {
            return 0;
        }
        return processMemoryInfo[0].getTotalPss() / 1024;
    }

    public static boolean a1(String str) {
        if (str != null && str.length() > 0) {
            try {
                long jLongValue = Long.valueOf(str.trim()).longValue();
                return jLongValue > 0 && jLongValue <= KeyboardMap.kValueMask;
            } catch (NumberFormatException e16) {
                m2.n("MicroMsg.Util", e16, "", new Object[0]);
            }
        }
        return false;
    }

    public static int b(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.nativeOrder());
        return byteBufferWrap.getInt();
    }

    public static String b0(String str, Context context) {
        if (context != null && !K0(str)) {
            try {
                return rj.k.g(context.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray());
            } catch (Exception e16) {
                m2.n("MicroMsg.Util", e16, "", new Object[0]);
            }
        }
        return null;
    }

    public static boolean b1(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/Util", "jump", "(Landroid/content/Context;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/sdk/platformtools/Util", "jump", "(Landroid/content/Context;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return false;
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return true;
        }
    }

    public static void c(String str) throws IOException {
        try {
            if (!com.tencent.mm.vfs.w6.k(str) || com.tencent.mm.vfs.w6.l(str) <= 0) {
                throw new IllegalArgumentException("clearExif error file not exist!");
            }
            String strI = com.tencent.mm.vfs.w6.i(str, true);
            if (strI == null) {
                throw new IllegalArgumentException("clearExif error null file path");
            }
            ExifInterface exifInterface = new ExifInterface(strI);
            boolean zHasAttribute = false;
            for (String str2 : f182608j) {
                zHasAttribute |= exifInterface.hasAttribute(str2);
            }
            if (eo.h.c(24)) {
                for (String str3 : f182609k) {
                    zHasAttribute |= exifInterface.hasAttribute(str3);
                }
            }
            if (!zHasAttribute) {
                m2.j("MicroMsg.Util", "clearExif not contains any attributes", null);
                return;
            }
            long jL = com.tencent.mm.vfs.w6.l(str);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE, null);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE, null);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE_REF, null);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE_REF, null);
            if (eo.h.c(24)) {
                exifInterface.setAttribute(ExifInterface.TAG_GPS_DEST_LONGITUDE, null);
                exifInterface.setAttribute(ExifInterface.TAG_GPS_DEST_LONGITUDE_REF, null);
            }
            exifInterface.setAttribute(ExifInterface.TAG_DEVICE_SETTING_DESCRIPTION, null);
            exifInterface.setAttribute(ExifInterface.TAG_DATETIME, null);
            exifInterface.setAttribute("CameraOwnerName", null);
            exifInterface.setAttribute(ExifInterface.TAG_MODEL, null);
            exifInterface.setAttribute(ExifInterface.TAG_MAKE, null);
            exifInterface.saveAttributes();
            if (Math.abs(jL - com.tencent.mm.vfs.w6.l(str)) < jL * 0.1d) {
                return;
            }
            m2.e("MicroMsg.Util", "error saveAttribute with possibility wrong file length", null);
            throw new IllegalArgumentException("clearExif error saveAttributes");
        } catch (IOException e16) {
            m2.n("MicroMsg.Util", e16, "clearExif error", new Object[0]);
            throw e16;
        }
    }

    public static String c0(Context context) {
        if (context == null) {
            m2.s("MicroMsg.Util", "getSimCountryCode context is null.", null);
            return "";
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        String simCountryIso = telephonyManager.getSimCountryIso();
        return K0(simCountryIso) ? "" : simCountryIso.toUpperCase().trim();
    }

    public static String c1(List list, String str) {
        if (list == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("");
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (i16 == list.size() - 1) {
                sb6.append(((String) list.get(i16)).trim());
            } else {
                sb6.append(((String) list.get(i16)).trim() + str);
            }
        }
        return sb6.toString();
    }

    public static String d(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb6 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb6.append(line + "\n");
                    } else {
                        try {
                            break;
                        } catch (IOException e16) {
                            m2.n("MicroMsg.Util", e16, "", new Object[0]);
                        }
                    }
                } catch (IOException e17) {
                    m2.n("MicroMsg.Util", e17, "", new Object[0]);
                    try {
                        inputStream.close();
                    } catch (IOException e18) {
                        m2.n("MicroMsg.Util", e18, "", new Object[0]);
                    }
                }
            } catch (Throwable th6) {
                try {
                    inputStream.close();
                } catch (IOException e19) {
                    m2.n("MicroMsg.Util", e19, "", new Object[0]);
                }
                throw th6;
            }
        }
        inputStream.close();
        return sb6.toString();
    }

    public static String d0(long j16, double d16) {
        return "" + (Math.round((j16 * d16) / 1.073741824E9d) / d16) + " GB";
    }

    public static String[] d1(List list) {
        String[] strArr = new String[list.size()];
        for (int i16 = 0; i16 < list.size(); i16++) {
            strArr[i16] = (String) list.get(i16);
        }
        return strArr;
    }

    public static int e(String str, int i16) {
        try {
            return Color.parseColor(str);
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "colorString:%s", str);
            return i16;
        }
    }

    public static String e0(long j16) {
        return f0(j16, 10.0d);
    }

    public static boolean e1(Context context, Uri uri) {
        String scheme;
        if (uri == null || (scheme = uri.getScheme()) == null || !scheme.equalsIgnoreCase("content")) {
            return true;
        }
        int iCheckCallingOrSelfUriPermission = context.checkCallingOrSelfUriPermission(uri, 1);
        m2.j("MicroMsg.Util", "needRequestPermission uri: %s, permission: %d", uri, Integer.valueOf(iCheckCallingOrSelfUriPermission));
        return iCheckCallingOrSelfUriPermission != 0;
    }

    public static Intent f(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }

    public static String f0(long j16, double d16) {
        if ((j16 >> 30) > 0) {
            return d0(j16, d16);
        }
        if ((j16 >> 20) > 0) {
            return h0(j16, d16);
        }
        if ((j16 >> 9) <= 0) {
            return "" + j16 + " B";
        }
        return "" + (Math.round((j16 * d16) / 1024.0d) / d16) + " KB";
    }

    public static String f1(Object obj) {
        return obj != null ? obj.toString() : "null";
    }

    public static long g() {
        return SystemClock.elapsedRealtime();
    }

    public static String g0(long j16) {
        return h0(j16, 10.0d);
    }

    public static long g1() {
        return System.currentTimeMillis();
    }

    public static byte[] h(String str) {
        if (str == null || str.length() <= 0) {
            return new byte[0];
        }
        try {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = i16 * 2;
                bArr[i16] = (byte) (Integer.parseInt(str.substring(i17, i17 + 2), 16) & 255);
            }
            return bArr;
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return new byte[0];
        }
    }

    public static String h0(long j16, double d16) {
        return "" + (Math.round((j16 * d16) / 1048576.0d) / d16) + " MB";
    }

    public static synchronized String h1() {
        long jNanoTime;
        jNanoTime = System.nanoTime();
        if (jNanoTime == f182607i) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
            }
            jNanoTime = System.nanoTime();
        }
        f182607i = jNanoTime;
        return rj.k.g(String.valueOf(jNanoTime).getBytes());
    }

    public static void i(String str, String str2, long j16) {
        com.tencent.mm.vfs.r6[] r6VarArrE;
        if (K0(str)) {
            return;
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
        if (!r6Var.m() || !r6Var.w() || (r6VarArrE = r6Var.E()) == null || r6VarArrE.length == 0) {
            return;
        }
        for (com.tencent.mm.vfs.r6 r6Var2 : r6VarArrE) {
            if (r6Var2.x() && r6Var2.getName().startsWith(str2) && (System.currentTimeMillis() - r6Var2.y()) - j16 >= 0) {
                r6Var2.l();
            }
        }
    }

    public static String i0(Context context) {
        if (context == null) {
            return null;
        }
        return b0(context.getPackageName(), context);
    }

    public static long i1() {
        return System.currentTimeMillis() / 1000;
    }

    public static String j(byte[] bArr) {
        if (bArr == null) {
            return "(null)";
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        int length = bArr.length;
        char[] cArr2 = new char[length * 3];
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            byte b16 = bArr[i16];
            int i18 = i17 + 1;
            cArr2[i17] = ' ';
            int i19 = i18 + 1;
            cArr2[i18] = cArr[(b16 >>> 4) & 15];
            cArr2[i19] = cArr[b16 & 15];
            i16++;
            i17 = i19 + 1;
        }
        return new String(cArr2);
    }

    public static String j0() {
        TimeZone timeZone = TimeZone.getDefault();
        return String.format("%.2f", Double.valueOf(((timeZone.getRawOffset() / 1000) / 3600.0d) + ((timeZone.useDaylightTime() && timeZone.inDaylightTime(new java.sql.Date(System.currentTimeMillis()))) ? 1 : 0)));
    }

    public static int j1(Integer num, int i16) {
        return num == null ? i16 : num.intValue();
    }

    public static String k(byte[] bArr, int i16, int i17) {
        if (bArr == null) {
            return "(null)";
        }
        if (i17 <= 0) {
            i17 = bArr.length;
        }
        int i18 = 0;
        if (i16 > i17) {
            i16 = 0;
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[(i17 * 3) + (i17 / 16)];
        for (int i19 = i16; i19 < i17 + i16; i19++) {
            byte b16 = bArr[i19];
            int i26 = i18 + 1;
            cArr2[i18] = ' ';
            int i27 = i26 + 1;
            cArr2[i26] = cArr[(b16 >>> 4) & 15];
            int i28 = i27 + 1;
            cArr2[i27] = cArr[b16 & 15];
            if (i19 % 16 != 0 || i19 <= 0) {
                i18 = i28;
            } else {
                i18 = i28 + 1;
                cArr2[i28] = '\n';
            }
        }
        return new String(cArr2);
    }

    public static ComponentName k0(Context context) throws SecurityException {
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1);
            if (runningTasks == null || runningTasks.size() <= 0) {
                return null;
            }
            return runningTasks.get(0).topActivity;
        } catch (Exception e16) {
            m2.e("MicroMsg.Util", "get Top Activity Exception:%s", e16.getMessage());
            return null;
        }
    }

    public static long k1(Long l16, long j16) {
        return l16 == null ? j16 : l16.longValue();
    }

    public static String l(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder("");
        if (bArr != null) {
            for (byte b16 : bArr) {
                sb6.append(String.format("%02x", Integer.valueOf(b16 & 255)));
            }
        }
        return sb6.toString();
    }

    public static String l0(Context context) {
        try {
            return ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1).get(0).topActivity.getClassName();
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return "(null)";
        }
    }

    public static String l1(String str, String str2) {
        return str == null ? str2 : str;
    }

    public static boolean m(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static String m0(Context context) {
        List<ActivityManager.AppTask> appTasks;
        try {
            appTasks = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getAppTasks();
        } catch (Exception e16) {
            m2.e("MicroMsg.Util", "getTopActivityName Exception:%s stack:%s", e16.getMessage(), c4.c(e16));
        }
        if (appTasks != null && appTasks.size() > 0) {
            Iterator<ActivityManager.AppTask> it = appTasks.iterator();
            if (it.hasNext()) {
                ComponentName componentName = it.next().getTaskInfo().topActivity;
                if (componentName == null) {
                    return null;
                }
                String className = componentName.getClassName();
                return className.contains(".") ? className.substring(className.lastIndexOf(".") + 1) : className;
            }
            return "";
        }
        return "";
    }

    public static boolean m1(Boolean bool, boolean z16) {
        return bool == null ? z16 : bool.booleanValue();
    }

    public static String n(String str) {
        char cCharAt;
        if (str != null) {
            new StringBuilder(str.length());
            int i16 = 0;
            while (i16 < str.length()) {
                char cCharAt2 = str.charAt(i16);
                if (cCharAt2 == '%' || cCharAt2 == '\'' || cCharAt2 == '\"' || cCharAt2 != '\\') {
                    i16++;
                } else {
                    int i17 = i16 + 1;
                    i16 = (i17 >= str.length() || !((cCharAt = str.charAt(i17)) == '[' || cCharAt == '^' || cCharAt == '{' || cCharAt == '}')) ? i17 : i16 + 2;
                }
            }
        }
        return str;
    }

    public static int n0(String str) {
        if (str == null) {
            return -1;
        }
        return str.getBytes(Charset.forName(rv.f32703b)).length;
    }

    public static boolean n1(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static String o(String str) {
        return K0(str) ? str : str.replaceAll("\u202e", "");
    }

    public static int o0(String str, int i16) throws NumberFormatException {
        if (str == null) {
            return i16;
        }
        try {
            if (str.length() == 0) {
                return i16;
            }
            if (str.length() > 1 && str.charAt(0) == '+') {
                str = str.substring(1);
            }
            long j16 = Long.parseLong(str, 10);
            if ((KeyboardMap.kValueMask & j16) == j16) {
                return (int) j16;
            }
            throw new NumberFormatException("Input " + str + " in base 10 is not in the range of an unsigned integer");
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return i16;
        }
    }

    public static int o1(Object obj, int i16) {
        return obj == null ? i16 : obj instanceof Integer ? ((Integer) obj).intValue() : obj instanceof Long ? ((Long) obj).intValue() : i16;
    }

    public static String p(String str) {
        if (str == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt = str.charAt(i16);
            char[] cArr = f182603e;
            boolean z16 = true;
            int length2 = cArr.length - 1;
            while (true) {
                if (length2 < 0) {
                    break;
                }
                if (cArr[length2] == cCharAt) {
                    stringBuffer.append(f182604f[length2]);
                    z16 = false;
                    break;
                }
                length2--;
            }
            if (i16 == length - 1 && Character.isHighSurrogate(cCharAt)) {
                z16 = false;
            }
            if (z16) {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public static long p0(String str, long j16) {
        if (str == null) {
            return j16;
        }
        try {
            return str.length() <= 0 ? j16 : ah0.d.a(str);
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return j16;
        }
    }

    public static long p1(Object obj, long j16) {
        return (obj != null && (obj instanceof Long)) ? ((Long) obj).longValue() : j16;
    }

    public static void q(View view, int i16, int i17, int i18, int i19) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= i17;
        rect.bottom += i19;
        rect.left -= i16;
        rect.right += i18;
        TouchDelegate touchDelegate = new TouchDelegate(rect, view);
        if (View.class.isInstance(view.getParent())) {
            ((View) view.getParent()).setTouchDelegate(touchDelegate);
        }
    }

    public static String q0(long j16) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j16);
        if (bigIntegerValueOf.signum() < 0) {
            bigIntegerValueOf = bigIntegerValueOf.add(f182602d);
        }
        return bigIntegerValueOf.toString();
    }

    public static int q1(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static CharSequence r(CharSequence charSequence) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 0; i16 < charSequence.length(); i16++) {
            char cCharAt = charSequence.charAt(i16);
            if (cCharAt >= '0' && cCharAt <= '9') {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public static byte[] r0() throws IOException {
        try {
            InputStream inputStreamF = com.tencent.mm.vfs.w6.F("/dev/urandom");
            byte[] bArr = new byte[16];
            int i16 = inputStreamF.read(bArr);
            inputStreamF.close();
            if (i16 == 16) {
                return bArr;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
        }
        return rj.k.h((UUID.randomUUID().toString() + System.currentTimeMillis()).getBytes());
    }

    public static long r1(Long l16) {
        if (l16 == null) {
            return 0L;
        }
        return l16.longValue();
    }

    public static void s(Context context, Bundle bundle) {
        if (bundle != null) {
            int i16 = Build.VERSION.SDK_INT;
            if (i16 == 29 || i16 == 28) {
                bundle.setClassLoader(context.getClassLoader());
                Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                if (bundle2 == null || bundle2.keySet() == null) {
                    return;
                }
                Iterator<String> it = bundle2.keySet().iterator();
                while (it.hasNext()) {
                    Object obj = bundle2.get(it.next());
                    if (obj instanceof Bundle) {
                        ((Bundle) obj).setClassLoader(context.getClassLoader());
                    }
                }
            }
        }
    }

    public static boolean s0(View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager == null) {
                return false;
            }
            return inputMethodManager.hideSoftInputFromWindow(view.getApplicationWindowToken(), 0);
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            m2.e("MicroMsg.Util", "hide VKB exception %s", e16);
            return false;
        }
    }

    public static String s1(String str) {
        return str == null ? "" : str;
    }

    public static String t(double d16) {
        return String.format("%.2f", Double.valueOf(d16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0157 A[PHI: r1 r8
  0x0157: PHI (r1v8 java.io.BufferedInputStream) = (r1v6 java.io.BufferedInputStream), (r1v15 java.io.BufferedInputStream) binds: [B:214:0x0155, B:238:0x0157] A[DONT_GENERATE, DONT_INLINE]
  0x0157: PHI (r8v15 java.net.HttpURLConnection) = (r8v14 java.net.HttpURLConnection), (r8v17 java.net.HttpURLConnection) binds: [B:214:0x0155, B:238:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v14, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v7, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] t0(java.lang.String r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x8.t0(java.lang.String):byte[]");
    }

    public static boolean t1(Boolean bool) {
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static String u(int i16) {
        long j16 = i16;
        return String.format("%d:%02d", Long.valueOf(j16 / 60), Long.valueOf(j16 % 60));
    }

    public static String u0(List list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("");
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (i16 == list.size() - 1) {
                sb6.append(((Integer) list.get(i16)).toString());
            } else {
                sb6.append(((Integer) list.get(i16)).toString() + ",");
            }
        }
        return sb6.toString();
    }

    public static String u1(String str, String str2) {
        return K0(str) ? str2 : str;
    }

    public static String v(long j16) {
        return new SimpleDateFormat("[yy-MM-dd HH:mm:ss]").format(new Date(j16 * 1000));
    }

    public static boolean v0(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                return context.getApplicationInfo().targetSdkVersion >= 30;
            }
            return false;
        } catch (Exception e16) {
            m2.n("MicroMsg.Util", e16, "isAffectedByPackageVisibility", new Object[0]);
            return false;
        }
    }

    public static void v1(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e16) {
                m2.n("MicroMsg.Util", e16, "qualityClose", new Object[0]);
            }
        }
    }

    public static long w(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null) {
            return 0L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return (memoryInfo.availMem / 1024) / 1024;
    }

    public static boolean w0(String str) {
        for (char c16 : str.toCharArray()) {
            if ((c16 < 'a' || c16 > 'z') && (c16 < 'A' || c16 > 'Z')) {
                return false;
            }
        }
        return true;
    }

    public static List w1(Context context, Intent intent) {
        if (context == null || intent == null) {
            return null;
        }
        return context.getPackageManager().queryIntentActivities(intent, 65536);
    }

    public static long x() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTimeInMillis();
    }

    public static boolean x0(char c16) {
        return y0(c16) || c16 == '-' || c16 == '_';
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] x1(java.lang.String r9) throws java.lang.Throwable {
        /*
            java.lang.String r0 = ""
            boolean r1 = K0(r9)
            r2 = 0
            java.lang.String r3 = "MicroMsg.Util"
            if (r1 == 0) goto L11
            java.lang.String r9 = "readFromFile error, path is null or empty"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r9, r2)
            return r2
        L11:
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r4 = com.tencent.mm.vfs.z7.a(r9)
            r1.<init>(r4)
            boolean r4 = r1.m()
            if (r4 != 0) goto L2a
            java.lang.String r0 = "readFromFile error, file is not exit, path = %s"
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            com.tencent.mm.sdk.platformtools.m2.s(r3, r0, r9)
            return r2
        L2a:
            r4 = 0
            long r5 = r1.z()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            int r5 = (int) r5     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            java.io.InputStream r1 = com.tencent.mm.vfs.w6.D(r1)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            byte[] r6 = new byte[r5]     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            int r7 = r1.read(r6)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            if (r7 == r5) goto L5f
            java.lang.String r6 = "readFromFile error, size is not equal, path = %s, file length is %d, count is %d"
            r8 = 3
            java.lang.Object[] r8 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            r8[r4] = r9     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            r5 = 1
            r8[r5] = r9     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            r5 = 2
            r8[r5] = r9     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            com.tencent.mm.sdk.platformtools.m2.s(r3, r6, r8)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L6d
            r1.close()     // Catch: java.io.IOException -> L58
            goto L5e
        L58:
            r9 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r9, r0, r1)
        L5e:
            return r2
        L5f:
            r1.close()     // Catch: java.io.IOException -> L63
            goto L69
        L63:
            r9 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r9, r0, r1)
        L69:
            return r6
        L6a:
            r9 = move-exception
            r2 = r1
            goto L85
        L6d:
            r9 = move-exception
            goto L73
        L6f:
            r9 = move-exception
            goto L85
        L71:
            r9 = move-exception
            r1 = r2
        L73:
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L6a
            com.tencent.mm.sdk.platformtools.m2.n(r3, r9, r0, r5)     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L84
            r1.close()     // Catch: java.io.IOException -> L7e
            goto L84
        L7e:
            r9 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r9, r0, r1)
        L84:
            return r2
        L85:
            if (r2 == 0) goto L91
            r2.close()     // Catch: java.io.IOException -> L8b
            goto L91
        L8b:
            r1 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r1, r0, r2)
        L91:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.x8.x1(java.lang.String):byte[]");
    }

    public static boolean y(String str, boolean z16) {
        if (str == null) {
            return z16;
        }
        try {
            return Boolean.parseBoolean(str);
        } catch (NumberFormatException e16) {
            m2.n("MicroMsg.Util", e16, "", new Object[0]);
            return z16;
        }
    }

    public static boolean y0(char c16) {
        return (c16 >= 'a' && c16 <= 'z') || (c16 >= 'A' && c16 <= 'Z');
    }

    public static int y1(String str) {
        try {
            return Integer.decode(str).intValue();
        } catch (Throwable th6) {
            m2.n("MicroMsg.Util", th6, "decodeInt error " + str, new Object[0]);
            return 0;
        }
    }

    public static ActivityManager.RunningTaskInfo z(Context context, int i16) {
        for (ActivityManager.RunningTaskInfo runningTaskInfo : ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1000)) {
            if (runningTaskInfo.id == i16) {
                return runningTaskInfo;
            }
        }
        return null;
    }

    public static boolean z0(char c16) {
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c16);
        return unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || unicodeBlockOf == Character.UnicodeBlock.GENERAL_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS;
    }

    public static String z1(String str, Object... objArr) {
        try {
            return String.format(str, objArr);
        } catch (Exception e16) {
            m2.j("MicroMsg.Util", "error safeFormatString %s", e16.getMessage());
            return str;
        }
    }
}
