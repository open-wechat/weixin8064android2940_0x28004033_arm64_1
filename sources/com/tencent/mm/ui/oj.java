package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.window.embedding.SplitController;
import com.eclipsesource.mmv8.Platform;
import com.huawei.easygo.sdk.EasyGo;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class oj {

    /* renamed from: f */
    public static Boolean f196306f;

    /* renamed from: g */
    public static Boolean f196307g;

    /* renamed from: a */
    public static final Rect f196301a = new Rect(0, 0, 0, 0);

    /* renamed from: b */
    public static boolean f196302b = false;

    /* renamed from: c */
    public static final SparseArray f196303c = new SparseArray(4);

    /* renamed from: d */
    public static final SparseArray f196304d = new SparseArray(4);

    /* renamed from: e */
    public static final Object f196305e = new Object();

    /* renamed from: h */
    public static Boolean f196308h = null;

    /* renamed from: i */
    public static Boolean f196309i = null;

    /* renamed from: j */
    public static Boolean f196310j = null;

    /* renamed from: k */
    public static Boolean f196311k = null;

    /* renamed from: l */
    public static Boolean f196312l = null;

    /* renamed from: m */
    public static Boolean f196313m = null;

    /* renamed from: n */
    public static Boolean f196314n = null;

    /* renamed from: o */
    public static Boolean f196315o = null;

    /* renamed from: p */
    public static Boolean f196316p = null;

    /* renamed from: q */
    public static Boolean f196317q = null;

    /* renamed from: r */
    public static final Method[] f196318r = {null, null};

    /* renamed from: s */
    public static boolean f196319s = false;

    /* renamed from: t */
    public static boolean f196320t = false;

    /* renamed from: u */
    public static Boolean f196321u = null;

    /* renamed from: v */
    public static Boolean f196322v = null;

    /* renamed from: w */
    public static Boolean f196323w = null;

    /* renamed from: x */
    public static Boolean f196324x = null;

    /* renamed from: y */
    public static final String f196325y = "xiaomi&28, redmi&28, samsung&28, vivo&28, oppo&29, huawei&29, honor&29, oneplus&29, meizu&24, smartisan&24, other&29";

    /* renamed from: z */
    public static boolean f196326z = false;
    public static boolean A = false;
    public static Boolean B = null;
    public static Boolean C = null;
    public static Boolean D = null;

    public static boolean A() {
        return B(new v55.n0(new oj$$b()));
    }

    public static boolean B(v55.n0 n0Var) {
        if (com.tencent.mm.sdk.platformtools.aa.f181978a) {
            return true;
        }
        Boolean bool = f196306f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (Q()) {
            f196306f = Boolean.FALSE;
            return false;
        }
        if (qt4.b.c() && R()) {
            f196306f = Boolean.TRUE;
            return true;
        }
        if (qt4.d.g() && W()) {
            f196306f = Boolean.TRUE;
            return true;
        }
        if (eo.e0.h() && d0()) {
            f196306f = Boolean.TRUE;
            return true;
        }
        if ((eo.e0.e() || eo.e0.d()) && Y()) {
            f196306f = Boolean.TRUE;
            return true;
        }
        if (eo.e0.f222301m == null) {
            eo.e0.f222301m = eo.e0.f222289a.contains("lenovo") ? Boolean.TRUE : Boolean.FALSE;
        }
        if (eo.e0.f222301m.booleanValue() && "Lenovo TB-9707F".equalsIgnoreCase(Build.MODEL)) {
            f196306f = Boolean.TRUE;
            return true;
        }
        if (eo.e0.f222302n == null) {
            eo.e0.f222302n = eo.e0.f222289a.contains("eebbk") ? Boolean.TRUE : Boolean.FALSE;
        }
        if (!(eo.e0.f222302n.booleanValue() && "X2".equalsIgnoreCase(Build.MODEL))) {
            if (eo.e0.f222302n == null) {
                eo.e0.f222302n = eo.e0.f222289a.contains("eebbk") ? Boolean.TRUE : Boolean.FALSE;
            }
            if (!(eo.e0.f222302n.booleanValue() && "A2".equalsIgnoreCase(Build.MODEL))) {
                if (((Integer) n0Var.b()).intValue() >= 600) {
                    f196306f = Boolean.TRUE;
                    return true;
                }
                f196306f = Boolean.FALSE;
                return false;
            }
        }
        f196306f = Boolean.TRUE;
        return true;
    }

    public static boolean C() {
        if (I()) {
            return E(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources()) && F();
        }
        if (B == null) {
            B = Boolean.valueOf(com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("dark_mode", false));
        }
        return B.booleanValue() && (G() || F());
    }

    public static boolean D(Configuration configuration) {
        return (configuration.uiMode & 48) == 32;
    }

    public static boolean E(Resources resources) {
        if (!G() && !F()) {
            return false;
        }
        if (!I()) {
            return C();
        }
        if (resources != null) {
            return (resources.getConfiguration().uiMode & 48) == 32;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test is not darkmode, activity is null ", null);
        return false;
    }

    public static boolean F() {
        if (!J() || H()) {
            return false;
        }
        if (!L() && !K()) {
            return false;
        }
        String str = f196325y;
        if (f196324x == null) {
            f196324x = Boolean.FALSE;
            String strJ = null;
            try {
                strJ = qy1.d.g().j("clicfg_dark_mode_brand_api", str, false, false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test darkModeUsableBrandAPI: %s", strJ);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", e16, "darModeUsableBrandAPI", new Object[0]);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
                String lowerCase = Build.BRAND.toLowerCase();
                if (str.contains(lowerCase)) {
                    for (String str2 : strJ.split(",")) {
                        if (str2.contains(lowerCase)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test usable brandAPI: %s", str2);
                            String[] strArrSplit = str2.split("&");
                            if (strArrSplit.length >= 2 && !com.tencent.mm.sdk.platformtools.x8.K0(strArrSplit[1])) {
                                try {
                                    if (Build.VERSION.SDK_INT >= Integer.parseInt(strArrSplit[1])) {
                                        f196324x = Boolean.TRUE;
                                    }
                                } catch (NumberFormatException e17) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", e17, "parse api error!", new Object[0]);
                                }
                            }
                        }
                    }
                } else if (strJ.contains("other") && Build.VERSION.SDK_INT >= 29) {
                    f196324x = Boolean.TRUE;
                }
            }
        }
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return f196324x.booleanValue();
    }

    public static boolean G() {
        return J() && !H() && (L() || K()) && Build.VERSION.SDK_INT >= 26;
    }

    public static boolean H() {
        if (f196323w == null) {
            f196323w = Boolean.FALSE;
            String lowerCase = vn.w0.m().toLowerCase();
            String strJ = qy1.d.g().j("clicfg_dark_mode_disable_device", "", false, true);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strJ) && strJ.contains(lowerCase)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "isDarkModeDisableDevice ture!!!", null);
                f196323w = Boolean.TRUE;
                return true;
            }
        }
        return f196323w.booleanValue();
    }

    public static boolean I() {
        if (!A) {
            f196326z = com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("dark_mode_follow_system", true);
            A = true;
        }
        return f196326z;
    }

    public static boolean J() {
        if (f196321u == null) {
            try {
                if (com.tencent.mm.sdk.platformtools.x8.O(qy1.d.g().j("clicfg_dark_mode_on", "1", false, true), 1) > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test, isDarkModeOn!!", null);
                    f196321u = Boolean.TRUE;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test, isDarkModeOn close!!", null);
                    f196321u = Boolean.FALSE;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", e16, "isDarkModeOn", new Object[0]);
                f196321u = Boolean.FALSE;
            }
        }
        return f196321u.booleanValue();
    }

    public static boolean K() {
        if (f196322v == null) {
            try {
                if (com.tencent.mm.sdk.platformtools.x8.O(qy1.d.g().j("clicfg_dark_mode_unused_on", "1", false, false), 1) > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test, isDarkModeUnusedOn!!", null);
                    f196322v = Boolean.TRUE;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy test, isDarkModeUnusedOn close!!", null);
                    f196322v = Boolean.FALSE;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", e16, "isDarkModeUnusedOn", new Object[0]);
                f196322v = Boolean.FALSE;
            }
        }
        return f196322v.booleanValue();
    }

    public static boolean L() {
        if (C == null) {
            C = Boolean.valueOf(com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("dark_mode_used", false));
        }
        return C.booleanValue();
    }

    public static boolean M(float f16, float f17) {
        return ((double) Math.abs(f16 - f17)) <= 1.0E-5d;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean N(int r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.oj.N(int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean O(android.content.ContentResolver r7) throws android.provider.Settings.SettingNotFoundException {
        /*
            boolean r0 = eo.e0.c()
            java.lang.String r1 = "MicroMsg.huaweiUtil"
            java.lang.String r2 = "hw_fold_display_mode_prepare"
            java.lang.String r3 = "error occur"
            r4 = 0
            r5 = 0
            if (r0 != 0) goto Lf
            goto L17
        Lf:
            int r0 = android.provider.Settings.Global.getInt(r7, r2)     // Catch: java.lang.Exception -> L14
            goto L18
        L14:
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r4)
        L17:
            r0 = r5
        L18:
            r6 = 1
            if (r0 == r6) goto L5e
            boolean r0 = eo.e0.c()
            if (r0 != 0) goto L22
            goto L2a
        L22:
            int r0 = android.provider.Settings.Global.getInt(r7, r2)     // Catch: java.lang.Exception -> L27
            goto L2b
        L27:
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r4)
        L2a:
            r0 = r5
        L2b:
            r1 = 7
            if (r0 == r1) goto L5e
            boolean r0 = eo.e0.b()
            if (r0 != 0) goto L35
            goto L41
        L35:
            java.lang.String r0 = "hn_fold_display_mode_prepare"
            int r0 = android.provider.Settings.Global.getInt(r7, r0)     // Catch: java.lang.Exception -> L3c
            goto L42
        L3c:
            java.lang.String r0 = "MicroMsg.HonorUtil"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r4)
        L41:
            r0 = r5
        L42:
            if (r0 == r6) goto L5e
            boolean r0 = eo.e0.i()
            if (r0 != 0) goto L4b
            goto L57
        L4b:
            java.lang.String r0 = "device_posture"
            int r7 = android.provider.Settings.Global.getInt(r7, r0, r5)     // Catch: java.lang.Exception -> L52
            goto L58
        L52:
            java.lang.String r7 = "MicroMsg.MIUIUtil"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r3, r4)
        L57:
            r7 = r5
        L58:
            r0 = 3
            if (r7 != r0) goto L5c
            goto L5e
        L5c:
            r7 = r5
            goto L5f
        L5e:
            r7 = r6
        L5f:
            boolean r0 = c0()
            if (r0 != 0) goto L6b
            boolean r0 = Z()
            if (r0 == 0) goto Lab
        L6b:
            if (r7 != 0) goto La9
            android.content.Context r7 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 30
            boolean r0 = eo.h.c(r0)
            if (r0 == 0) goto La6
            java.lang.String r0 = "window"
            java.lang.Object r7 = r7.getSystemService(r0)
            android.view.WindowManager r7 = (android.view.WindowManager) r7
            android.view.WindowMetrics r7 = r7.getMaximumWindowMetrics()
            android.graphics.Rect r7 = r7.getBounds()
            int r0 = r7.height()
            float r0 = (float) r0
            int r1 = r7.width()
            float r1 = (float) r1
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L98
            float r0 = r0 / r1
            goto L9a
        L98:
            float r0 = r1 / r0
        L9a:
            r7.toString()
            r7 = 1070973583(0x3fd5c28f, float:1.67)
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 <= 0) goto La6
            r7 = r6
            goto La7
        La6:
            r7 = r5
        La7:
            if (r7 != 0) goto Laa
        La9:
            r5 = r6
        Laa:
            r7 = r5
        Lab:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.UIUtils"
            java.lang.String r2 = "fold isExpand:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.oj.O(android.content.ContentResolver):boolean");
    }

    public static boolean P(Context context) {
        return qk.d(context) || o9.c(context) || context.getResources().getConfiguration().toString().contains("oplus-magic-window") || (t0() && O(context.getContentResolver()));
    }

    public static boolean Q() {
        if (T() || U()) {
            return true;
        }
        if (f196311k == null) {
            String str = Build.BRAND;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !str.toLowerCase().contains("royole")) {
                f196311k = Boolean.FALSE;
            } else {
                String strM = vn.w0.m();
                if (com.tencent.mm.sdk.platformtools.x8.D0(strM, "Royole FlexPai 2") || com.tencent.mm.sdk.platformtools.x8.D0(strM, "ROYOLE Flexi")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "isRoyoleFoldableDevice!!!", null);
                    f196311k = Boolean.TRUE;
                } else {
                    f196311k = Boolean.FALSE;
                }
            }
        }
        if (f196311k.booleanValue() || Z() || X() || S() || c0()) {
            return true;
        }
        if (f196315o == null) {
            if (eo.e0.f222304p == null) {
                eo.e0.f222304p = eo.e0.f222289a.contains("tecno") ? Boolean.TRUE : Boolean.FALSE;
            }
            if (eo.e0.f222304p.booleanValue()) {
                try {
                    if (vn.w1.b("ro.os_foldable_screen_support", 0) == 1) {
                        f196315o = new Boolean(true);
                    } else {
                        f196315o = new Boolean(false);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", e16, "get displayMode failed", new Object[0]);
                    f196315o = new Boolean(false);
                }
            } else {
                f196315o = new Boolean(false);
            }
        }
        if (f196315o == null) {
            f196315o = new Boolean(false);
        }
        return f196315o.booleanValue();
    }

    public static boolean R() throws ClassNotFoundException {
        if (f196316p == null) {
            try {
                Class<?> cls = Class.forName("com.huawei.android.os.SystemPropertiesEx");
                f196316p = Boolean.valueOf("tablet".equals(cls.getMethod("get", String.class, String.class).invoke(cls.newInstance(), "ro.build.characteristics", "")) || com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().hasSystemFeature("com.huawei.software.features.pad"));
            } catch (Exception unused) {
                f196316p = Boolean.FALSE;
            }
        }
        return f196316p.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean S() {
        /*
            java.lang.Boolean r0 = com.tencent.mm.ui.oj.f196309i
            if (r0 != 0) goto L49
            qt4.a r0 = qt4.a.f340144a
            boolean r0 = r0.a()
            if (r0 == 0) goto L45
            java.lang.String r0 = "HNMGI"
            java.lang.String r1 = android.os.Build.DEVICE
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L2d
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = "DIA-AN00"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 != 0) goto L28
            java.lang.String r1 = "MGI-AN00"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L2d
        L28:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.tencent.mm.ui.oj.f196309i = r0
            goto L49
        L2d:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            java.lang.String r1 = "com.hihonor.hardware.sensor.posture"
            boolean r0 = r0.hasSystemFeature(r1)
            if (r0 == 0) goto L40
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.tencent.mm.ui.oj.f196309i = r0
            goto L49
        L40:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.tencent.mm.ui.oj.f196309i = r0
            goto L49
        L45:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.tencent.mm.ui.oj.f196309i = r0
        L49:
            java.lang.Boolean r0 = com.tencent.mm.ui.oj.f196309i
            boolean r0 = r0.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.oj.S():boolean");
    }

    public static boolean T() {
        if (f196308h == null) {
            if (!qt4.b.c() || R()) {
                f196308h = Boolean.FALSE;
            } else {
                String str = Build.DEVICE;
                if (str.equals("HWBAL") || str.equals("unknownQTZ") || str.equals("HWBAL-QL")) {
                    f196308h = Boolean.FALSE;
                } else if (str.equals("HWTAH") || str.equals("HWTAH-C") || str.equals("unknownRLI") || str.equals("unknownTXL") || str.equals("unknownRHA") || str.equals("HWTET") || com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().hasSystemFeature("com.huawei.hardware.sensor.posture")) {
                    f196308h = Boolean.TRUE;
                } else {
                    f196308h = Boolean.FALSE;
                }
            }
        }
        return f196308h.booleanValue();
    }

    public static boolean U() {
        if (f196310j == null) {
            if (qt4.d.g()) {
                try {
                    f196310j = Boolean.valueOf(vn.w1.b("persist.sys.muiltdisplay_type", 0) == 2);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", e16, "get muiltdisplay_type failed", new Object[0]);
                    f196310j = Boolean.FALSE;
                }
            } else {
                f196310j = Boolean.FALSE;
            }
        }
        return f196310j.booleanValue();
    }

    public static boolean V() {
        if (D == null) {
            D = Boolean.valueOf("meizu".equalsIgnoreCase(Build.MANUFACTURER));
        }
        return D.booleanValue();
    }

    public static boolean W() {
        if (!qt4.d.g()) {
            return false;
        }
        String str = Build.DEVICE;
        return str.equals("enuma") || str.equals("elish") || str.equals("nabu");
    }

    public static boolean X() {
        if (f196313m == null) {
            if (eo.e0.e() || eo.e0.d() || eo.e0.f()) {
                PackageManager packageManager = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager();
                if (packageManager.hasSystemFeature("oplus.feature.largescreen.land") || packageManager.hasSystemFeature("oplus.feature.largescreen.port")) {
                    f196313m = Boolean.TRUE;
                } else {
                    f196313m = Boolean.FALSE;
                }
            } else {
                f196313m = Boolean.FALSE;
            }
        }
        return f196313m.booleanValue();
    }

    public static boolean Y() {
        return com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().hasSystemFeature("oplus.hardware.type.tablet");
    }

    public static boolean Z() {
        if (f196312l == null) {
            if (eo.e0.g()) {
                String strM = vn.w0.m();
                if (strM.contains("SM-F9") || strM.contains("SM-W202") || strM.contains("SM-W90")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "isSamsungFoldableDevice!!!", null);
                    f196312l = Boolean.TRUE;
                } else {
                    f196312l = Boolean.FALSE;
                }
            } else {
                f196312l = Boolean.FALSE;
            }
        }
        return f196312l.booleanValue();
    }

    public static boolean a(com.tencent.mm.vfs.r6 r6Var) throws Throwable {
        if (r6Var.m()) {
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(com.tencent.mm.vfs.w6.N(r6Var.o()))) {
                    return !r2.contains("default#default");
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean a0() {
        return (com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static ViewGroup b(Window window, View view) {
        ViewGroup viewGroup;
        ViewParent viewParent = null;
        if (window == null) {
            return null;
        }
        xn.b bVar = new xn.b(window, "mContentRoot", null);
        bVar.b();
        if (bVar.f425451d != null) {
            try {
                viewGroup = (ViewGroup) bVar.a();
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", e16, "", new Object[0]);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            return viewGroup;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != window.getDecorView() && parent != null; parent = parent.getParent()) {
                viewParent = parent;
            }
        }
        if (viewParent == null) {
            View childAt = ((ViewGroup) window.getDecorView()).getChildAt(0);
            if (childAt instanceof ViewGroup) {
                return (ViewGroup) childAt;
            }
            window.clearFlags(Integer.MIN_VALUE);
        }
        return (ViewGroup) viewParent;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0138 A[PHI: r0
  0x0138: PHI (r0v2 java.lang.String) = (r0v0 java.lang.String), (r0v5 java.lang.String) binds: [B:134:0x00b9, B:150:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b0() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.oj.b0():boolean");
    }

    public static int[] c(Bitmap bitmap, int i16, int i17) {
        float[] fArr;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i16, i17, false);
        int i18 = i16 * i17;
        int[] iArr = new int[i18];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, i16, 0, 0, i16, i17);
        float[][] fArr2 = new float[i18][];
        for (int i19 = 0; i19 < i18; i19++) {
            float[] fArr3 = new float[3];
            Color.colorToHSV(iArr[i19], fArr3);
            fArr2[i19] = fArr3;
        }
        int[] iArr2 = new int[8];
        SparseArray sparseArray = new SparseArray();
        for (int i26 = 0; i26 < i18; i26++) {
            int i27 = 1;
            while (true) {
                if (i27 > 7) {
                    break;
                }
                if (fArr2[i26][0] < (i27 / 7.0f) * 360.0f) {
                    iArr2[i27] = iArr2[i27] + 1;
                    List arrayList = (List) sparseArray.get(i27);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(fArr2[i26]);
                    sparseArray.put(i27, arrayList);
                } else {
                    i27++;
                }
            }
        }
        int i28 = -1;
        int i29 = 0;
        for (int i36 = 1; i36 <= 7; i36++) {
            int i37 = iArr2[i36];
            if (i37 > i29) {
                i28 = i36;
                i29 = i37;
            }
        }
        List list = (List) sparseArray.get(i28, new ArrayList());
        if (list.size() > Math.max(i16, i17)) {
            float f16 = Float.MAX_VALUE;
            fArr = null;
            for (int i38 = 0; i38 < list.size(); i38++) {
                if (((float[]) list.get(i38))[2] < f16) {
                    float[] fArr4 = (float[]) list.get(i38);
                    fArr = fArr4;
                    f16 = fArr4[2];
                }
            }
            float f17 = fArr[2];
            if (f17 > 0.15d) {
                float f18 = fArr[1];
                if (f18 > 0.5d) {
                    fArr[1] = f18 - 0.1f;
                    fArr[2] = f17 - 0.1f;
                } else {
                    fArr[2] = f17 - 0.1f;
                }
            }
        } else {
            fArr = (float[]) list.get(0);
            fArr[2] = 0.15f;
        }
        float[] fArr5 = new float[3];
        float f19 = fArr[2];
        if (f19 <= 0.15d) {
            fArr5[0] = fArr[0];
            fArr5[1] = fArr[1];
            fArr5[2] = f19 + 0.7f;
        } else {
            fArr5[0] = fArr[0];
            fArr5[1] = fArr[1];
            if (f19 + 0.5d >= 1.0d) {
                fArr5[2] = f19 - 0.5f;
            } else {
                fArr5[2] = f19 + 0.5f;
            }
        }
        float f26 = fArr5[1];
        if (f26 > 0.5f) {
            fArr5[1] = f26 - 0.1f;
        }
        return new int[]{Color.HSVToColor(fArr), Color.HSVToColor(fArr5)};
    }

    public static boolean c0() {
        if (f196314n == null) {
            if (eo.e0.h() && com.tencent.mm.sdk.platformtools.x8.D0(vn.w1.a("ro.vivo.device.type"), "foldable")) {
                f196314n = Boolean.TRUE;
            } else {
                f196314n = Boolean.FALSE;
            }
        }
        return f196314n.booleanValue();
    }

    public static int d(int i16) {
        int iRound;
        int iRound2;
        int iRound3;
        if (!C()) {
            return i16;
        }
        float[] fArr = new float[3];
        ThreadLocal threadLocal = x3.b.f419666a;
        x3.b.a(Color.red(i16), Color.green(i16), Color.blue(i16), fArr);
        float f16 = fArr[2];
        if (f16 >= 0.45d) {
            return i16;
        }
        float f17 = 1.0f - f16;
        if (f17 > 0.8d) {
            f17 = 0.8f;
        }
        float f18 = fArr[0];
        float fAbs = (1.0f - Math.abs((f17 * 2.0f) - 1.0f)) * fArr[1];
        float f19 = f17 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f18 / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f18) / 60) {
            case 0:
                iRound = Math.round((fAbs + f19) * 255.0f);
                iRound2 = Math.round((fAbs2 + f19) * 255.0f);
                iRound3 = Math.round(f19 * 255.0f);
                break;
            case 1:
                iRound = Math.round((fAbs2 + f19) * 255.0f);
                iRound2 = Math.round((fAbs + f19) * 255.0f);
                iRound3 = Math.round(f19 * 255.0f);
                break;
            case 2:
                iRound = Math.round(f19 * 255.0f);
                iRound2 = Math.round((fAbs + f19) * 255.0f);
                iRound3 = Math.round((fAbs2 + f19) * 255.0f);
                break;
            case 3:
                iRound = Math.round(f19 * 255.0f);
                iRound2 = Math.round((fAbs2 + f19) * 255.0f);
                iRound3 = Math.round((fAbs + f19) * 255.0f);
                break;
            case 4:
                iRound = Math.round((fAbs2 + f19) * 255.0f);
                iRound2 = Math.round(f19 * 255.0f);
                iRound3 = Math.round((fAbs + f19) * 255.0f);
                break;
            case 5:
            case 6:
                iRound = Math.round((fAbs + f19) * 255.0f);
                iRound2 = Math.round(f19 * 255.0f);
                iRound3 = Math.round((fAbs2 + f19) * 255.0f);
                break;
            default:
                iRound3 = 0;
                iRound = 0;
                iRound2 = 0;
                break;
        }
        return Color.rgb(x3.b.h(iRound, 0, 255), x3.b.h(iRound2, 0, 255), x3.b.h(iRound3, 0, 255));
    }

    public static boolean d0() {
        return com.tencent.mm.sdk.platformtools.x8.D0(vn.w1.a("ro.vivo.device.type"), "tablet");
    }

    public static int e() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Method[] methodArr = f196318r;
            Method declaredMethod = methodArr[0];
            if (declaredMethod == null) {
                synchronized (methodArr) {
                    declaredMethod = methodArr[0];
                    if (declaredMethod == null) {
                        declaredMethod = Class.forName("android.view.WindowManagerGlobal").getDeclaredMethod("getWindowManagerService", new Class[0]);
                        declaredMethod.setAccessible(true);
                        methodArr[0] = declaredMethod;
                    }
                }
            }
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Method declaredMethod2 = methodArr[1];
            if (declaredMethod2 == null) {
                synchronized (methodArr) {
                    declaredMethod2 = methodArr[1];
                    if (declaredMethod2 == null) {
                        declaredMethod2 = objInvoke.getClass().getDeclaredMethod("getInitialDisplayDensity", Integer.TYPE);
                        declaredMethod2.setAccessible(true);
                        methodArr[1] = declaredMethod2;
                    }
                }
            }
            return com.tencent.mm.sdk.platformtools.x8.j1((Integer) declaredMethod2.invoke(objInvoke, 0), 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UIUtils", "Exception:%s", e16);
            return 0;
        }
    }

    public static void e0(Window window, boolean z16) {
        if (window == null || window.getDecorView() == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z16 ? systemUiVisibility | 16 : systemUiVisibility & (-17));
    }

    public static int f() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window")).getDefaultDisplay();
        defaultDisplay.getMetrics(displayMetrics);
        Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
        int iMax = 0;
        if (supportedModes != null && supportedModes.length > 0) {
            iMax = Math.max(supportedModes[0].getPhysicalWidth(), supportedModes[0].getPhysicalHeight());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "getDeviceHeight:%s", Integer.valueOf(iMax));
            if (supportedModes.length > 1) {
                int iMax2 = Math.max(supportedModes[1].getPhysicalWidth(), supportedModes[1].getPhysicalHeight());
                if (iMax2 > 0 && iMax > 1440 && iMax2 >= iMax) {
                    iMax = iMax2;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "getDeviceHeightTwo:%s", Integer.valueOf(iMax2));
            }
        }
        if (iMax == 0) {
            ql3.f.INSTANCE.idkeyStat(1055L, 2L, 1L, false);
        }
        return iMax;
    }

    public static boolean f0(Window window, boolean z16) {
        if (window == null || window.getDecorView() == null) {
            return false;
        }
        if (qt4.d.d()) {
            qt4.d.f();
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z16 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        return true;
    }

    public static int g() throws NoSuchFieldException, SecurityException {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window")).getDefaultDisplay();
        defaultDisplay.getMetrics(displayMetrics);
        Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
        int iL0 = 0;
        if (supportedModes != null && supportedModes.length > 0) {
            iL0 = Math.min(supportedModes[0].getPhysicalWidth(), supportedModes[0].getPhysicalHeight());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "getDeviceWidthOne:%s", Integer.valueOf(iL0));
            if (supportedModes.length > 1) {
                int iMin = Math.min(supportedModes[1].getPhysicalWidth(), supportedModes[1].getPhysicalHeight());
                if (iMin > 0 && iL0 > 1440 && iMin < iL0) {
                    iL0 = iMin;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "getDeviceWidthTwo:%s", Integer.valueOf(iMin));
            }
        }
        if (iL0 == 0) {
            ql3.f.INSTANCE.idkeyStat(1055L, 2L, 1L, false);
        }
        if (T() && !y() && l0(displayMetrics) != 0) {
            iL0 = l0(displayMetrics);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "getDeviceWidth:%s", Integer.valueOf(iL0));
        return iL0;
    }

    public static void g0(Context context) {
        if (context instanceof Activity) {
            h0(((Activity) context).getWindow());
        }
    }

    public static Point h(Context context) {
        Point point = new Point();
        if (context == null) {
            return point;
        }
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point);
        return point;
    }

    public static void h0(Window window) {
        if (window == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }

    public static Point i(Context context) {
        Point point = new Point();
        if (context == null) {
            return point;
        }
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getSize(point);
        return point;
    }

    public static boolean i0(View view, View view2) {
        if (!eo.h.c(21)) {
            return true;
        }
        if (view == null || !(view instanceof ViewGroup) || view2 == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return false;
        }
        view.setOnApplyWindowInsetsListener(new pj(view, view2));
        return true;
    }

    public static int j(Context context) {
        int identifier;
        if (!k(context) || (identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID)) <= 0) {
            return 0;
        }
        return Resources.getSystem().getDimensionPixelSize(identifier);
    }

    public static boolean j0(Context context) {
        if (context == null) {
            return false;
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        Point point2 = new Point();
        defaultDisplay.getRealSize(point);
        defaultDisplay.getSize(point2);
        return ((double) ((((float) point.x) * 1.0f) / ((float) point2.x))) >= 1.7d || ((double) ((((float) point.y) * 1.0f) / ((float) point2.y))) >= 1.7d;
    }

    public static boolean k(Context context) {
        return l(context) > 0;
    }

    public static int k0(int i16, int i17, float f16) {
        float f17 = 1.0f - f16;
        return ((((int) (((i16 & 255) * f16) + ((i17 & 255) * f17))) & 255) << 0) | ((((int) ((((i16 >> 24) & 255) * f16) + (((i17 >> 24) & 255) * f17))) & 255) << 24) | ((((int) ((((i16 >> 16) & 255) * f16) + (((i17 >> 16) & 255) * f17))) & 255) << 16) | ((((int) ((((i16 >> 8) & 255) * f16) + (((i17 >> 8) & 255) * f17))) & 255) << 8);
    }

    public static int l(Context context) {
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UIUtils", "getRealBottomHeight, get NULL windowManager", null);
            return 0;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        Point pointH = h(context);
        int iMax = Math.max(point.y, point.x);
        int iMax2 = Math.max(pointH.y, pointH.x);
        Rect rect = new Rect();
        if (context instanceof Activity) {
            ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            iMax = Math.max(rect.bottom - rect.top, rect.right - rect.left);
        }
        return iMax2 - iMax;
    }

    public static int l0(DisplayMetrics displayMetrics) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = DisplayMetrics.class.getDeclaredField("noncompatWidthPixels");
            declaredField.setAccessible(true);
            int iIntValue = ((Integer) declaredField.get(displayMetrics)).intValue();
            Field declaredField2 = DisplayMetrics.class.getDeclaredField("noncompatHeightPixels");
            declaredField2.setAccessible(true);
            int iIntValue2 = ((Integer) declaredField2.get(displayMetrics)).intValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "noncompatWidth, width:%s, height:%s", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            return Math.min(iIntValue, iIntValue2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", e16, "", new Object[0]);
            return 0;
        }
    }

    public static Rect m(Activity activity) {
        Rect rect;
        boolean z16;
        Rect rect2;
        WindowInsets windowInsets;
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int i16 = displayMetrics.widthPixels;
        int i17 = displayMetrics.heightPixels;
        synchronized (oj.class) {
            int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            SparseArray sparseArray = f196304d;
            if (sparseArray.get(rotation) != null) {
                return (Rect) sparseArray.get(rotation);
            }
            Rect rect3 = null;
            if (activity.getWindow() == null) {
                return null;
            }
            if (u(activity, true)) {
                if (Build.VERSION.SDK_INT < 28 || (windowInsets = (WindowInsets) f196303c.get(rotation)) == null || windowInsets.getDisplayCutout() == null) {
                    z16 = false;
                } else {
                    rect3 = new Rect(windowInsets.getDisplayCutout().getSafeInsetLeft(), windowInsets.getDisplayCutout().getSafeInsetTop(), i16 - windowInsets.getDisplayCutout().getSafeInsetRight(), i17 - windowInsets.getDisplayCutout().getSafeInsetBottom());
                    z16 = true;
                }
                if (z16) {
                    rect = rect3;
                } else {
                    int iP = p(activity);
                    if (rotation == 0) {
                        rect2 = new Rect(0, iP, i16, i17);
                    } else if (rotation == 1) {
                        rect2 = new Rect(iP, 0, i16, i17);
                    } else if (rotation == 2) {
                        rect2 = new Rect(0, 0, i16, i17 - iP);
                    } else if (rotation != 3) {
                        rect = new Rect(0, 0, i16, i17);
                    } else {
                        rect2 = new Rect(0, 0, i16 - iP, i17);
                    }
                    rect = rect2;
                }
            } else {
                rect = new Rect(0, 0, i16, i17);
            }
            sparseArray.put(rotation, rect);
            return rect;
        }
    }

    public static void m0(Activity activity, int i16) {
        if (activity == null) {
            return;
        }
        try {
            if (activity.getWindow() == null) {
                return;
            }
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().setStatusBarColor(i16);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", th6, "", new Object[0]);
        }
    }

    public static int n(float f16) {
        return (int) (f() * f16);
    }

    public static void n0(Paint paint) {
        if (paint == null) {
            return;
        }
        paint.setFakeBoldText(true);
    }

    public static int o(float f16) {
        return (int) (g() * f16);
    }

    public static void o0(Paint paint, float f16) {
        if (paint == null) {
            return;
        }
        if (!b0()) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setStrokeWidth(f16);
        } else if (f16 == 0.8f) {
            paint.setFakeBoldText(true);
        }
    }

    public static int p(Context context) {
        return eo.j0.a(context, 25);
    }

    public static void p0(Paint paint) {
        if (paint == null) {
            return;
        }
        if (b0()) {
            paint.setFakeBoldText(true);
        } else {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setStrokeWidth(0.8f);
        }
    }

    public static int q(Context context) {
        int iA = eo.j0.a(context, -1);
        if (iA > 0) {
            Rect rect = new Rect();
            ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int i16 = rect.top;
            if (i16 <= iA) {
                return iA;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UIUtils", "[fixStatusBarHeight] top:%s statusHeight:%s", Integer.valueOf(i16), Integer.valueOf(iA));
            return 0;
        }
        if (!(context instanceof Activity)) {
            return is4.a.b(context, 20);
        }
        Rect rect2 = new Rect();
        Activity activity = (Activity) context;
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect2);
        int height = activity.getWindow().getDecorView().getHeight();
        int[] iArr = new int[2];
        activity.getWindow().getDecorView().getLocationOnScreen(iArr);
        return (height - rect2.height() < 0 || iArr[1] <= 200) ? rect2.top : height - rect2.height();
    }

    public static void q0(Paint paint) {
        if (paint == null) {
            return;
        }
        if (b0()) {
            paint.setFakeBoldText(false);
        } else {
            paint.setStyle(Paint.Style.FILL);
        }
    }

    public static int r(int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "getWidthDp, getDeviceDpi:%d, getWindowDpi:%d, getDeviceWidth:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        if (i16 == 0) {
            return 0;
        }
        if (Q()) {
            DisplayMetrics displayMetrics = js4.e.f284026e;
            if (displayMetrics != null) {
                return Math.round(Math.min(displayMetrics.heightPixels, displayMetrics.widthPixels) / displayMetrics.density);
            }
            return 0;
        }
        if (i16 != i17 && !v()) {
            return Math.round(i18 / (i16 / 160.0f));
        }
        return Math.round(Math.min(r3.heightPixels, r3.widthPixels) / t().density);
    }

    public static void r0(Activity activity) {
        if (activity == null || Build.VERSION.SDK_INT < 26 || !com.tencent.mm.sdk.platformtools.x.r0()) {
            return;
        }
        try {
            boolean zIsScreenWideColorGamut = activity.getResources().getConfiguration().isScreenWideColorGamut();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "isScreenWideColorGamut :" + zIsScreenWideColorGamut, null);
            if (zIsScreenWideColorGamut) {
                activity.getWindow().setColorMode(1);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UIUtils", th6, "setWideColorImageMode", new Object[0]);
        }
    }

    public static int s() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean s0() {
        /*
            java.lang.Boolean r0 = com.tencent.mm.ui.oj.f196317q
            java.lang.String r1 = "MicroMsg.UIUtils"
            if (r0 != 0) goto Lc4
            com.huawei.easygo.sdk.EasyGo r0 = com.tencent.mm.ui.qk.f196400a
            if (r0 != 0) goto Lf
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            com.tencent.mm.ui.qk.b(r0)
        Lf:
            com.hihonor.easygo.sdk.EasyGo r0 = com.tencent.mm.ui.m7.f195949a
            if (r0 != 0) goto L18
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            com.tencent.mm.ui.m7.b(r0)
        L18:
            boolean r0 = com.tencent.mm.ui.qk.c()
            boolean r2 = com.tencent.mm.ui.m7.c()
            com.miui.easygo.sdk.EasyGo r3 = com.tencent.mm.ui.o9.f196274a
            if (r3 != 0) goto L35
            boolean r3 = U()
            if (r3 != 0) goto L30
            boolean r3 = W()
            if (r3 == 0) goto L35
        L30:
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            com.tencent.mm.ui.o9.b(r3)
        L35:
            java.util.List r3 = com.tencent.mm.ui.o9.f196275b
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L56
            int r3 = r3.size()
            if (r3 <= 0) goto L56
            java.util.List r3 = com.tencent.mm.ui.o9.f196275b
            r3.get(r5)
            java.util.List r3 = com.tencent.mm.ui.o9.f196275b
            java.lang.Object r3 = r3.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r3 != 0) goto L56
            r3 = r4
            goto L57
        L56:
            r3 = r5
        L57:
            boolean r6 = d0()
            if (r6 != 0) goto L66
            boolean r6 = c0()
            if (r6 != 0) goto L66
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            goto L70
        L66:
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r6 = com.tencent.mm.ui.dk.b(r6)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
        L70:
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L84
            boolean r6 = c0()
            if (r6 != 0) goto L82
            boolean r6 = d0()
            if (r6 == 0) goto L84
        L82:
            r6 = r4
            goto L85
        L84:
            r6 = r5
        L85:
            gb.a r7 = com.tencent.mm.ui.uf.f197710a
            if (r7 != 0) goto L8e
            android.content.Context r7 = com.tencent.mm.sdk.platformtools.a3.f181960a
            com.tencent.mm.ui.uf.c(r7)
        L8e:
            boolean r7 = com.tencent.mm.ui.uf.b()
            java.lang.Boolean r8 = new java.lang.Boolean
            if (r0 != 0) goto La6
            if (r2 != 0) goto La6
            if (r3 != 0) goto La6
            if (r6 != 0) goto La6
            if (r7 != 0) goto La6
            boolean r2 = t0()
            if (r2 == 0) goto La5
            goto La6
        La5:
            r4 = r5
        La6:
            r8.<init>(r4)
            com.tencent.mm.ui.oj.f196317q = r8
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r6)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r8, r0, r2, r3, r4}
            java.lang.String r2 = "supportMagicWindow:%s, hwInitSucceed:%s, miUIInitSucceed:%s, vivoInMagicWindow:%s, oppoInitSucceed:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
        Lc4:
            java.lang.Boolean r0 = com.tencent.mm.ui.oj.f196317q
            boolean r0 = r0.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "supportMagicWindow:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            java.lang.Boolean r0 = com.tencent.mm.ui.oj.f196317q
            boolean r0 = r0.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.oj.s0():boolean");
    }

    public static DisplayMetrics t() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static boolean t0() {
        boolean z16 = false;
        if (eo.h.c(31)) {
            if (SplitController.INSTANCE.getInstance().isSplitSupported() && ui.h()) {
                z16 = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "supportSplit\uff1a%s", Boolean.valueOf(z16));
        }
        return z16;
    }

    public static boolean u(Context context, boolean z16) {
        boolean z17;
        DisplayCutout displayCutout;
        List<Rect> boundingRects;
        boolean z18 = true;
        if (!qt4.g.a(context)) {
            if (!(context == null ? false : context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism")) && !qt4.b.b(context)) {
                if (context != null && (context instanceof Activity)) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        f196302b = com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("has_cutout", false);
                        Activity activity = (Activity) context;
                        View decorView = activity.getWindow().getDecorView();
                        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
                        synchronized (f196305e) {
                            SparseArray sparseArray = f196303c;
                            WindowInsets rootWindowInsets = (WindowInsets) sparseArray.get(rotation);
                            if (rootWindowInsets == null) {
                                if (com.tencent.mm.sdk.platformtools.x3.e() && decorView.isAttachedToWindow()) {
                                    rootWindowInsets = decorView.getRootWindowInsets();
                                    sparseArray.put(rotation, decorView.getRootWindowInsets());
                                } else if (z16 && !com.tencent.mm.sdk.platformtools.x3.e() && decorView.isAttachedToWindow()) {
                                    rootWindowInsets = (WindowInsets) new qj(500L, null, decorView).a(new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()));
                                    sparseArray.put(rotation, rootWindowInsets);
                                } else {
                                    Activity activity2 = (Activity) context;
                                    if (activity2.isFinishing() || activity2.isDestroyed()) {
                                        z17 = f196302b;
                                    } else {
                                        ck ckVarC = ck.c((Activity) context, true);
                                        ckVarC.a(new rj(rotation, decorView, ckVarC));
                                        z17 = f196302b;
                                    }
                                }
                            }
                            if (rootWindowInsets != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null && (boundingRects = displayCutout.getBoundingRects()) != null && boundingRects.size() > 0) {
                                f196302b = true;
                                com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("has_cutout", f196302b);
                            }
                        }
                    } else {
                        f196302b = context.getPackageManager().hasSystemFeature("android.hardware.notch_support");
                    }
                    z17 = f196302b;
                } else {
                    z17 = false;
                }
                if (!z17) {
                    z18 = false;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "hasCutOut:%s", Boolean.valueOf(z18));
        return z18;
    }

    public static void u0() {
        f196326z = com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getBoolean("dark_mode_follow_system", true);
    }

    public static boolean v() {
        String str = Build.BRAND;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.contains("huawei") && !lowerCase.contains("honor")) {
            return false;
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 != 26 && i16 != 27) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "dancy huaweiSpecial!!", null);
        return true;
    }

    public static void v0() {
        if (qk.f196400a == null) {
            qk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        boolean zC = qk.c();
        if (m7.f195949a == null) {
            m7.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        boolean zC2 = m7.c();
        Boolean bool = f196317q;
        if (bool != null) {
            f196317q = new Boolean(bool.booleanValue() || zC || zC2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UIUtils", "updateSupportMagicWindow!", null);
    }

    public static boolean w() {
        return x(new v55.n0(new oj$$a()));
    }

    public static boolean x(v55.n0 n0Var) {
        Boolean bool = f196307g;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (((Integer) n0Var.b()).intValue() > 550) {
            f196307g = Boolean.TRUE;
            return true;
        }
        f196307g = Boolean.FALSE;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean y() {
        /*
            boolean r0 = s0()
            r1 = 0
            if (r0 != 0) goto Lf
            boolean r0 = t0()
            if (r0 == 0) goto Le
            goto Lf
        Le:
            return r1
        Lf:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r0 = com.tencent.mm.ui.qk.d(r0)
            r2 = 1
            if (r0 != 0) goto L78
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            boolean r0 = com.tencent.mm.ui.o9.c(r0)
            if (r0 != 0) goto L78
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            if (r0 == 0) goto L47
            boolean r3 = d0()
            if (r3 != 0) goto L31
            boolean r3 = c0()
            if (r3 != 0) goto L31
            goto L47
        L31:
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "multi-landscape"
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L47
            r0 = r2
            goto L48
        L47:
            r0 = r1
        L48:
            if (r0 != 0) goto L78
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "oplus-magic-window"
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L78
            boolean r0 = t0()
            if (r0 == 0) goto L79
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.ContentResolver r0 = r0.getContentResolver()
            boolean r0 = O(r0)
            if (r0 != 0) goto L78
            boolean r0 = A()
            if (r0 == 0) goto L79
        L78:
            r1 = r2
        L79:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "MicroMsg.UIUtils"
            java.lang.String r3 = "inMagicWindowMode:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.oj.y():boolean");
    }

    public static boolean z(int i16) {
        EasyGo easyGo = qk.f196400a;
        if (easyGo != null && qk.a(easyGo, i16) == 2) {
            return true;
        }
        com.miui.easygo.sdk.EasyGo easyGo2 = o9.f196274a;
        if (easyGo2 != null && o9.a(easyGo2, i16) == 2) {
            return true;
        }
        if (dk.f195415b != null && (d0() || c0()) && dk.a(i16) == 2) {
            return true;
        }
        if (uf.f197710a != null && uf.a(i16) == 2) {
            return true;
        }
        return m7.f195949a != null && m7.c() && m7.a(m7.f195949a, i16) == 2;
    }
}
