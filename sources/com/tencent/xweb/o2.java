package com.tencent.xweb;

import android.content.SharedPreferences;
import android.os.Bundle;
import gg5.w3;
import gg5.x3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class o2 {

    /* renamed from: a */
    public static Boolean f204352a = null;

    /* renamed from: b */
    public static String f204353b = null;

    /* renamed from: c */
    public static String f204354c = "Default";

    /* renamed from: d */
    public static boolean f204355d;

    /* JADX WARN: Removed duplicated region for block: B:46:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a() {
        /*
            boolean r0 = com.tencent.xweb.WebView.f204181q
            if (r0 == 0) goto L2f
            boolean r0 = com.tencent.xweb.WebView.K0()
            if (r0 == 0) goto L2f
            bg5.l r0 = bg5.k.f15783a
            java.lang.Class<com.tencent.xweb.j1> r1 = com.tencent.xweb.j1.class
            monitor-enter(r1)
            int r2 = com.tencent.xweb.j1.f204304b     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 80035(0x138a3, float:1.12153E-40)
            java.lang.Object r0 = r0.g(r2, r1)
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L2f
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L30
        L2c:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L2f:
            r0 = 1
        L30:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "canModifyProfileNameNow, isXWebCoreInited:"
            r1.<init>(r2)
            boolean r2 = com.tencent.xweb.WebView.f204181q
            r1.append(r2)
            java.lang.String r2 = ", isXWebView:"
            r1.append(r2)
            boolean r2 = com.tencent.xweb.WebView.K0()
            r1.append(r2)
            java.lang.String r2 = ", PinusCount:"
            r1.append(r2)
            java.lang.Class<com.tencent.xweb.j1> r2 = com.tencent.xweb.j1.class
            monitor-enter(r2)
            int r3 = com.tencent.xweb.j1.f204304b     // Catch: java.lang.Throwable -> L68
            monitor-exit(r2)
            r1.append(r3)
            java.lang.String r2 = ", ret:"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "XWebMultiProfile"
            gg5.w3.f(r2, r1)
            return r0
        L68:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.xweb.o2.a():boolean");
    }

    public static synchronized void b() {
        if (f204355d) {
            return;
        }
        f204355d = true;
        SharedPreferences sharedPreferencesA = x3.a("xweb_multi_profile", false);
        u0 u0Var = t0.f204586a;
        if (x3.f().getInt("multiProfileMode", -1) != -1) {
            w3.c("XWebMultiProfile", "initMultiProfile, debug mode:" + x3.f().getInt("multiProfileMode", -1));
            if (x3.f().getInt("multiProfileMode", -1) == 1) {
                d(true, sharedPreferencesA);
                return;
            } else if (x3.f().getInt("multiProfileMode", -1) == 0) {
                d(false, sharedPreferencesA);
                return;
            }
        }
        if (gg5.b1.c()) {
            if (b.m().h("multi_profile_switch", WebView.getModuleName(), false)) {
                w3.f("XWebMultiProfile", "initMultiProfile, return true.");
                d(true, sharedPreferencesA);
                return;
            } else {
                w3.c("XWebMultiProfile", "initMultiProfile, config switch has been turned off.");
                d(false, sharedPreferencesA);
                return;
            }
        }
        boolean zC = c();
        w3.c("XWebMultiProfile", "initMultiProfile, only main process can update multi profile mmkv, isSupportMMSP: " + zC);
        Boolean boolValueOf = Boolean.valueOf(zC);
        Bundle bundle = XWalkEnvironment.f321778l;
        synchronized (bundle) {
            bundle.putBoolean("multiProfile", boolValueOf.booleanValue());
        }
    }

    public static boolean c() {
        if (f204352a == null) {
            SharedPreferences sharedPreferencesA = x3.a("xweb_multi_profile", false);
            if (sharedPreferencesA == null) {
                w3.f("XWebMultiProfile", "isSupportMultiProfile, sp is null");
                return false;
            }
            f204352a = Boolean.valueOf(sharedPreferencesA.getBoolean("SP_KEY_MULTI_PROFILE", false));
            w3.f("XWebMultiProfile", "isSupportMultiProfile, sIsSupportMultiProfile: " + f204352a);
        }
        return f204352a.booleanValue();
    }

    public static void d(boolean z16, SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            w3.f("XWebMultiProfile", "saveMultiProfileStateIfNeed, set sp key: SP_KEY_MULTI_PROFILE, value: " + z16);
            sharedPreferences.edit().putBoolean("SP_KEY_MULTI_PROFILE", z16).commit();
            Boolean boolValueOf = Boolean.valueOf(z16);
            Bundle bundle = XWalkEnvironment.f321778l;
            synchronized (bundle) {
                bundle.putBoolean("multiProfile", boolValueOf.booleanValue());
            }
            f204352a = Boolean.valueOf(z16);
        } else {
            w3.f("XWebMultiProfile", "saveMultiProfileStateIfNeed, sp is null");
            f204352a = Boolean.FALSE;
        }
        eg5.h0.d("multi_profile_update", f204352a.booleanValue() ? 1 : 0, 0);
    }

    public static synchronized boolean e(String str) {
        boolean zF;
        b();
        zF = f(str, false);
        if (!zF) {
            dg5.l.a(0, 1, c());
        }
        return zF;
    }

    public static synchronized boolean f(String str, boolean z16) {
        w3.f("XWebMultiProfile", "setProfileNameInner, profileName:" + str);
        if (str != null && !str.isEmpty()) {
            f204353b = str;
            if (!c() && !z16) {
                w3.c("XWebMultiProfile", "setProfileNameInner, Command switch not turned on, use Default.");
                return false;
            }
            if (f204354c.equals(str)) {
                w3.f("XWebMultiProfile", "setProfileNameInner, profileName: " + str + " has already been set.");
                return true;
            }
            if (!f204354c.equals("Default") && !z16) {
                w3.c("XWebMultiProfile", "setProfileNameInner, dangerous multiple times call, old profileName: " + f204354c + ", new profileName: " + str);
                dg5.l.a(1, 1, c());
            }
            if (!a()) {
                w3.c("XWebMultiProfile", "setProfileNameInner, current pinus state does not support profile name changes.");
                dg5.l.a(12, 1, c());
            }
            f204354c = str;
            if (!WebView.f204181q) {
                w3.f("XWebMultiProfile", "setProfileNameInner, may not have finished initializing.");
                Bundle bundle = XWalkEnvironment.f321778l;
                synchronized (bundle) {
                    bundle.putString("profileName", str);
                }
                return true;
            }
            try {
                zf5.i iVarC = zf5.j.c(WebView.getCurrentModuleLastInitWebCoreType());
                if (iVarC != null) {
                    synchronized (WebView.class) {
                        gg5.b1.e(new WebView$$a(iVarC));
                    }
                }
                if (WebView.K0()) {
                    p2.c("profile-name", str);
                } else {
                    w3.f("XWebMultiProfile", "setProfileNameInner, Sys webview only need update ProfileStore.");
                }
                return true;
            } catch (Exception e16) {
                w3.d("XWebMultiProfile", "setProfileNameInner, XWeb error:", e16);
                return false;
            }
        }
        return false;
    }
}
