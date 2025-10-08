package gg5;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.webkit.WebView;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static int f246916a;

    /* renamed from: b, reason: collision with root package name */
    public static int f246917b;

    /* renamed from: c, reason: collision with root package name */
    public static int f246918c;

    /* renamed from: d, reason: collision with root package name */
    public static final c f246919d = new c(new f$$a());

    public static int a() {
        int iD;
        if (f246916a <= 0) {
            int iC = c();
            if (iC > 0) {
                f246916a = iC;
                return iC;
            }
            int i16 = f246917b;
            if (i16 <= 0) {
                i16 = 0;
                try {
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        String userAgentString = new WebView(XWalkEnvironment.f321769c).getSettings().getUserAgentString();
                        if (userAgentString != null) {
                            String[] strArrSplit = userAgentString.split("Chrome/");
                            if (strArrSplit.length != 0 && ((strArrSplit.length != 1 || strArrSplit[0].length() != userAgentString.length()) && (iD = d(strArrSplit[1])) > 0)) {
                                w3.f("ChromiumVersionUtil", "getVersionByUserAgent, version:" + iD);
                                f246917b = iD;
                                i16 = iD;
                            }
                        }
                    } else {
                        w3.c("ChromiumVersionUtil", "getVersionByUserAgent NOT IN UI THREAD");
                    }
                } catch (Throwable th6) {
                    w3.d("ChromiumVersionUtil", "getVersionByUserAgent failed, error:", th6);
                }
            }
            if (i16 > 0) {
                f246916a = i16;
                return i16;
            }
        }
        return f246916a;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b() {
        /*
            gg5.c r0 = gg5.f.f246919d
            java.lang.String r1 = "Get value failed. msg:"
            java.lang.Object r2 = r0.f246900a
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L15
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L18
            java.lang.Object r2 = r0.f246900a
            goto L51
        L15:
            if (r2 == 0) goto L18
            goto L51
        L18:
            monitor-enter(r0)
            java.lang.Object r2 = r0.f246900a     // Catch: java.lang.Throwable -> L54
            boolean r3 = r2 instanceof java.lang.String     // Catch: java.lang.Throwable -> L54
            if (r3 == 0) goto L2b
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2     // Catch: java.lang.Throwable -> L54
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L54
            if (r2 != 0) goto L2f
            java.lang.Object r2 = r0.f246900a     // Catch: java.lang.Throwable -> L54
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            goto L51
        L2b:
            if (r2 == 0) goto L2f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            goto L51
        L2f:
            java.util.concurrent.Callable r2 = r0.f246901b     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L54
            java.lang.Object r2 = r2.call()     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L54
            r0.f246900a = r2     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L54
            goto L4e
        L38:
            r2 = move-exception
            java.lang.String r3 = "Stash"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L54
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L54
            java.lang.String r1 = r2.getMessage()     // Catch: java.lang.Throwable -> L54
            r4.append(r1)     // Catch: java.lang.Throwable -> L54
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L54
            gg5.w3.c(r3, r1)     // Catch: java.lang.Throwable -> L54
        L4e:
            java.lang.Object r2 = r0.f246900a     // Catch: java.lang.Throwable -> L54
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
        L51:
            java.lang.String r2 = (java.lang.String) r2
            return r2
        L54:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gg5.f.b():java.lang.String");
    }

    public static int c() {
        int iD;
        int i16 = f246918c;
        if (i16 > 0) {
            return i16;
        }
        Context context = XWalkEnvironment.f321769c;
        if (context != null) {
            PackageManager packageManager = context.getPackageManager();
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo("com.android.webview", 0);
                if (packageInfo != null) {
                    int iD2 = d(packageInfo.versionName);
                    if (iD2 > 0) {
                        f246918c = iD2;
                        w3.f("ChromiumVersionUtil", "getVersionByPackageInfo, version:" + iD2 + ", packageName:com.android.webview");
                        return f246918c;
                    }
                } else {
                    PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.webview", 0);
                    if (packageInfo2 != null && (iD = d(packageInfo2.versionName)) > 0) {
                        f246918c = iD;
                        w3.f("ChromiumVersionUtil", "getVersionByPackageInfo, version:" + iD + ", packageName:com.google.android.webview");
                        return f246918c;
                    }
                }
            } catch (Throwable th6) {
                w3.g("ChromiumVersionUtil", "getVersionByPackageInfo failed, error:" + th6);
            }
        } else {
            w3.f("ChromiumVersionUtil", "getVersionByPackageInfo, invalid context");
        }
        return 0;
    }

    public static int d(String str) {
        if (str != null && !str.isEmpty()) {
            w3.f("ChromiumVersionUtil", "getVersionFromVersionName, versionName:".concat(str));
            try {
                return Integer.parseInt(str.split("\\.")[0]);
            } catch (Throwable th6) {
                w3.d("ChromiumVersionUtil", "getVersionFromVersionName failed, versionName:" + str + ", error:", th6);
            }
        }
        return 0;
    }

    public static int e() {
        int iC;
        if (f246916a > 0 || (iC = c()) <= 0) {
            return f246916a;
        }
        f246916a = iC;
        return iC;
    }
}
