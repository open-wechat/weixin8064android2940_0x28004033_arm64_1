package com.tencent.mm.plugin.appbrand;

import android.os.Process;
import android.util.DisplayMetrics;
import com.tencent.mm.pointers.PBool;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.xweb.WebView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes8.dex */
public abstract class t9 {

    /* renamed from: a */
    public static volatile boolean f83776a;

    /* renamed from: b */
    public static volatile boolean f83777b;

    /* renamed from: c */
    public static final Set f83778c = new HashSet();

    public static void a() {
        HashSet hashSet;
        synchronized (t9.class) {
            f83777b = true;
            f83776a = false;
            Set set = f83778c;
            hashSet = new HashSet(set);
            ((HashSet) set).clear();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.AppBrandXWebPreloader[preload]", "notifyPreloadDone callbacks[%d]", Integer.valueOf(hashSet.size()));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((s9) it.next()).d();
        }
    }

    public static void b() {
        HashSet hashSet;
        synchronized (t9.class) {
            f83777b = false;
            f83776a = false;
            Set set = f83778c;
            hashSet = new HashSet(set);
            ((HashSet) set).clear();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.AppBrandXWebPreloader[preload]", "notifyPreloadFailed callbacks[%d]", Integer.valueOf(hashSet.size()));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((s9) it.next()).b();
        }
    }

    public static void c(s9 s9Var) {
        synchronized (t9.class) {
            boolean z16 = f83776a;
            boolean z17 = f83777b;
            boolean z18 = true;
            if (!z17) {
                if (s9Var != null) {
                    ((HashSet) f83778c).add(s9Var);
                }
                f83776a = true;
                f83777b = false;
            }
            if (z16) {
                return;
            }
            if (z17) {
                if (s9Var != null) {
                    s9Var.d();
                    return;
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.AppBrandXWebPreloader[preload]", "start init", null);
            int threadPriority = Process.getThreadPriority(Process.myTid());
            try {
                com.tencent.mm.sdk.platformtools.x3.m(-2);
                if (com.tencent.xweb.z2.j()) {
                    a();
                    return;
                }
                PBool pBool = new PBool();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.AppBrandXWebPreloader[preload]", "startPreload, for process:" + com.tencent.mm.app.z.f51272c, null);
                boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                j11.a.f275921a = System.currentTimeMillis();
                mc0.e eVar = (mc0.e) bv4.n0.c(mc0.e.class);
                com.tencent.xweb.f1 f1Var = WebView.f204177m;
                com.tencent.xweb.f1 f1Var2 = com.tencent.xweb.f1.WV_KIND_PINUS;
                r9 r9Var = new r9(pBool);
                ((nc0.a0) eVar).getClass();
                com.tencent.mm.xwebutil.x0.b(f1Var2, r9Var);
                if (pBool.value) {
                    a();
                } else {
                    b();
                }
                j11.a.f275922b = System.currentTimeMillis();
                if (WebView.getCurrentModuleWebCoreType() != f1Var2 || !XWalkEnvironment.o() || !XWalkEnvironment.f(TXLiveConstants.PUSH_EVT_ROOM_USERLIST)) {
                    z18 = false;
                }
                if (!z18 && !com.tencent.mm.sdk.platformtools.a3.q()) {
                    DisplayMetrics displayMetrics = js4.e.f284024c;
                    com.tencent.mm.sdk.platformtools.m2.j("AppBrandWidgetAccessibility", "forceResetOpenScreenAdaptive", null);
                    js4.e.f284027f = false;
                }
            } finally {
                com.tencent.mm.sdk.platformtools.x3.m(threadPriority);
            }
        }
    }
}
