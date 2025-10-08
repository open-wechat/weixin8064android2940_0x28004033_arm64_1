package gg5;

import android.os.Build;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f246891a;

    /* renamed from: b, reason: collision with root package name */
    public static String f246892b;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0089 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a() {
        /*
            java.lang.String r0 = "AbiUtil"
            java.lang.String r1 = gg5.a.f246891a
            if (r1 != 0) goto L85
            java.lang.String[] r1 = android.os.Build.SUPPORTED_ABIS     // Catch: java.lang.Throwable -> L12 java.lang.NoSuchFieldError -> L19
            r2 = 0
            r1 = r1[r2]     // Catch: java.lang.Throwable -> L12 java.lang.NoSuchFieldError -> L19
            java.lang.String r1 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L12 java.lang.NoSuchFieldError -> L19
            gg5.a.f246891a = r1     // Catch: java.lang.Throwable -> L12 java.lang.NoSuchFieldError -> L19
            goto L2b
        L12:
            r1 = move-exception
            java.lang.String r2 = "getDeviceAbi failed, Build.SUPPORTED_ABIS error"
            gg5.w3.d(r0, r2, r1)
            goto L2b
        L19:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getDeviceAbi failed, Build.SUPPORTED_ABIS NoSuchFieldError:"
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            gg5.w3.c(r0, r1)
        L2b:
            java.lang.String r1 = gg5.a.f246891a
            if (r1 != 0) goto L72
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = "getprop ro.product.cpu.abi"
            java.lang.Process r2 = r2.exec(r3)     // Catch: java.lang.Throwable -> L5a
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L5a
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Throwable -> L5a
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L5a
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L55
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L53
            java.lang.String r1 = r1.toLowerCase()     // Catch: java.lang.Throwable -> L53
            gg5.a.f246891a = r1     // Catch: java.lang.Throwable -> L53
            goto L63
        L53:
            r1 = move-exception
            goto L5e
        L55:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
            goto L5e
        L5a:
            r2 = move-exception
            r3 = r1
            r1 = r2
            r2 = r3
        L5e:
            java.lang.String r4 = "getDeviceAbi failed, error"
            gg5.w3.d(r0, r4, r1)     // Catch: java.lang.Throwable -> L6a
        L63:
            gg5.v.l(r3)
            gg5.v.l(r2)
            goto L72
        L6a:
            r0 = move-exception
            gg5.v.l(r3)
            gg5.v.l(r2)
            throw r0
        L72:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Device ABI: "
            r1.<init>(r2)
            java.lang.String r2 = gg5.a.f246891a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            gg5.w3.f(r0, r1)
        L85:
            java.lang.String r0 = gg5.a.f246891a
            if (r0 != 0) goto L8b
            java.lang.String r0 = ""
        L8b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gg5.a.a():java.lang.String");
    }

    public static String b() {
        if (f246892b == null) {
            try {
                String lowerCase = Build.CPU_ABI.toLowerCase();
                if ("armeabi".equals(lowerCase) || "armeabi-v7a".equals(lowerCase)) {
                    f246892b = "armeabi-v7a";
                } else if ("arm64-v8a".equals(lowerCase)) {
                    f246892b = "arm64-v8a";
                } else if ("x86".equals(lowerCase)) {
                    f246892b = "x86";
                } else if ("x86_64".equals(lowerCase)) {
                    f246892b = "x86_64";
                } else {
                    f246892b = lowerCase;
                }
            } catch (Throwable th6) {
                w3.d("AbiUtil", "get abi from cpu_abi failed, error", th6);
            }
            if (TextUtils.isEmpty(f246892b)) {
                try {
                    String lowerCase2 = System.getProperty("os.arch").toLowerCase();
                    if ("x86".equals(lowerCase2) || "i686".equals(lowerCase2) || "i386".equals(lowerCase2) || "ia32".equals(lowerCase2)) {
                        f246892b = "x86";
                    } else {
                        if ("x64".equals(lowerCase2) || "x86_64".equals(lowerCase2)) {
                            String strA = a();
                            if (strA.equals("arm64-v8a") || strA.equals("x86_64")) {
                                f246892b = "x86_64";
                            } else {
                                f246892b = "x86";
                            }
                        } else if ("armv7l".equals(lowerCase2) || "armeabi".equals(lowerCase2) || "armeabi-v7a".equals(lowerCase2)) {
                            f246892b = "armeabi-v7a";
                        } else if ("aarch64".equals(lowerCase2) || "armv8".equals(lowerCase2) || "arm64".equals(lowerCase2)) {
                            String strA2 = a();
                            if (strA2.equals("arm64-v8a") || strA2.equals("x86_64")) {
                                f246892b = "arm64-v8a";
                            } else {
                                f246892b = "armeabi-v7a";
                            }
                        } else {
                            f246892b = "arch:" + lowerCase2;
                        }
                    }
                } catch (Throwable th7) {
                    w3.d("AbiUtil", "get abi from os.arch failed, error", th7);
                }
            }
            if (f246892b.equals("armeabi-v7a")) {
                if (c()) {
                    f246892b = "x86";
                }
            } else if (f246892b.equals("arm64-v8a") && c()) {
                f246892b = "x86_64";
            }
            w3.f("AbiUtil", "Runtime ABI: " + f246892b);
        }
        return f246892b;
    }

    public static boolean c() {
        String strA = a();
        return strA.equals("x86") || strA.equals("x86_64");
    }
}
