package com.tencent.mm.ui;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.WindowManager;
import androidx.window.embedding.ActivityFilter;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.SplitController;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
public abstract class ui {

    /* renamed from: a, reason: collision with root package name */
    public static SplitController f197713a;

    /* renamed from: b, reason: collision with root package name */
    public static Set f197714b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f197715c;

    public static void a(Activity activity, boolean z16, boolean z17) {
        if (!oj.t0() || eo.h.a(31)) {
            return;
        }
        if (f197713a == null) {
            c();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SplitUtil", "exitSplit!!", null);
        Intent intent = activity.getIntent();
        if (z17) {
            activity.finish();
        }
        intent.removeFlags(4096);
        if (z16) {
            intent.removeFlags(268435456);
            intent.removeFlags(32768);
            if (eo.e0.g()) {
                intent.removeFlags(142606336);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/SplitUtil", "exitSplit", "(Landroid/app/Activity;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/SplitUtil", "exitSplit", "(Landroid/app/Activity;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (z16) {
            d(activity.getClass(), 0);
        }
    }

    public static boolean b(Activity activity) {
        if (!oj.t0() || Build.VERSION.SDK_INT < 30) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(activity.isInMultiWindowMode());
        Boolean boolValueOf2 = Boolean.valueOf(((WindowManager) activity.getSystemService("window")).getCurrentWindowMetrics().getBounds().left > 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SplitUtil", "inSplit isRight:%s, inMultiWindowMode:%s", boolValueOf2, boolValueOf);
        return boolValueOf.booleanValue() && boolValueOf2.booleanValue();
    }

    public static void c() {
        if (f197713a == null) {
            f197713a = SplitController.INSTANCE.getInstance();
        }
    }

    public static void d(Class cls, int i16) {
        if (oj.t0() && oj.y()) {
            if (f197713a == null) {
                c();
            }
            if (f197713a == null) {
                return;
            }
            HashSet hashSet = new HashSet();
            f197714b = hashSet;
            hashSet.add(new ActivityFilter(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, cls != null ? cls.getName() : "*"), null));
            f197713a.registerRule(new ActivityRule(f197714b, i16 == 0));
        }
    }

    public static void e(String str, int i16) {
        if (f197713a == null) {
            c();
        }
        if (f197713a == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        f197714b = hashSet;
        hashSet.add(new ActivityFilter(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, str), null));
        f197713a.registerRule(new ActivityRule(f197714b, i16 == 0));
    }

    public static void f(Activity activity, boolean z16) {
        g(activity, z16, true, null);
    }

    public static void g(Activity activity, boolean z16, boolean z17, ti tiVar) {
        if (oj.t0() && Build.VERSION.SDK_INT >= 26) {
            if (b(activity)) {
                a(activity, z16, z17);
                if (tiVar != null) {
                    tiVar.b();
                    return;
                }
                return;
            }
            i(activity, z16, z17);
            if (tiVar != null) {
                tiVar.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean h() {
        /*
            java.lang.String r0 = "MicroMsg.SplitUtil"
            java.lang.Boolean r1 = com.tencent.mm.ui.ui.f197715c
            if (r1 != 0) goto Lc2
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            com.tencent.mm.ui.ui.f197715c = r1
            r1 = 0
            r2 = 0
            qy1.d r3 = qy1.d.g()     // Catch: java.lang.Exception -> L26
            java.lang.String r4 = "clicfg_12l_support_device"
            java.lang.String r5 = "xiaomi, redmi, samsung, lenovo, nubia, zte, leiainc"
            r6 = 1
            java.lang.String r3 = r3.j(r4, r5, r1, r6)     // Catch: java.lang.Exception -> L26
            java.lang.String r4 = "supportDevice:%s"
            java.lang.Object[] r5 = new java.lang.Object[]{r3}     // Catch: java.lang.Exception -> L24
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r5)     // Catch: java.lang.Exception -> L24
            goto L2f
        L24:
            r4 = move-exception
            goto L28
        L26:
            r4 = move-exception
            r3 = r2
        L28:
            java.lang.String r5 = "split supportDevice"
            java.lang.Object[] r6 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r4, r5, r6)
        L2f:
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r4 != 0) goto Lc2
            java.lang.String r4 = android.os.Build.BRAND
            java.lang.String r4 = r4.toLowerCase()
            java.lang.String r5 = ","
            java.lang.String[] r3 = r3.split(r5)
            int r5 = r3.length
        L42:
            if (r1 >= r5) goto Lc2
            r6 = r3[r1]
            boolean r6 = r6.contains(r4)
            if (r6 == 0) goto Lbf
            java.lang.String r6 = "samsung"
            boolean r6 = r4.equals(r6)
            if (r6 == 0) goto L69
            long r6 = android.os.Build.TIME
            r8 = 1663862400000(0x18365ed6400, double:8.22057251247E-312)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto Lbf
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            com.tencent.mm.ui.ui.f197715c = r6
            java.lang.String r6 = "isSupportBrand!! samsung"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r2)
            goto Lbf
        L69:
            java.lang.String r6 = "lenovo"
            boolean r6 = r4.equals(r6)
            if (r6 == 0) goto L8c
            long r6 = android.os.Build.TIME
            r8 = 1724092996000(0x1916bf359a0, double:8.51815119559E-312)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto Lbf
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 34
            if (r6 < r7) goto Lbf
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            com.tencent.mm.ui.ui.f197715c = r6
            java.lang.String r6 = "isSupportBrand!! lenovo"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r2)
            goto Lbf
        L8c:
            java.lang.String r6 = "nubia"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto Lb0
            java.lang.String r6 = "zte"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto Lb0
            java.lang.String r6 = "leiainc"
            boolean r6 = r4.equals(r6)
            if (r6 == 0) goto La6
            goto Lb0
        La6:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            com.tencent.mm.ui.ui.f197715c = r6
            java.lang.String r6 = "isSupportBrand!!"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r2)
            goto Lbf
        Lb0:
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 33
            if (r6 < r7) goto Lbf
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            com.tencent.mm.ui.ui.f197715c = r6
            java.lang.String r6 = "isSupportBrand!! zhongxing"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r2)
        Lbf:
            int r1 = r1 + 1
            goto L42
        Lc2:
            java.lang.Boolean r0 = com.tencent.mm.ui.ui.f197715c
            boolean r0 = r0.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.ui.h():boolean");
    }

    public static void i(Activity activity, boolean z16, boolean z17) {
        if (oj.t0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SplitUtil", "toSplit!! newTask:%s", Boolean.valueOf(z16));
            if (f197713a == null) {
                c();
            }
            Intent intent = new Intent(activity.getIntent());
            if (z17) {
                activity.finish();
            }
            intent.addFlags(4096);
            if (z16) {
                j(activity.getClass(), 0);
                intent.addFlags(268435456);
                intent.addFlags(32768);
                if (eo.e0.g()) {
                    intent.addFlags(142606336);
                }
            }
            Bundle bundle = new Bundle();
            bundle.putInt("android:activity.enterSplitSideWithAdjacentFlag", 4);
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundle);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/SplitUtil", "toSplit", "(Landroid/app/Activity;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            activity.startActivity((Intent) arrayList.get(0), (Bundle) arrayList.get(1));
            ie0.a.f(activity, "com/tencent/mm/ui/SplitUtil", "toSplit", "(Landroid/app/Activity;ZZ)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        }
    }

    public static void j(Class cls, int i16) {
        if (f197713a == null) {
            c();
        }
        if (f197713a == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        f197714b = hashSet;
        hashSet.add(new ActivityFilter(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, cls != null ? cls.getName() : "*"), null));
        f197713a.unregisterRule(new ActivityRule(f197714b, i16 == 0));
    }

    public static void k(String str, int i16) {
        if (f197713a == null) {
            c();
        }
        if (f197713a == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        f197714b = hashSet;
        hashSet.add(new ActivityFilter(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, str), null));
        f197713a.unregisterRule(new ActivityRule(f197714b, i16 == 0));
    }
}
