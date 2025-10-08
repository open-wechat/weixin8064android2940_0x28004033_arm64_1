package gg5;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.xwebsdk.BuildConfig;
import java.util.regex.Pattern;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class k {

    /* renamed from: J */
    public String f246962J;
    public String K;
    public String L;

    /* renamed from: a */
    public int f246963a = -1;

    /* renamed from: b */
    public int f246964b = -1;

    /* renamed from: c */
    public int f246965c = -1;

    /* renamed from: d */
    public int f246966d = -1;

    /* renamed from: e */
    public int f246967e = -1;

    /* renamed from: f */
    public int f246968f = -1;

    /* renamed from: g */
    public int f246969g = -1;

    /* renamed from: h */
    public int f246970h = -1;

    /* renamed from: i */
    public int f246971i = -1;

    /* renamed from: j */
    public int f246972j = -1;

    /* renamed from: k */
    public int f246973k = -1;

    /* renamed from: l */
    public int f246974l = -1;

    /* renamed from: m */
    public String f246975m = "";

    /* renamed from: n */
    public String f246976n = "";

    /* renamed from: o */
    public int f246977o = -1;

    /* renamed from: p */
    public int f246978p = -1;

    /* renamed from: q */
    public int f246979q = -1;

    /* renamed from: r */
    public int f246980r = -1;

    /* renamed from: s */
    public int f246981s = -1;

    /* renamed from: t */
    public int f246982t = -1;

    /* renamed from: u */
    public int f246983u = -1;

    /* renamed from: v */
    public double f246984v = -1.0d;

    /* renamed from: w */
    public double f246985w = -1.0d;

    /* renamed from: x */
    public String f246986x = "";

    /* renamed from: y */
    public String f246987y = "";

    /* renamed from: z */
    public int f246988z = -1;
    public int A = -1;
    public int B = -1;
    public int C = -1;
    public String D = null;
    public String E = null;
    public String F = null;
    public String G = null;
    public int H = -1;
    public int I = -1;
    public String M = null;

    public static boolean d(int i16, int i17, int i18) {
        if (i18 <= 0 || i16 <= i18) {
            return i17 <= 0 || i16 >= i17;
        }
        return false;
    }

    public static boolean f(String str) {
        if (TextUtils.isEmpty(e.f246906a)) {
            e.f246906a = Build.BRAND;
        }
        String string = "";
        if (e.f246906a != null) {
            StringBuilder sb6 = new StringBuilder("");
            if (TextUtils.isEmpty(e.f246906a)) {
                e.f246906a = Build.BRAND;
            }
            sb6.append(e.f246906a);
            string = sb6.toString();
        }
        if (e.a() != null) {
            string = string + " " + e.a();
        }
        if (TextUtils.isEmpty(e.f246908c)) {
            e.f246908c = Build.MANUFACTURER;
        }
        if (e.f246908c != null) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            sb7.append(" ");
            if (TextUtils.isEmpty(e.f246908c)) {
                e.f246908c = Build.MANUFACTURER;
            }
            sb7.append(e.f246908c);
            string = sb7.toString();
        }
        if (str == null || string == null || str.isEmpty()) {
            return false;
        }
        return g(str, string);
    }

    public static boolean g(String str, String str2) {
        boolean zFind = false;
        if (str == null || str.isEmpty() || str.trim() == null || str.trim().isEmpty() || str2 == null || str2.isEmpty()) {
            return false;
        }
        try {
            zFind = Pattern.compile(str.toUpperCase()).matcher(str2.toUpperCase()).find();
            w3.g("ConfigDef", "isMatchRex, result:" + zFind + ", regex:" + str + ", content:" + str2);
            return zFind;
        } catch (Throwable unused) {
            w3.c("ConfigDef", "_IsMatchRex, compile pattern failed, strRex:" + str + ", strContent:" + str2);
            return zFind;
        }
    }

    public static boolean h(String str, String str2) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split("\\|")) == null || strArrSplit.length < 0 || TextUtils.isEmpty(str2)) {
            return false;
        }
        String strTrim = str2.trim();
        for (String str3 : strArrSplit) {
            if (!TextUtils.isEmpty(str3) && str3.trim().equalsIgnoreCase(strTrim)) {
                return true;
            }
        }
        return false;
    }

    public boolean a(boolean z16, boolean z17, String str) {
        int i16;
        this.L = str;
        int iD = XWalkEnvironment.d();
        int iH = XWalkEnvironment.h();
        int i17 = XWalkEnvironment.i();
        int i18 = XWalkEnvironment.f321769c.getApplicationInfo() != null ? XWalkEnvironment.f321769c.getApplicationInfo().targetSdkVersion : 0;
        int iB = u3.b();
        boolean z18 = z16 || d(iB, this.f246977o, this.f246978p);
        String strB = b();
        StringBuilder sb6 = new StringBuilder("checkMatch, ignoreGrayValue:");
        sb6.append(z16);
        sb6.append(", grayValue(");
        sb6.append(iB);
        sb6.append("):");
        sb6.append(d(iB, this.f246977o, this.f246978p));
        sb6.append(", apk(");
        sb6.append(iH);
        sb6.append("):");
        sb6.append(d(iH, this.f246965c, this.f246966d));
        sb6.append(", usingApk(");
        sb6.append(iD);
        sb6.append("):");
        sb6.append(d(iD, this.f246967e, this.f246968f));
        sb6.append(", preDownApk(");
        sb6.append(i17);
        sb6.append("):");
        sb6.append(d(i17, this.f246969g, this.f246970h));
        sb6.append(", sdk(20250904):");
        sb6.append(d(BuildConfig.SDK_VERSION_CODE, this.f246963a, this.f246964b));
        sb6.append(", api(");
        int i19 = Build.VERSION.SDK_INT;
        sb6.append(i19);
        sb6.append("):");
        sb6.append(d(i19, this.f246971i, this.f246972j));
        sb6.append(", targetApi(");
        sb6.append(i18);
        sb6.append("):");
        sb6.append(d(i18, this.f246973k, this.f246974l));
        sb6.append(", todayGrayValue(");
        sb6.append(u3.c());
        sb6.append("):");
        sb6.append(d(u3.c(), this.f246979q, this.f246980r));
        sb6.append(", forbidDeviceRegex(");
        sb6.append(this.f246975m);
        sb6.append("):");
        sb6.append(f(this.f246975m));
        sb6.append(", forbidAppRegex(");
        sb6.append(this.f246986x);
        sb6.append("):");
        sb6.append(g(this.f246986x, XWalkEnvironment.l()));
        sb6.append(", timeRange:");
        sb6.append(e());
        sb6.append(", runtimeAbi:");
        sb6.append(a.b());
        sb6.append(", targetRuntimeAbi:");
        sb6.append(c());
        w3.f(strB, sb6.toString());
        if (!(z18 && d(iH, this.f246965c, this.f246966d) && d(iD, this.f246967e, this.f246968f) && d(i17, this.f246969g, this.f246970h) && d(BuildConfig.SDK_VERSION_CODE, this.f246963a, this.f246964b) && d(i19, this.f246971i, this.f246972j) && d(i18, this.f246973k, this.f246974l) && d(u3.c(), this.f246979q, this.f246980r) && !f(this.f246975m) && !g(this.f246986x, XWalkEnvironment.l()) && e())) {
            w3.f(b(), "checkMatch, not match");
            return false;
        }
        if (this.f246983u > 0 && x3.g().getInt("IP_TYPE", -2) != this.f246983u) {
            w3.f(b(), "not match user type:" + this.f246983u);
            return false;
        }
        String str2 = this.f246976n;
        if ((str2 == null || str2.trim() == null || this.f246976n.trim().isEmpty() || f(this.f246976n)) ? false : true) {
            w3.f(b(), "not match white device regex:" + this.f246976n);
            return false;
        }
        String str3 = this.f246987y;
        if ((str3 == null || str3.trim() == null || this.f246987y.trim().isEmpty() || g(this.f246987y, XWalkEnvironment.l())) ? false : true) {
            w3.f(b(), "not match white app regex:" + this.f246987y);
            return false;
        }
        if (this.f246981s > 0 || this.f246982t > 0) {
            int iA = f.a();
            if (!d(iA, this.f246981s, this.f246982t)) {
                w3.f(b(), "not match chromium version(" + this.f246981s + ", " + this.f246982t + "), current version is:" + iA);
                return false;
            }
        }
        if ((z17 || !TextUtils.isEmpty(this.E)) && !h(this.E, c())) {
            w3.f(b(), "not match whiteRuntimeAbis, white abis is:" + this.E + ", cur runtime abi is:" + a.b() + ", target runtime abi:" + c());
            return false;
        }
        if ((TextUtils.isEmpty(this.D) || h(this.D, a.a())) ? false : true) {
            w3.f(b(), "not match whiteDeviceAbis, white abis is:" + this.D + ", cur device abi is:" + a.a());
            return false;
        }
        if (!TextUtils.isEmpty(this.G) && h(this.G, c())) {
            w3.f(b(), "not match in blackRuntimeAbis, black abis is:" + this.G + ", cur runtime abi is:" + a.b() + ", target runtime abi:" + c());
            return false;
        }
        if (!TextUtils.isEmpty(this.F) && h(this.F, a.a())) {
            w3.f(b(), "not match in blackDeviceAbis, black abis is:" + this.F + ", cur device abi is:" + a.a());
            return false;
        }
        Bundle bundle = XWalkEnvironment.f321780n;
        synchronized (bundle) {
            i16 = bundle.getInt("clientVersion", 0);
        }
        if (i16 > 0 && !d(i16, this.H, this.I)) {
            w3.f(b(), "not match AppClientVersion(" + this.H + ", " + this.I + "), cur client version is:" + i16);
            return false;
        }
        if ((TextUtils.isEmpty(this.f246962J) || XWalkEnvironment.containsAppInfo(this.f246962J)) ? false : true) {
            w3.f(b(), "not match appInfoWhiteList:" + this.f246962J);
            return false;
        }
        if (!(!TextUtils.isEmpty(this.K) && XWalkEnvironment.containsAppInfo(this.K))) {
            return true;
        }
        w3.f(b(), "not match in appInfoBlackList:" + this.K);
        return false;
    }

    public final String b() {
        String str = this.L;
        if (str == null || "".equals(str)) {
            return "ConfigFilter(" + hashCode() + ")";
        }
        return "ConfigFilter(" + this.L + "|" + hashCode() + ")";
    }

    public String c() {
        return !TextUtils.isEmpty(this.M) ? this.M : a.b();
    }

    public final boolean e() {
        double d16 = this.f246984v;
        if (!(d16 >= 0.0d && d16 < 24.0d)) {
            double d17 = this.f246985w;
            if (!(d17 >= 0.0d && d17 < 24.0d)) {
                return true;
            }
        }
        double dA = b0.a();
        double d18 = this.f246985w;
        if (d18 > 0.0d && dA > d18) {
            return false;
        }
        double d19 = this.f246984v;
        return d19 <= 0.0d || dA >= d19;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Filter{");
        if (this.f246963a != 0) {
            sb6.append("sdkMin=");
            sb6.append(this.f246963a);
        }
        if (this.f246964b != 0) {
            sb6.append(", sdkMax=");
            sb6.append(this.f246964b);
        }
        if (this.f246965c != 0) {
            sb6.append(", apkMin=");
            sb6.append(this.f246965c);
        }
        if (this.f246966d != 0) {
            sb6.append(", apkMax=");
            sb6.append(this.f246966d);
        }
        if (this.f246967e != 0) {
            sb6.append(", usingApkMin=");
            sb6.append(this.f246967e);
        }
        if (this.f246968f != 0) {
            sb6.append(", usingApkMax=");
            sb6.append(this.f246968f);
        }
        if (this.f246969g != 0) {
            sb6.append(", preDownApkMin=");
            sb6.append(this.f246969g);
        }
        if (this.f246970h != 0) {
            sb6.append(", preDownApkMax=");
            sb6.append(this.f246970h);
        }
        if (this.f246971i != 0) {
            sb6.append(", apiMin=");
            sb6.append(this.f246971i);
        }
        if (this.f246972j != 0) {
            sb6.append(", apiMax=");
            sb6.append(this.f246972j);
        }
        if (this.f246973k != 0) {
            sb6.append(", targetApiMin=");
            sb6.append(this.f246973k);
        }
        if (this.f246974l != 0) {
            sb6.append(", targetApiMax=");
            sb6.append(this.f246974l);
        }
        if (this.f246977o != 0) {
            sb6.append(", grayMin=");
            sb6.append(this.f246977o);
        }
        if (this.f246978p != 0) {
            sb6.append(", grayMax=");
            sb6.append(this.f246978p);
        }
        if (this.f246979q != 0) {
            sb6.append(", dayGrayMin=");
            sb6.append(this.f246979q);
        }
        if (this.f246980r != 0) {
            sb6.append(", dayGrayMax=");
            sb6.append(this.f246980r);
        }
        if (this.f246981s != 0) {
            sb6.append(", chromeMin=");
            sb6.append(this.f246981s);
        }
        if (this.f246982t != 0) {
            sb6.append(", chromeMax=");
            sb6.append(this.f246982t);
        }
        if (this.f246983u != 0) {
            sb6.append(", usertype=");
            sb6.append(this.f246983u);
        }
        if (this.f246984v != -1.0d) {
            sb6.append(", hoursStart=");
            sb6.append(this.f246984v);
        }
        if (this.f246985w != -1.0d) {
            sb6.append(", hoursEnd=");
            sb6.append(this.f246985w);
        }
        if (this.f246988z != 0) {
            sb6.append(", x5sdkmin=");
            sb6.append(this.f246988z);
        }
        if (this.A != 0) {
            sb6.append(", x5sdkmax=");
            sb6.append(this.A);
        }
        if (this.B != 0) {
            sb6.append(", x5coremin=");
            sb6.append(this.B);
        }
        if (this.C != 0) {
            sb6.append(", x5coremax=");
            sb6.append(this.C);
        }
        if (this.H != 0) {
            sb6.append(", appClientVerMin=");
            sb6.append(this.H);
        }
        if (this.I != 0) {
            sb6.append(", appClientVerMax=");
            sb6.append(this.I);
        }
        if (!TextUtils.isEmpty(this.f246975m)) {
            sb6.append(", forbidDeviceRegex='");
            sb6.append(this.f246975m);
            sb6.append('\'');
        }
        if (!TextUtils.isEmpty(this.f246976n)) {
            sb6.append(", whiteDeviceRegex='");
            sb6.append(this.f246976n);
            sb6.append('\'');
        }
        if (!TextUtils.isEmpty(this.f246986x)) {
            sb6.append(", forbidAppRegex='");
            sb6.append(this.f246986x);
            sb6.append('\'');
        }
        if (!TextUtils.isEmpty(this.f246987y)) {
            sb6.append(", whiteAppRegex='");
            sb6.append(this.f246987y);
            sb6.append('\'');
        }
        if (!TextUtils.isEmpty(this.D)) {
            sb6.append(", deviceAbis='");
            sb6.append(this.D);
            sb6.append('\'');
        }
        if (!TextUtils.isEmpty(this.E)) {
            sb6.append(", runtimeAbis='");
            sb6.append(this.E);
            sb6.append('\'');
        }
        if (!TextUtils.isEmpty(this.F)) {
            sb6.append(", blackDeviceAbis='");
            sb6.append(this.F);
            sb6.append('\'');
        }
        if (!TextUtils.isEmpty(this.G)) {
            sb6.append(", blackRuntimeAbis='");
            sb6.append(this.G);
            sb6.append('\'');
        }
        if (!TextUtils.isEmpty(this.f246962J)) {
            sb6.append(", appInfoWhiteList='");
            sb6.append(this.f246962J);
            sb6.append('\'');
        }
        if (!TextUtils.isEmpty(this.K)) {
            sb6.append(", appInfoBlackList='");
            sb6.append(this.K);
            sb6.append('\'');
        }
        sb6.append('}');
        return sb6.toString();
    }
}
