package com.tencent.mm.app;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mapsdk.internal.rv;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.mm.autogen.events.DestroyPreloadedWebViewEvent;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import gl.a8;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import tq4.lf;

/* loaded from: classes10.dex */
public class m6 extends k2 {
    public static boolean A = false;
    public static Integer B = null;

    /* renamed from: z */
    public static int f50925z = -1;

    /* renamed from: d */
    public boolean f50926d = true;

    /* renamed from: e */
    public boolean f50927e = false;

    /* renamed from: f */
    public final ActivityManager f50928f = (ActivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);

    /* renamed from: g */
    public final Handler f50929g = new Handler(Looper.getMainLooper());

    /* renamed from: h */
    public final com.tencent.mm.sdk.platformtools.e4 f50930h = new com.tencent.mm.sdk.platformtools.e4(new com.tencent.mm.sdk.platformtools.d4() { // from class: com.tencent.mm.app.TempAppForegroundNotifyDeprecated$1
        @Override // com.tencent.mm.sdk.platformtools.d4
        public boolean onTimerExpired() throws NumberFormatException {
            int i16;
            Debug.MemoryInfo memoryInfo;
            String str;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "killWAGameTimer onTimerExpired", null);
            yr.e eVar = (yr.e) bv4.n0.c(yr.e.class);
            if (eVar == null) {
                return false;
            }
            m6 m6Var = this.f50625d;
            m6Var.getClass();
            try {
                i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_kill_wagame_background_500, 0) == 1 ? 500000 : Integer.MAX_VALUE;
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_kill_wagame_background_800, 0) == 1) {
                    i = 800000;
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TempAppForegroundNotifyDeprecated", th6, "", new Object[0]);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "getWAGameKillSize killSize =  %d", Integer.valueOf(i));
            List<yr.b> listO6 = eVar.o6();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "appbrand process count = %s", Integer.valueOf(listO6.size()));
            for (yr.b bVar : listO6) {
                if (!ym5.l.c(bVar.getF61934d(), com.tencent.mm.sdk.platformtools.a3.f181961b)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "kill WAGame: processName = " + bVar.getF61934d() + ", process.isProcessAlive = " + bVar.a() + ", process.getAllAppId() = " + bVar.c(), null);
                    if (bVar.a()) {
                        String f61934d = bVar.getF61934d();
                        m6Var.getClass();
                        int i17 = -1;
                        if (x8.K0(f61934d)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "getPicByProcessName() processName == null", null);
                        } else {
                            try {
                                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
                                if (runningAppProcesses != null) {
                                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                                        if (runningAppProcessInfo.processName.equals(f61934d)) {
                                            i16 = runningAppProcessInfo.pid;
                                            break;
                                        }
                                    }
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "getPicByProcessName() processes == null", null);
                                }
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "getPidByProcessName() %s %s %s", f61934d, e16.getClass().getSimpleName(), e16.getMessage());
                            }
                        }
                        i16 = -1;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "getGraphicsPss: pid = " + i16, null);
                        Debug.MemoryInfo[] processMemoryInfo = m6Var.f50928f.getProcessMemoryInfo(new int[]{i16});
                        if (processMemoryInfo != null && processMemoryInfo.length == 1 && (memoryInfo = processMemoryInfo[0]) != null && (str = memoryInfo.getMemoryStats().get("summary.graphics")) != null && !str.isEmpty()) {
                            i17 = Integer.parseInt(str);
                        }
                        String string = bVar.c().toString();
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "kill WAGame: useAs = " + bVar.getF61936f() + ", graphics pss = " + i17 + ", killGraphicsPssSize = " + i, null);
                        if (bVar.getF61936f() == yr.d.WAGAME && i17 >= i) {
                            bVar.b();
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19854, "kill WAGame|", 0, "", 0, 0, string, Integer.valueOf(i17), 1);
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "kill WAGame: kill success !", null);
                        }
                    }
                }
            }
            return false;
        }
    }, true);

    /* renamed from: i */
    public final com.tencent.mm.sdk.platformtools.e4 f50931i = new com.tencent.mm.sdk.platformtools.e4(new com.tencent.mm.sdk.platformtools.d4() { // from class: com.tencent.mm.app.TempAppForegroundNotifyDeprecated$2
        @Override // com.tencent.mm.sdk.platformtools.d4
        public boolean onTimerExpired() {
            int iO;
            List arrayList;
            final boolean z16;
            int i16;
            final int i17;
            m6 m6Var = this.f50626d;
            if (!m6Var.f50944y) {
                m6Var.f50933n = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "timer no working required", null);
                return false;
            }
            if (!rg0.j1.i().f345513a.f345603d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "Startup doesn't finish, killToolsTimer return.", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "killToolsTimer onTimerExpired", null);
            try {
                iO = x8.O(qy1.d.g().j("clicfg_tools_and_mp_release_use_delegate", "1", false, true), 1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "get clicfg_tools_and_mp_release_use_delegate error!", null);
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TempAppForegroundNotifyDeprecated", e16, "", new Object[0]);
                iO = 1;
            }
            if (iO != 1) {
                String strL0 = x8.l0(com.tencent.mm.sdk.platformtools.a3.f181960a);
                if (strL0 != null && strL0.toLowerCase().startsWith("com.tencent.mm")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "onTimerExpired, top activity belongs to mm, skip kill tools", null);
                    this.f50626d.f50933n = false;
                    return false;
                }
            } else if (x.INSTANCE.f51246n) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "onTimerExpired, AppForeground", null);
                this.f50626d.f50933n = false;
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.multitask.j0 j0Var = (com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class);
            Object[] objArr = {2, 26};
            ArrayList arrayList2 = new ArrayList(2);
            for (int i18 = 0; i18 < 2; i18++) {
                Object obj = objArr[i18];
                Objects.requireNonNull(obj);
                arrayList2.add(obj);
            }
            List types = Collections.unmodifiableList(arrayList2);
            com.tencent.mm.plugin.multitask.i1 i1Var = (com.tencent.mm.plugin.multitask.i1) j0Var;
            i1Var.getClass();
            kotlin.jvm.internal.o.g(types, "types");
            d93.b bVarFa = i1Var.Fa();
            if (bVarFa == null) {
                arrayList = new ArrayList();
            } else if (rg0.j1.a()) {
                lt4.i0 i0Var = a8.f248247m;
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                LinkedList linkedList3 = new LinkedList();
                lt4.h0 h0VarK = a8.f248249o.k(types);
                linkedList2.add(a8.f248250p.u());
                lt4.d0 d0VarG = a8.f248247m.g(linkedList);
                d0VarG.f300465d = h0VarK;
                d0VarG.f300467f = linkedList2;
                d0VarG.f300468g = linkedList3;
                arrayList = d0VarG.a().k(bVarFa.f182664g.L2(), MultiTaskInfo.class);
            } else {
                arrayList = ph5.p0.f327427d;
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                long j16 = ((MultiTaskInfo) it.next()).field_createTime;
                if (j16 <= jCurrentTimeMillis && jCurrentTimeMillis - j16 <= 1800000) {
                    z16 = true;
                    break;
                }
            }
            StringBuilder sb6 = new StringBuilder("ToolsProfile.ToolsProcessLocker.isLockedUsedByOtherProcess():");
            sb6.append(u6.f51216a.get() > 0 || u6.a("com.tencent.mm:tools"));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", sb6.toString(), null);
            if (com.tencent.mm.pluginsdk.model.t3.b()) {
                final m6 m6Var2 = this.f50626d;
                m6Var2.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "doRecycleMainProcessWebView", null);
                com.tencent.mm.xwebutil.r0.b("com.tencent.mm.intent.ACTION_KILL_TOOLS_PROCESS");
                synchronized (com.tencent.xweb.j1.class) {
                    i17 = com.tencent.xweb.j1.f204303a;
                }
                if (i17 == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "doRecycleMainProcessWebView, no webview, force kill child process", null);
                    com.tencent.xweb.z2.d();
                    m6Var2.f50933n = false;
                } else {
                    m6Var2.f50929g.post(new Runnable() { // from class: com.tencent.mm.app.m6$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            final m6 m6Var3 = m6Var2;
                            m6Var3.getClass();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "doRecycleMainProcessWebView, webView count = %s, post destroy event", Integer.valueOf(i17));
                            final DestroyPreloadedWebViewEvent destroyPreloadedWebViewEvent = new DestroyPreloadedWebViewEvent();
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            dl.c4 c4Var = destroyPreloadedWebViewEvent.f51436g;
                            c4Var.f212463a = jCurrentTimeMillis2;
                            c4Var.f212464b = z16;
                            destroyPreloadedWebViewEvent.e();
                            m6Var3.f50929g.post(new Runnable() { // from class: com.tencent.mm.app.m6$$b
                                @Override // java.lang.Runnable
                                public final void run() throws UnsupportedEncodingException {
                                    int i19;
                                    final m6 m6Var4 = m6Var3;
                                    DestroyPreloadedWebViewEvent destroyPreloadedWebViewEvent2 = destroyPreloadedWebViewEvent;
                                    m6Var4.getClass();
                                    long j17 = destroyPreloadedWebViewEvent2.f51436g.f212463a;
                                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                    g0Var.y(1009, 222);
                                    CopyOnWriteArrayList copyOnWriteArrayList = MMWebView.E;
                                    ArrayList arrayList3 = copyOnWriteArrayList.isEmpty() ? null : new ArrayList(copyOnWriteArrayList);
                                    if (arrayList3 == null || arrayList3.isEmpty()) {
                                        g0Var.y(1009, 223);
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "no webView created", null);
                                    } else {
                                        g0Var.y(1009, 224);
                                        Iterator it5 = arrayList3.iterator();
                                        int i26 = 0;
                                        int i27 = 0;
                                        int i28 = 0;
                                        while (it5.hasNext()) {
                                            MMWebView mMWebView = (MMWebView) ((WeakReference) it5.next()).get();
                                            if (mMWebView != null) {
                                                i28++;
                                                try {
                                                    int webViewContextType = mMWebView.getWebViewContextType();
                                                    if (webViewContextType == 2) {
                                                        i26++;
                                                    } else if (webViewContextType == 1) {
                                                        i27++;
                                                    }
                                                    try {
                                                        String url = mMWebView.getUrl();
                                                        boolean z17 = x8.f182599a;
                                                        if (url == null) {
                                                            url = "";
                                                        }
                                                        URLEncoder.encode(url, rv.f32703b);
                                                        if (m6Var4.f50938s <= 2) {
                                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(26165, 999, 1, Long.valueOf(j17), Integer.valueOf(webViewContextType), url);
                                                        }
                                                    } catch (UnsupportedEncodingException unused) {
                                                    }
                                                } catch (UnsupportedEncodingException unused2) {
                                                }
                                            }
                                        }
                                        if (i26 > 0) {
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1009, 225);
                                        }
                                        if (i27 > 0 && (i19 = m6Var4.f50938s) < 5) {
                                            m6Var4.f50938s = i19 + 1;
                                        }
                                        if (i26 > 0 || i27 > 0) {
                                            m6Var4.e();
                                        }
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "not destroyed webview count:%s, visibleWebViewCount:%s", Integer.valueOf(i28), Integer.valueOf(i27));
                                    }
                                    ((rd5.t0) rd5.t0.f344539d).j(new Runnable() { // from class: com.tencent.mm.app.m6$$c
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z18 = false;
                                            m6Var4.f50933n = false;
                                            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
                                            if (runningAppProcesses != null) {
                                                Iterator<ActivityManager.RunningAppProcessInfo> it6 = runningAppProcesses.iterator();
                                                while (true) {
                                                    if (!it6.hasNext()) {
                                                        break;
                                                    }
                                                    ActivityManager.RunningAppProcessInfo next = it6.next();
                                                    if (next != null && next.processName.contains("xweb_privileged_process")) {
                                                        z18 = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            if (z18 && ProcessDeepBackgroundOwner.INSTANCE.isBackground()) {
                                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TempAppForegroundNotifyDeprecated", "ERROR: xweb proc still exist in deep bg", null);
                                            }
                                        }
                                    }, 16000L);
                                }
                            });
                        }
                    });
                }
                return false;
            }
            if (!(!c70.r3.a() ? !((!z16 || AppDeepBackgroundOwner.INSTANCE.isBackground()) && x8.R0(com.tencent.mm.sdk.platformtools.a3.f181960a, z9.f182651c)) : z16)) {
                if (z16) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1686L, 12L, 1L, false);
                }
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "onTimerExpired, kill tools process", null);
            com.tencent.mm.xwebutil.r0.b("com.tencent.mm.intent.ACTION_KILL_TOOLS_PROCESS");
            switch (this.f50626d.f50938s) {
                case 0:
                    i16 = 1;
                    break;
                case 1:
                    i16 = 2;
                    break;
                case 2:
                    i16 = 3;
                    break;
                case 3:
                    i16 = 4;
                    break;
                case 4:
                    i16 = 5;
                    break;
                case 5:
                    i16 = 6;
                    break;
                case 6:
                    i16 = 7;
                    break;
                default:
                    i16 = 8;
                    break;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(1686L, 11L, 1L, false);
            g0Var.idkeyStat(1686L, i16, 1L, false);
            m6 m6Var3 = this.f50626d;
            int i19 = m6Var3.f50940u + 1;
            m6Var3.f50940u = i19;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "sameLevelReleaseCnt:%d    lastReleaseTime:%d    level:%d", Integer.valueOf(i19), Long.valueOf(this.f50626d.f50939t), Integer.valueOf(this.f50626d.f50938s));
            m6 m6Var4 = this.f50626d;
            if (jCurrentTimeMillis - m6Var4.f50939t <= m6Var4.b() * 2) {
                m6 m6Var5 = this.f50626d;
                if (m6Var5.f50940u >= 2) {
                    int i26 = m6Var5.f50938s + 1;
                    m6Var5.f50938s = i26;
                    m6Var5.f50940u = 0;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "level up, now:%d", Integer.valueOf(i26));
                }
            }
            m6 m6Var6 = this.f50626d;
            m6Var6.f50939t = jCurrentTimeMillis;
            m6Var6.f50933n = false;
            return false;
        }
    }, true);

    /* renamed from: m */
    public final com.tencent.mm.sdk.platformtools.e4 f50932m = new com.tencent.mm.sdk.platformtools.e4(new com.tencent.mm.sdk.platformtools.d4() { // from class: com.tencent.mm.app.TempAppForegroundNotifyDeprecated$3
        /* JADX WARN: Removed duplicated region for block: B:133:0x0222 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:137:0x00bb A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01b1  */
        @Override // com.tencent.mm.sdk.platformtools.d4
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTimerExpired() {
            /*
                Method dump skipped, instructions count: 723
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.TempAppForegroundNotifyDeprecated$3.onTimerExpired():boolean");
        }
    }, true);

    /* renamed from: n */
    public volatile boolean f50933n = false;

    /* renamed from: o */
    public final nl.b0 f50934o = new nl.b0() { // from class: com.tencent.mm.app.TempAppForegroundNotifyDeprecated$4
        @Override // nl.b0
        public String a() {
            return "xweb-recycle";
        }

        @Override // nl.b0
        public boolean b() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "shouldAbortForXweb: %s", Boolean.valueOf(this.f50628a.f50933n));
            return this.f50628a.f50933n;
        }
    };

    /* renamed from: p */
    public volatile boolean f50935p = false;

    /* renamed from: q */
    public final nl.b0 f50936q = new nl.b0() { // from class: com.tencent.mm.app.TempAppForegroundNotifyDeprecated$5
        @Override // nl.b0
        public String a() {
            return "appbrand-recycle";
        }

        @Override // nl.b0
        public boolean b() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "shouldAbortForAppbrand: %s", Boolean.valueOf(this.f50629a.f50935p));
            return this.f50629a.f50935p;
        }
    };

    /* renamed from: r */
    public long f50937r = 30000;

    /* renamed from: s */
    public int f50938s = 0;

    /* renamed from: t */
    public long f50939t = 0;

    /* renamed from: u */
    public int f50940u = 0;

    /* renamed from: v */
    public int f50941v = 0;

    /* renamed from: w */
    public long f50942w = 0;

    /* renamed from: x */
    public int f50943x = 0;

    /* renamed from: y */
    public boolean f50944y = false;

    public final long a() {
        switch (this.f50941v) {
            case 0:
                return this.f50937r;
            case 1:
                return 30000L;
            case 2:
                return 60000L;
            case 3:
                return 180000L;
            case 4:
                return 300000L;
            case 5:
                return 600000L;
            case 6:
                return 1200000L;
            default:
                return 1800000L;
        }
    }

    public final long b() {
        if (1 != ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_tools_on_background_release_v2, 1) && !lf.f366630k) {
            return 1800000L;
        }
        switch (this.f50938s) {
            case 0:
                return this.f50937r;
            case 1:
                return 30000L;
            case 2:
                return 60000L;
            case 3:
                return 180000L;
            case 4:
                return 300000L;
            case 5:
                return 600000L;
            case 6:
                return 1200000L;
            default:
                return 1800000L;
        }
    }

    public void c() {
        alive();
        this.f50937r = qy1.d.g().i("clicfg_tools_mp_background_time_s_v2", 15, true, true) * 1000;
        if (c70.r3.a()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "Enable deep backgroud process reclaim", null);
        nl.d0 d0Var = nl.d0.f312535a;
        d0Var.b(this.f50934o);
        d0Var.b(this.f50936q);
        AppDeepBackgroundOwner.INSTANCE.addLifecycleCallback(new com.tencent.matrix.lifecycle.g() { // from class: com.tencent.mm.app.TempAppForegroundNotifyDeprecated$6
            @Override // com.tencent.matrix.lifecycle.g
            public void a() {
                this.f50630b.f50933n = true;
                this.f50630b.f50935p = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "set shouldAbort = true", null);
                this.f50630b.f50929g.post(new Runnable() { // from class: com.tencent.mm.app.TempAppForegroundNotifyDeprecated$6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AppDeepBackgroundOwner.INSTANCE.isBackground()) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "On deep background.", null);
                            TempAppForegroundNotifyDeprecated$6 tempAppForegroundNotifyDeprecated$6 = TempAppForegroundNotifyDeprecated$6.this;
                            boolean zE = tempAppForegroundNotifyDeprecated$6.f50630b.f50931i.e();
                            m6 m6Var = tempAppForegroundNotifyDeprecated$6.f50630b;
                            if (zE || m6Var.f50938s != 0) {
                                if (!m6Var.f50931i.e()) {
                                    m6Var.f50931i.d();
                                }
                                m6Var.f50940u = 0;
                                m6Var.f50938s = 0;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "Clear level", null);
                                m6Var.e();
                            }
                            if (m6Var.f50932m.e() || m6Var.f50941v != 0) {
                                m6Var.f50943x = 0;
                                m6Var.f50941v = 0;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "Clear level for APPBRAND process.", null);
                                m6Var.d();
                            }
                        }
                    }
                });
            }

            @Override // com.tencent.matrix.lifecycle.g
            public void b() {
                this.f50630b.f50933n = false;
                this.f50630b.f50935p = false;
            }
        });
    }

    public final void d() {
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f50932m;
        if (!e4Var.e()) {
            e4Var.d();
        }
        boolean z16 = false;
        if (com.tencent.mm.sdk.platformtools.z.f182626k) {
            try {
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_process_background_reclaim, 0) == 1) {
                    z16 = true;
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TempAppForegroundNotifyDeprecated", th6, "", new Object[0]);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "Enable appbrand process background reclaim: %s", Boolean.valueOf(z16));
        }
        if (z16) {
            long jA = a();
            e4Var.c(jA, jA);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            r10 = this;
            com.tencent.mm.sdk.platformtools.e4 r0 = r10.f50931i
            boolean r0 = r0.e()
            if (r0 != 0) goto Ld
            com.tencent.mm.sdk.platformtools.e4 r0 = r10.f50931i
            r0.d()
        Ld:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.a3.f181961b
            r1.append(r2)
            java.lang.String r2 = ":tools"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.R0(r0, r1)
            boolean r1 = com.tencent.mm.pluginsdk.model.t3.b()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "MicroMsg.TempAppForegroundNotifyDeprecated"
            java.lang.String r4 = "before kill tools, tools is running: %b, isWebViewRunInMainProc: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            r2 = 0
            if (r0 != 0) goto L47
            if (r1 == 0) goto L43
            goto L47
        L43:
            r10.f50933n = r2
            goto Le4
        L47:
            java.lang.String r0 = "get clicfg_tools_and_mp_hw_honor_29 "
            java.lang.String r1 = "get clicfg_tools_and_mp_bg_proc_release "
            java.lang.String r4 = android.os.Build.BRAND
            java.lang.String r4 = r4.toLowerCase()
            java.lang.String r5 = "huawei"
            boolean r5 = r4.contains(r5)
            java.lang.String r6 = "1"
            java.lang.String r7 = ""
            r8 = 0
            r9 = 1
            if (r5 != 0) goto L67
            java.lang.String r5 = "honor"
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L99
        L67:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 29
            if (r4 != r5) goto L99
            qy1.d r1 = qy1.d.g()     // Catch: java.lang.Exception -> L8d
            java.lang.String r4 = "clicfg_tools_and_mp_hw_honor_29_v2"
            java.lang.String r1 = r1.j(r4, r6, r2, r9)     // Catch: java.lang.Exception -> L8d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8d
            r4.<init>(r0)     // Catch: java.lang.Exception -> L8d
            r4.append(r1)     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L8d
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r8)     // Catch: java.lang.Exception -> L8d
            int r0 = com.tencent.mm.sdk.platformtools.x8.O(r1, r9)     // Catch: java.lang.Exception -> L8d
            if (r0 <= 0) goto Lc5
            goto Lb8
        L8d:
            r0 = move-exception
            java.lang.String r1 = "get clicfg_tools_and_mp_hw_honor_29 error!"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r8)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r7, r1)
            goto Lc5
        L99:
            qy1.d r0 = qy1.d.g()     // Catch: java.lang.Exception -> Lba
            java.lang.String r4 = "clicfg_tools_and_mp_bg_proc_release"
            java.lang.String r0 = r0.j(r4, r6, r2, r9)     // Catch: java.lang.Exception -> Lba
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lba
            r4.<init>(r1)     // Catch: java.lang.Exception -> Lba
            r4.append(r0)     // Catch: java.lang.Exception -> Lba
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> Lba
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r8)     // Catch: java.lang.Exception -> Lba
            int r0 = com.tencent.mm.sdk.platformtools.x8.O(r0, r9)     // Catch: java.lang.Exception -> Lba
            if (r0 <= 0) goto Lc5
        Lb8:
            r0 = r9
            goto Lc6
        Lba:
            r0 = move-exception
            java.lang.String r1 = "get clicfg_tools_and_mp_bg_proc_release error!"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r8)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r7, r1)
        Lc5:
            r0 = r2
        Lc6:
            if (r0 == 0) goto Lda
            java.lang.String r0 = "startToolsProcKillTimer work"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r8)
            com.tencent.mm.sdk.platformtools.e4 r0 = r10.f50931i
            long r1 = r10.b()
            r0.c(r1, r1)
            r10.f50944y = r9
            goto Le4
        Lda:
            java.lang.String r0 = "startToolsProcKillTimer skip"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r8)
            r10.f50944y = r2
            r10.f50933n = r2
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.m6.e():void");
    }

    @Override // com.tencent.mm.app.k2
    public Handler getHandler() {
        return this.f50929g;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00a7  */
    @Override // com.tencent.mm.app.l2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAppBackground(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.m6.onAppBackground(java.lang.String):void");
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!this.f50930h.e()) {
            this.f50930h.d();
        }
        if (!this.f50931i.e()) {
            this.f50931i.d();
        }
        if (!this.f50932m.e()) {
            this.f50932m.d();
        }
        if (System.currentTimeMillis() - this.f50939t > 3600000) {
            this.f50940u = 0;
            this.f50938s = 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "Clear level", null);
        }
        if (System.currentTimeMillis() - this.f50942w > 3600000) {
            this.f50943x = 0;
            this.f50941v = 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TempAppForegroundNotifyDeprecated", "Clear level for APPBRAND process.", null);
        }
        if (rg0.j1.a() && rg0.j1.b().f345558p && !rg0.m.s()) {
            ((rd5.t0) rd5.t0.f344539d).h(new TempAppForegroundNotifyDeprecated$7(this, str, jUptimeMillis), "onAppForegroundThread");
        }
    }
}
