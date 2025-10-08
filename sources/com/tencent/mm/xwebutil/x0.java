package com.tencent.mm.xwebutil;

import android.content.Context;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.e1;
import com.tencent.xweb.f1;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class x0 {

    /* renamed from: a */
    public static com.tencent.matrix.lifecycle.g f201517a;

    public static void a() {
        if (f201517a != null) {
            return;
        }
        boolean zH = com.tencent.xweb.b.m().h("disable_kill_child_process_in_deep_background", "tools", false);
        int i16 = com.tencent.xweb.b.m().i("timeout_kill_child_process_in_deep_background", "tools", 30000);
        m2.j("XWeb.MM.XWebUtil", "initDeepBackgroundCallback, configValue:%s, configTimeout:%s", Boolean.valueOf(zH), Integer.valueOf(i16));
        if (zH || f201517a != null) {
            return;
        }
        f201517a = new v0(i16);
        AppDeepBackgroundOwner.INSTANCE.addLifecycleCallback(f201517a);
    }

    public static void b(f1 f1Var, e1 e1Var) {
        c();
        Context context = a3.f181960a;
        String lowerCase = com.tencent.mm.app.z.f51272c;
        if (lowerCase == null) {
            lowerCase = "";
        } else if (lowerCase.contains(":")) {
            lowerCase = lowerCase.substring(lowerCase.lastIndexOf(":") + 1).toLowerCase();
            if (lowerCase.startsWith("appbrand")) {
                lowerCase = "appbrand";
            }
        } else if (lowerCase.contains(".")) {
            lowerCase = lowerCase.substring(lowerCase.lastIndexOf(".") + 1).toLowerCase();
        }
        WebView.H0(context, f1Var, lowerCase, new w0(e1Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:237:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x02da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c() {
        /*
            Method dump skipped, instructions count: 1347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xwebutil.x0.c():void");
    }

    public static boolean d() {
        eg5.k kVar = XWalkEnvironment.f321767a;
        boolean zC = com.tencent.mm.sdk.platformtools.a0.c();
        m2.j("XWeb.MM.XWebUtil", "isGPVersion, get from channel util:" + zC, null);
        return zC;
    }
}
