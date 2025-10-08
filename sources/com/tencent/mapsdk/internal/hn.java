package com.tencent.mapsdk.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.map.tools.net.NetUtil;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class hn {
    private static a A = null;
    private static final String B;
    private static final String C;
    private static String D = null;
    private static String E = null;
    private static String F = null;
    private static String G = null;
    private static String H = null;
    private static String I = null;

    /* renamed from: J */
    private static String f31234J = null;
    private static int K = 0;
    private static String L = null;
    private static String M = null;
    private static float N = 0.0f;
    private static final int O = 100;
    private static final int P = 4000000;
    private static final int Q = 53500000;
    private static final int R = 73670000;
    private static final int S = 135100000;
    private static final int T = -85000000;
    private static final int U = 85000000;
    private static final int V = -180000000;
    private static final int W = 180000000;
    private static int X = 0;
    private static int Y = 0;
    private static float Z = 0.0f;

    /* renamed from: a */
    public static final File f31235a;

    /* renamed from: aa */
    private static final int f31236aa = 20;

    /* renamed from: ab */
    private static final double f31237ab = 6378137.0d;

    /* renamed from: ac */
    private static final double f31238ac = 4.007501668557849E7d;

    /* renamed from: ad */
    private static final double f31239ad = 0.017453292519943295d;

    /* renamed from: ae */
    private static final double f31240ae = 2.68435456E8d;

    /* renamed from: b */
    public static final File f31241b;

    /* renamed from: c */
    public static final File f31242c;

    /* renamed from: d */
    public static final String f31243d = "tencentmap/mapsdk_vector/";

    /* renamed from: e */
    public static final int f31244e = -1;

    /* renamed from: f */
    public static final int f31245f = 0;

    /* renamed from: g */
    public static final int f31246g = 1;

    /* renamed from: h */
    public static final int f31247h = 2;

    /* renamed from: i */
    public static int f31248i = 0;

    /* renamed from: j */
    public static int f31249j = 0;

    /* renamed from: k */
    public static int f31250k = 0;

    /* renamed from: l */
    public static int f31251l = 0;

    /* renamed from: m */
    public static final int f31252m = 1;

    /* renamed from: n */
    public static final int f31253n = 2;

    /* renamed from: o */
    public static final int f31254o = 3;

    /* renamed from: p */
    public static int f31255p = 0;

    /* renamed from: q */
    public static int f31256q = 0;

    /* renamed from: r */
    public static int f31257r = 0;

    /* renamed from: s */
    public static int f31258s = 0;

    /* renamed from: t */
    public static int f31259t = 0;

    /* renamed from: u */
    private static final String f31260u = "Tencent";

    /* renamed from: v */
    private static final String f31261v = "MapSDK";

    /* renamed from: w */
    private static final String f31262w = "Caches";

    /* renamed from: x */
    private static String f31263x;

    /* renamed from: y */
    private static String f31264y;

    /* renamed from: z */
    private static String f31265z;

    public static final class a {

        /* renamed from: a */
        final boolean f31266a;

        public /* synthetic */ a(boolean z16, byte b16) {
            this(z16);
        }

        private String a() {
            return (this.f31266a || hn.G == null) ? "" : hn.G;
        }

        private String b() {
            return (this.f31266a || hn.H == null) ? "" : hn.H;
        }

        private static String c() {
            return NetUtil.STR_UserAgent;
        }

        private String d() {
            return (this.f31266a || hn.L == null) ? "" : hn.L;
        }

        private String e() {
            return this.f31266a ? "" : hn.M;
        }

        private int f() {
            if (this.f31266a) {
                return 0;
            }
            return hn.K;
        }

        private String g() {
            return (this.f31266a || hn.F == null) ? "" : hn.F;
        }

        private static int h() {
            return hn.X;
        }

        private String i() {
            return (this.f31266a || hn.I == null) ? "" : hn.I;
        }

        private static String j() {
            String str = hn.f31265z;
            return (str == null || TextUtils.isEmpty(str) || str.equals(hn.f31234J)) ? hn.f31234J == null ? "" : hn.f31234J : str;
        }

        private static String k() {
            return hn.B;
        }

        private static String l() {
            return hn.E == null ? "" : hn.E;
        }

        private static String m() {
            return hn.C;
        }

        private static float n() {
            return hn.N;
        }

        private static float o() {
            return hn.Z;
        }

        private static String p() {
            String str = hn.f31264y;
            return (str == null || str.equals(hn.f31263x)) ? hn.f31263x : str;
        }

        private a(boolean z16) {
            this.f31266a = z16;
        }
    }

    static {
        File file = new File("", f31260u);
        f31235a = file;
        File file2 = new File(file, f31261v);
        f31241b = file2;
        f31242c = new File(file2, f31262w);
        f31263x = null;
        f31264y = null;
        f31265z = null;
        String str = tf.f33009j;
        B = str;
        C = str;
        D = null;
        E = null;
        F = null;
        G = null;
        H = null;
        I = null;
        f31234J = null;
        K = 0;
        L = null;
        M = "undefined";
        N = 1.0f;
        f31248i = 2;
        f31249j = 0;
        f31250k = 0;
        f31251l = 0;
        f31255p = 2;
        f31256q = P;
        f31257r = Q;
        f31258s = R;
        f31259t = S;
        X = 0;
        Y = 160;
        Z = 0.0f;
    }

    private static Date J() {
        return Calendar.getInstance().getTime();
    }

    private static String K() {
        return Q().f31266a ? "" : M;
    }

    private static void L() {
        int i16 = Y;
        if (i16 <= 120) {
            f31255p = 1;
            return;
        }
        if (i16 <= 160) {
            f31255p = 2;
        } else if (i16 <= 240) {
            f31255p = 3;
        } else {
            M();
        }
    }

    private static void M() {
        int i16 = X;
        if (i16 > 153600) {
            f31255p = 3;
        } else if (i16 < 153600) {
            f31255p = 1;
        } else {
            f31255p = 2;
        }
    }

    private static String N() {
        return f31260u;
    }

    private static String O() {
        return f31261v;
    }

    private static String P() {
        return f31262w;
    }

    private static a Q() {
        a aVar = A;
        return aVar != null ? aVar : new a(false, (byte) 0);
    }

    private static a R() {
        return new a(false, (byte) 0);
    }

    private static float a(int i16) {
        return i16 / 255.0f;
    }

    public static float b() {
        Q();
        return N;
    }

    public static String c() {
        Q();
        return NetUtil.STR_UserAgent;
    }

    public static String d() {
        String str;
        return (Q().f31266a || (str = G) == null) ? "" : str;
    }

    public static String e() {
        String str;
        return (Q().f31266a || (str = H) == null) ? "" : str;
    }

    public static int f() {
        Q();
        return X;
    }

    public static String g() {
        String str;
        return (Q().f31266a || (str = I) == null) ? "" : str;
    }

    public static String h() {
        String str;
        return (Q().f31266a || (str = L) == null) ? "" : str;
    }

    public static String i() {
        Q();
        return B;
    }

    public static int j() {
        if (Q().f31266a) {
            return 0;
        }
        return K;
    }

    public static String k() {
        Q();
        String str = E;
        return str == null ? "" : str;
    }

    public static String l() {
        String str;
        return (Q().f31266a || (str = F) == null) ? "" : str;
    }

    public static String m() {
        Q();
        String str = f31265z;
        if (str != null && !TextUtils.isEmpty(str) && !str.equals(f31234J)) {
            return str;
        }
        String str2 = f31234J;
        return str2 == null ? "" : str2;
    }

    public static String n() {
        Q();
        return C;
    }

    public static float o() {
        Q();
        return Z;
    }

    public static int p() {
        return 687865856;
    }

    public static void q() {
        f31258s = R;
        f31259t = S;
        f31257r = Q;
        f31256q = P;
    }

    public static void r() {
        A = null;
        f31265z = null;
        f31264y = null;
    }

    public static String a() {
        Q();
        String str = f31264y;
        return (str == null || str.equals(f31263x)) ? f31263x : str;
    }

    private static String c(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb6 = new StringBuilder();
            for (byte b16 : bArrDigest) {
                sb6.append(Integer.toHexString(b16 & 255));
                sb6.append("");
            }
            return sb6.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    private static String b(String str) {
        return Pattern.compile("[^a-zA-Z0-9]").matcher(str).replaceAll("").trim();
    }

    private static String[] d(String str) {
        String[] strArr = new String[3];
        try {
            JSONObject jSONObject = new JSONObject(str);
            strArr[0] = jSONObject.optString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            strArr[1] = jSONObject.optString("data");
            strArr[2] = jSONObject.optString("otherDistrict");
        } catch (JSONException unused) {
        }
        return strArr;
    }

    private static void b(DisplayMetrics displayMetrics) {
        Y = displayMetrics.densityDpi;
        L();
    }

    private static String a(String str) {
        return str == null ? "" : str.replace("&", "").replace("#", "").replace("?", "");
    }

    private static String b(Context context) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        if (context == null) {
            return "";
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        try {
            return URLEncoder.encode((applicationInfo != null ? applicationInfo.loadLabel(packageManager) : "can't find app name").toString(), ProtocolPackage.ServerEncoding);
        } catch (Exception unused2) {
            return "can't find app name";
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        ks.f31624d = f31242c;
        f31264y = str;
        f31265z = str2;
        M = str3;
        if (X == 0 && context != null) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            X = displayMetrics.widthPixels * displayMetrics.heightPixels;
            Y = displayMetrics.densityDpi;
            L();
        }
        if (L == null) {
            try {
                String strB = hs.b();
                L = strB;
                String strA = a(strB);
                L = strA;
                L = URLEncoder.encode(strA, ProtocolPackage.ServerEncoding);
            } catch (Exception unused) {
            }
        }
        if (K == 0) {
            K = Build.VERSION.SDK_INT;
        }
        if (f31234J == null) {
            try {
                String packageName = context.getPackageName();
                f31234J = packageName;
                String strA2 = a(packageName);
                f31234J = strA2;
                f31234J = URLEncoder.encode(strA2, ProtocolPackage.ServerEncoding);
            } catch (Exception unused2) {
            }
        }
        if (D == null) {
            try {
                String strH = hs.h(context);
                D = strH;
                String strA3 = a(strH);
                D = strA3;
                D = URLEncoder.encode(strA3, ProtocolPackage.ServerEncoding);
            } catch (Exception unused3) {
            }
        }
        if (E == null) {
            try {
                String strE = hs.e(context);
                E = strE;
                String strA4 = a(strE);
                E = strA4;
                E = URLEncoder.encode(strA4, ProtocolPackage.ServerEncoding);
            } catch (Exception unused4) {
            }
        }
        if (F == null) {
            try {
                String strI = hs.i(context);
                F = strI;
                String strA5 = a(strI);
                F = strA5;
                F = URLEncoder.encode(strA5, ProtocolPackage.ServerEncoding);
            } catch (Exception unused5) {
            }
        }
        if (G == null) {
            try {
                String strF = hs.f(context);
                G = strF;
                String strA6 = a(strF);
                G = strA6;
                G = URLEncoder.encode(strA6, ProtocolPackage.ServerEncoding);
            } catch (Exception unused6) {
            }
        }
        if (TextUtils.isEmpty(H)) {
            try {
                String strG = hs.g(context);
                H = strG;
                String strA7 = a(strG);
                H = strA7;
                H = URLEncoder.encode(strA7, ProtocolPackage.ServerEncoding);
            } catch (Exception unused7) {
            }
        }
        if (I == null) {
            try {
                String netTypeStr = NetUtil.getNetTypeStr(context);
                I = netTypeStr;
                String strA8 = a(netTypeStr);
                I = strA8;
                I = URLEncoder.encode(strA8, ProtocolPackage.ServerEncoding);
            } catch (Exception unused8) {
            }
        }
        if (f31263x == null) {
            try {
                String strA9 = hs.a(context, "TencentMapSDK");
                f31263x = strA9;
                f31263x = URLEncoder.encode(strA9, ProtocolPackage.ServerEncoding);
            } catch (Exception unused9) {
            }
        }
        if (N == 1.0f) {
            N = 320.0f / context.getResources().getDisplayMetrics().densityDpi;
        }
        Z = context.getResources().getDisplayMetrics().density;
    }

    public static int b(String str, String str2) {
        if (hr.a(str2)) {
            return 1;
        }
        if (hr.a(str)) {
            return -1;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int length = strArrSplit.length;
        if (length > strArrSplit2.length) {
            length = strArrSplit2.length;
        }
        for (int i16 = 0; i16 < length; i16++) {
            String str3 = strArrSplit2[i16];
            String str4 = strArrSplit[i16];
            if (TextUtils.isEmpty(str3)) {
                str3 = "0";
            }
            if (TextUtils.isEmpty(str4)) {
                str4 = "0";
            }
            if (Integer.valueOf(str3).intValue() < Integer.valueOf(str4).intValue()) {
                return 1;
            }
            if (Integer.valueOf(str3).intValue() > Integer.valueOf(str4).intValue()) {
                return -1;
            }
        }
        if (strArrSplit.length > strArrSplit2.length) {
            return 1;
        }
        return strArrSplit.length == strArrSplit2.length ? 0 : -1;
    }

    public static String a(String str, String str2) throws UnsupportedEncodingException {
        String strB;
        if (hr.a(str)) {
            str = "";
        }
        if (hr.a(str2)) {
            str2 = "";
        }
        StringBuilder sb6 = new StringBuilder(256);
        sb6.append("key=");
        sb6.append(a());
        sb6.append("&pid=");
        sb6.append(m());
        sb6.append("&key2=");
        sb6.append(str);
        sb6.append("&pid2=");
        sb6.append(str2);
        sb6.append("&psv=");
        sb6.append(k());
        sb6.append("&ver=");
        Q();
        sb6.append(C);
        sb6.append("&pf=androidsdk&hm=");
        Q();
        sb6.append(h());
        sb6.append("&suid=");
        sb6.append(d());
        sb6.append("&os=");
        sb6.append(j());
        sb6.append("&dip=");
        sb6.append(l());
        sb6.append("&nt=");
        sb6.append(g());
        sb6.append("&channel=1&output=json");
        String str3 = M;
        if (!TextUtils.isEmpty(str3)) {
            try {
                strB = URLEncoder.encode(str3, rv.f32703b);
            } catch (UnsupportedEncodingException unused) {
                strB = b(str3);
            }
            sb6.append("&cuid=");
            sb6.append(strB);
            sb6.append("&uuid=");
            sb6.append(strB);
        }
        return sb6.toString();
    }

    public static String a(String str, String str2, String str3) {
        StringBuilder sb6 = new StringBuilder(256);
        if (!TextUtils.isEmpty(G)) {
            sb6.append("&suid=");
            sb6.append(d());
        }
        if (!TextUtils.isEmpty(H)) {
            sb6.append("&duid=");
            sb6.append(e());
        }
        if (!TextUtils.isEmpty(f31234J)) {
            sb6.append("&appid=");
            sb6.append(m());
            sb6.append("&pid=");
            sb6.append(m());
        }
        String str4 = B;
        if (!TextUtils.isEmpty(str4)) {
            sb6.append("&sdkver=");
            Q();
            sb6.append(str4);
            sb6.append("&ver=");
            Q();
            sb6.append(C);
        }
        if (!TextUtils.isEmpty(str)) {
            sb6.append("&ui=");
            sb6.append(str);
        }
        if (!TextUtils.isEmpty(M)) {
            sb6.append("&appsuid=");
            try {
                sb6.append(URLEncoder.encode(M, rv.f32703b));
            } catch (UnsupportedEncodingException unused) {
                sb6.append(b(M));
            }
            sb6.append("&cuid=");
            sb6.append(M);
        }
        sb6.append("&api_key=" + a());
        sb6.append("&key=" + a());
        if (!TextUtils.isEmpty(str2)) {
            sb6.append("&key2=");
            sb6.append(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb6.append("&pid2=");
            sb6.append(str3);
        }
        if (!TextUtils.isEmpty(k())) {
            sb6.append("&psv=");
            sb6.append(k());
        }
        Q();
        if (!TextUtils.isEmpty(NetUtil.STR_UserAgent)) {
            sb6.append("&pf=androidsdk");
            Q();
        }
        if (!TextUtils.isEmpty(h())) {
            sb6.append("&hm=");
            sb6.append(h());
        }
        sb6.append("&os=");
        sb6.append(j());
        if (!TextUtils.isEmpty(l())) {
            sb6.append("&dip=");
            sb6.append(l());
        }
        if (!TextUtils.isEmpty(g())) {
            sb6.append("&nt=");
            sb6.append(g());
        }
        if (!TextUtils.isEmpty(hs.a())) {
            sb6.append("&sessionid=");
            sb6.append(hs.a());
        }
        return sb6.toString();
    }

    private static String a(byte[] bArr, String str) {
        StringBuilder sb6 = new StringBuilder();
        for (byte b16 : bArr) {
            sb6.append(Integer.toHexString(b16 & 255));
            sb6.append(str);
        }
        return sb6.toString();
    }

    private static void a(DisplayMetrics displayMetrics) throws NoSuchFieldException {
        Field field;
        try {
            field = displayMetrics.getClass().getField("densityDpi");
        } catch (NoSuchFieldException | SecurityException unused) {
            field = null;
        }
        if (field != null) {
            try {
                Y = field.getInt(displayMetrics);
                L();
                return;
            } catch (IllegalAccessException | IllegalArgumentException unused2) {
                return;
            }
        }
        M();
    }

    private static void a(Context context) {
        if (context == null) {
            return;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        X = displayMetrics.widthPixels * displayMetrics.heightPixels;
        Y = displayMetrics.densityDpi;
        L();
    }

    public static double a(double d16, double d17) {
        return (d16 * 6.698324247899813d) / Math.cos(d17 * 0.017453292519943295d);
    }

    private static boolean a(Context context, byte[] bArr, String str) {
        File fileStreamPath = context.getFileStreamPath("tecentmap");
        if (!fileStreamPath.exists()) {
            fileStreamPath.mkdirs();
        }
        String str2 = fileStreamPath.getPath() + "/" + str;
        return (TextUtils.isEmpty(str2) ? 0 : kt.a(bArr, new File(str2))) != 0;
    }

    private static byte[] a(Context context, String str) throws IOException {
        InputStream inputStreamB = kt.b(context.getFileStreamPath("tecentmap").getPath() + "/" + str);
        byte[] bArrB = kt.b(inputStreamB);
        kt.a((Closeable) inputStreamB);
        return bArrB;
    }

    public static void a(boolean z16) {
        A = new a(z16, (byte) 0);
    }
}
