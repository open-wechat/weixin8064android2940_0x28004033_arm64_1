package ge;

import android.graphics.Bitmap;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import bv4.n0;
import cb1.a1;
import cb1.v;
import cb1.z0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.autogen.mmdata.rpt.WeAppCapsuleMutationReportStruct;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.MiniProgramNavigationBackResult;
import com.tencent.mm.plugin.appbrand.appcache.AssetReader;
import com.tencent.mm.plugin.appbrand.appcache.g0;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.ee;
import com.tencent.mm.plugin.appbrand.id;
import com.tencent.mm.plugin.appbrand.jsapi.file.f2;
import com.tencent.mm.plugin.appbrand.networking.lib_server_mode.WxAppLibServerMode;
import com.tencent.mm.plugin.appbrand.networking.u0;
import com.tencent.mm.plugin.appbrand.page.o5;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.g2;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.ui.aa;
import com.tencent.mm.plugin.appbrand.ui.ba;
import com.tencent.mm.plugin.appbrand.ui.ca;
import com.tencent.mm.plugin.appbrand.ui.fa;
import com.tencent.mm.plugin.appbrand.xb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import da1.f0;
import di5.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import kb1.t;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import nt0.i2;
import nt0.k2;
import ue.a0;
import v55.w0;
import v55.x0;
import zc1.k0;

/* loaded from: classes8.dex */
public class n extends AppBrandRuntime implements r11.f, com.tencent.mm.plugin.appbrand.jsapi.auth.g {
    public fa M1;
    public Boolean N1;
    public volatile ib1.g O1;
    public volatile WxAppLibServerMode P1;
    public final la1.g[] Q1;
    public final com.tencent.mm.plugin.appbrand.jsapi.auth.h[] R1;
    public final com.tencent.mm.plugin.appbrand.jsapi.auth.h[] S1;
    public final x0 T1;
    public final x0 U1;
    public boolean V1;
    public boolean W1;
    public AppBrandStatObject X1;
    public volatile PowerManager.WakeLock Y1;

    public n(nb1.g gVar) {
        super(gVar.getContext());
        this.f70464e = null;
        this.f70465f = gVar;
        this.N1 = null;
        this.P1 = WxAppLibServerMode.f81122f;
        this.Q1 = new la1.g[]{null};
        this.R1 = new com.tencent.mm.plugin.appbrand.jsapi.auth.h[]{null};
        this.S1 = new com.tencent.mm.plugin.appbrand.jsapi.auth.h[]{null};
        this.T1 = x0.a(new w0() { // from class: ge.n$$a
            @Override // v55.w0
            public final Object a() {
                n nVar = this.f237668a;
                nVar.getClass();
                return new ee(nVar);
            }
        }, new n$$b());
        this.U1 = x0.a(new w0() { // from class: ge.n$$c
            @Override // v55.w0
            public final Object a() {
                n nVar = this.f237669a;
                nVar.getClass();
                return new id(nVar);
            }
        }, new n$$d());
        this.Y1 = null;
    }

    public final int A1() {
        if (g0.a(this.f70472o.f72851g)) {
            return 0;
        }
        return a0().L;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public da1.g B() {
        return i0() != null && (!x8.L0(i0().f258277r.f71039g) || a0().k()) ? new f0(this) : new ce.b(this, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.g
    /* renamed from: B1 */
    public final com.tencent.mm.plugin.appbrand.jsapi.auth.f h() {
        com.tencent.mm.plugin.appbrand.jsapi.auth.h hVar = this.R1[0];
        if (hVar != null) {
            return (com.tencent.mm.plugin.appbrand.jsapi.auth.f) hVar;
        }
        if (q0()) {
            return null;
        }
        synchronized (this.R1) {
            com.tencent.mm.plugin.appbrand.jsapi.auth.h hVar2 = this.R1[0];
            if (hVar2 != null) {
                return (com.tencent.mm.plugin.appbrand.jsapi.auth.f) hVar2;
            }
            AppBrandSysConfigLU appBrandSysConfigLUI0 = i0();
            int i16 = (appBrandSysConfigLUI0 != null ? appBrandSysConfigLUI0.Y : AppBrandGlobalSystemConfig.b()).R;
            com.tencent.mm.plugin.appbrand.jsapi.auth.h[] hVarArr = this.R1;
            com.tencent.mm.plugin.appbrand.jsapi.auth.f fVar = new com.tencent.mm.plugin.appbrand.jsapi.auth.f(i16);
            hVarArr[0] = fVar;
            return fVar;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void C0() {
        com.tencent.mm.plugin.appbrand.ipc.f.a();
        ArrayList arrayList = a0().G1;
        if (!(arrayList == null || arrayList.isEmpty())) {
            kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new u0(arrayList, null), 2, null);
        }
        t1();
        r11.h hVar = this.M;
        if (hVar == null) {
            m2.e("Luggage.WXA.AppBrandRuntimeLU", "installOnRunningStateChangedListener, runningStateController is null", null);
        } else {
            hVar.a(this);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.g
    /* renamed from: C1 */
    public final com.tencent.mm.plugin.appbrand.jsapi.auth.l f() {
        com.tencent.mm.plugin.appbrand.jsapi.auth.h hVar = this.S1[0];
        if (hVar != null) {
            return (com.tencent.mm.plugin.appbrand.jsapi.auth.l) hVar;
        }
        if (q0()) {
            return null;
        }
        synchronized (this.S1) {
            com.tencent.mm.plugin.appbrand.jsapi.auth.h[] hVarArr = this.S1;
            com.tencent.mm.plugin.appbrand.jsapi.auth.h hVar2 = hVarArr[0];
            if (hVar2 != null) {
                return (com.tencent.mm.plugin.appbrand.jsapi.auth.l) hVar2;
            }
            com.tencent.mm.plugin.appbrand.jsapi.auth.l lVar = new com.tencent.mm.plugin.appbrand.jsapi.auth.l(this.f70470m);
            hVarArr[0] = lVar;
            return lVar;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void D0() {
        com.tencent.mm.plugin.appbrand.jsapi.auth.h hVar;
        PowerManager.WakeLock wakeLock = this.Y1;
        this.Y1 = null;
        Q1(wakeLock);
        r11.h hVar2 = this.M;
        if (hVar2 == null) {
            m2.e("Luggage.WXA.AppBrandRuntimeLU", "uninstallOnRunningStateChangedListener, runningStateController is null", null);
        } else {
            hVar2.c(this);
        }
        ee.g.f220581c.remove(this);
        fa faVar = this.M1;
        if (faVar != null) {
            if (faVar.getParent() instanceof ViewGroup) {
                fa faVar2 = this.M1;
                String str = faVar2.f84483d.f70470m;
                HashMap map = com.tencent.mm.plugin.appbrand.performance.h.f82254a;
                com.tencent.mm.plugin.appbrand.performance.f fVar = (com.tencent.mm.plugin.appbrand.performance.f) map.get(str);
                if (fVar != null) {
                    map.remove(str);
                    fVar.h();
                }
                faVar2.animate().alpha(0.0f).setDuration(500L).setListener(new aa(faVar2));
                ((ViewGroup) this.M1.getParent()).removeView(this.M1);
            }
            this.M1 = null;
        }
        if (this.O1 != null) {
            ib1.g gVar = this.O1;
            synchronized (gVar.f269102d) {
                gVar.f269102d.clear();
            }
        }
        t.f288088d.f(this.f70470m);
        this.O1 = null;
        com.tencent.mm.plugin.appbrand.jsapi.auth.h[][] hVarArr = {this.R1, this.S1};
        for (int i16 = 0; i16 < 2; i16++) {
            com.tencent.mm.plugin.appbrand.jsapi.auth.h[] hVarArr2 = hVarArr[i16];
            synchronized (hVarArr2) {
                hVar = hVarArr2[0];
                hVarArr2[0] = null;
            }
            if (hVar != null) {
                hVar.h();
            }
        }
        la1.g[] gVarArr = this.Q1;
        if (gVarArr != null) {
            synchronized (gVarArr) {
                la1.g gVar2 = this.Q1[0];
                if (gVar2 != null) {
                    try {
                        gVar2.c();
                        this.Q1[0] = null;
                    } catch (Throwable th6) {
                        this.Q1[0] = null;
                        throw th6;
                    }
                }
            }
        }
        this.T1.c();
    }

    public int D1() {
        return H1().f82713f;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /* renamed from: E1 */
    public f2 Z() {
        return (f2) super.Z();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void F0() {
        this.P1 = a0().N1;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /* renamed from: F1 */
    public AppBrandInitConfigLU a0() {
        return (AppBrandInitConfigLU) this.f70472o;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void G0() {
        if (this.O1 == null) {
            throw new IllegalStateException("Should ensure ApiPermissionController installed before init. Use #setApiPermissionController().");
        }
        if ((w1() || 4 == a0().f28816z) && TextUtils.isEmpty(a0().f72853i) && !TextUtils.isEmpty(a0().f28813y)) {
            a0().f72853i = a0().f28813y;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /* renamed from: G1 */
    public de.a d0() {
        return (de.a) this.f70476q;
    }

    public AppBrandStatObject H1() {
        return a0().R1;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void I0() {
        boolean zRemoveIf;
        ee.g gVar = ee.g.f220579a;
        ee.c cVar = ee.g.f220580b;
        final ee.e eVar = new ee.e(this);
        CopyOnWriteArrayList copyOnWriteArrayList = ((ee.d) cVar).f220576a;
        try {
            zRemoveIf = copyOnWriteArrayList.removeIf(new Predicate(eVar) { // from class: ee.f

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ l f220578a;

                {
                    o.g(eVar, "function");
                    this.f220578a = eVar;
                }

                @Override // java.util.function.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.f220578a.invoke(obj)).booleanValue();
                }
            });
        } catch (UnsupportedOperationException unused) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    zRemoveIf = false;
                    break;
                }
                ee.b bVar = (ee.b) it.next();
                kotlin.jvm.internal.o.d(bVar);
                if (((Boolean) eVar.invoke(bVar)).booleanValue()) {
                    copyOnWriteArrayList.remove(bVar);
                    zRemoveIf = true;
                    break;
                }
            }
        }
        if (!zRemoveIf) {
            ee.g.f220581c.add(this);
            return;
        }
        StringBuilder sb6 = new StringBuilder("register with rt(appId:");
        sb6.append(this.f70470m);
        sb6.append(", instanceId:");
        AppBrandInitConfigLU appBrandInitConfigLUA0 = a0();
        String str = appBrandInitConfigLUA0 != null ? appBrandInitConfigLUA0.f28808w : null;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append("), but finished by pending message.");
        m2.e("Luggage.LuggageClientProcessMessageDispatcher", sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /* renamed from: I1 */
    public AppBrandSysConfigLU i0() {
        return (AppBrandSysConfigLU) T(AppBrandSysConfigLU.class, false);
    }

    public WxAppLibServerMode J1() {
        return this.P1;
    }

    public final void K1() {
        if (T(o5.class, false) == null) {
            l1(new o5((ICommLibReader) i1(ICommLibReader.class), u9.o(this, false)), false);
        }
    }

    public final boolean L1() {
        return a0().k();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void M0(t8 t8Var) {
        if (i1(ICommLibReader.class) == null) {
            W0(ICommLibReader.class, AssetReader.f71010m);
        }
        K1();
        l1(new ud.e(this), false);
    }

    public final boolean M1() {
        return a0().f();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void N(Object obj) {
        if (a0().f28800q1 != null) {
            try {
                MiniProgramNavigationBackResult.class.cast(obj);
                MiniProgramNavigationBackResult miniProgramNavigationBackResult = (MiniProgramNavigationBackResult) obj;
                if (miniProgramNavigationBackResult == null) {
                    miniProgramNavigationBackResult = MiniProgramNavigationBackResult.f70545g;
                }
                c("doNotifyReturnData call onNavigateBackToWxAppResultListener", new Object[0]);
                a0().f28800q1.a(miniProgramNavigationBackResult);
            } catch (ClassCastException e16) {
                throw new IllegalStateException("Only data as MiniProgramNavigationBackResult acceptable here.", e16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void N0() {
        super.N0();
        if (com.tencent.mm.plugin.appbrand.performance.h.f(this) && this.M1 == null) {
            String str = this.f70470m;
            HashMap map = com.tencent.mm.plugin.appbrand.performance.h.f82254a;
            com.tencent.mm.plugin.appbrand.performance.f fVar = (com.tencent.mm.plugin.appbrand.performance.f) map.get(str);
            if (fVar == null) {
                fVar = new com.tencent.mm.plugin.appbrand.performance.f(this);
                map.put(str, fVar);
            }
            fVar.g();
            fa faVarZ1 = z1();
            this.M1 = faVarZ1;
            if (faVarZ1 != null) {
                this.f70478r.addView(faVarZ1);
                fa faVar = this.M1;
                n nVar = faVar.f84483d;
                String str2 = nVar.f70470m;
                fa faVar2 = nVar.M1;
                i2 i2VarE = k2.d().e(str2 + "performance_data");
                if (faVar2 == null) {
                    m2.e("MicroMsg.AppBrandPerformanceManager", "insertCachedPerformanceData panel is not ready.", null);
                } else if (i2VarE != null) {
                    for (String str3 : ((ConcurrentHashMap) i2VarE.f314265a).keySet()) {
                        String str4 = (String) i2VarE.b(str3);
                        if (str4 != null) {
                            k0.b(new ba(faVar2, x8.O(str3, 0), str4));
                        }
                    }
                }
                String str5 = nVar.f70470m;
                fa faVar3 = nVar.M1;
                i2 i2VarE2 = k2.d().e(str5 + "performance_custom_data");
                if (faVar3 == null) {
                    m2.e("MicroMsg.AppBrandPerformanceManager", "insertCachedCustomData panel is not ready.", null);
                } else if (i2VarE2 != null) {
                    for (String str6 : ((ConcurrentHashMap) i2VarE2.f314265a).keySet()) {
                        String str7 = (String) i2VarE2.b(str6);
                        if (str7 != null) {
                            k0.b(new ca(faVar3, str6, str7));
                        }
                    }
                }
                faVar.setVisibility(0);
                faVar.setAlpha(0.0f);
                faVar.animate().alpha(1.0f).setDuration(500L).setStartDelay(500L).setListener(null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean N1() {
        /*
            r4 = this;
            java.lang.Boolean r0 = r4.N1
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            com.tencent.luggage.sdk.config.AppBrandInitConfigLU r0 = r4.a0()
            boolean r1 = r0.G
            r2 = 0
            if (r1 == 0) goto L33
            com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r0 = r0.R1
            int r0 = r0.f82713f
            r1 = 1011(0x3f3, float:1.417E-42)
            r3 = 1
            if (r0 == r1) goto L26
            r1 = 1012(0x3f4, float:1.418E-42)
            if (r0 == r1) goto L26
            r1 = 1013(0x3f5, float:1.42E-42)
            if (r0 != r1) goto L24
            goto L26
        L24:
            r1 = r2
            goto L27
        L26:
            r1 = r3
        L27:
            if (r1 != 0) goto L32
            r1 = 1101(0x44d, float:1.543E-42)
            if (r0 != r1) goto L2f
            r0 = r3
            goto L30
        L2f:
            r0 = r2
        L30:
            if (r0 == 0) goto L33
        L32:
            r2 = r3
        L33:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r4.N1 = r0
            boolean r0 = r0.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ge.n.N1():boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void O0(AppBrandInitConfig appBrandInitConfig, Object obj) {
        try {
            MiniProgramNavigationBackResult.class.cast(obj);
            AppBrandStatObject appBrandStatObject = a0().R1;
            if (appBrandStatObject != null && appBrandStatObject.f82713f != 1038) {
                this.X1 = appBrandStatObject;
            }
            AppBrandInitConfigLU appBrandInitConfigLUClone = a0().clone();
            AppBrandLaunchReferrer appBrandLaunchReferrer = appBrandInitConfigLUClone.D;
            MiniProgramNavigationBackResult miniProgramNavigationBackResult = (MiniProgramNavigationBackResult) obj;
            AppBrandLaunchReferrer appBrandLaunchReferrer2 = new AppBrandLaunchReferrer();
            appBrandLaunchReferrer2.f72895e = appBrandInitConfig.f72848d;
            appBrandLaunchReferrer2.f72894d = 3;
            appBrandLaunchReferrer2.f72896f = miniProgramNavigationBackResult == null ? null : miniProgramNavigationBackResult.f70547e.toString();
            appBrandLaunchReferrer2.f72897g = miniProgramNavigationBackResult == null ? null : miniProgramNavigationBackResult.f70548f.toString();
            appBrandLaunchReferrer.b(appBrandLaunchReferrer2);
            AppBrandStatObject appBrandStatObject2 = new AppBrandStatObject();
            appBrandStatObject2.f82713f = 1038;
            if (appBrandInitConfig instanceof AppBrandInitConfigLU) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(appBrandInitConfig.f72848d);
                sb6.append(':');
                AppBrandInitConfigLU appBrandInitConfigLU = (AppBrandInitConfigLU) appBrandInitConfig;
                sb6.append(appBrandInitConfigLU.f28806v);
                sb6.append(':');
                sb6.append(appBrandInitConfigLU.f28816z + 1000);
                appBrandStatObject2.f82714g = sb6.toString();
            }
            boolean z16 = x8.f182599a;
            appBrandInitConfigLUClone.I = System.currentTimeMillis();
            appBrandInitConfigLUClone.f72853i = null;
            appBrandInitConfigLUClone.h();
            appBrandInitConfigLUClone.R1 = appBrandStatObject2;
            H(appBrandInitConfigLUClone);
        } catch (ClassCastException e16) {
            throw new IllegalStateException("Only data as MiniProgramNavigationBackResult acceptable here.", e16);
        }
    }

    public boolean O1() {
        return false;
    }

    public final void P1(AppBrandInitConfigLU appBrandInitConfigLU, AppBrandStatObject appBrandStatObject) {
        if (appBrandInitConfigLU == null || appBrandStatObject == null) {
            return;
        }
        xb xbVar = this.f70464e;
        if (xbVar == null) {
            m2.e("Luggage.WXA.AppBrandRuntimeLU", "load with self.appId[%s] config[%s] stat[%d], skip by NULL container", this.f70470m, appBrandInitConfigLU.f72848d, Integer.valueOf(appBrandStatObject.f82713f));
            return;
        }
        if (xbVar instanceof l) {
            l lVar = (l) xbVar;
            lVar.r().runOnUiThread(new h(lVar, this, appBrandInitConfigLU, appBrandStatObject));
        } else if (!(xbVar instanceof m)) {
            xbVar.j(this, appBrandInitConfigLU);
        } else {
            appBrandInitConfigLU.R1 = appBrandStatObject;
            ((m) xbVar).j(this, appBrandInitConfigLU);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public wg0.a Q0(Class cls) {
        return null;
    }

    public final void Q1(PowerManager.WakeLock wakeLock) {
        if (wakeLock != null && wakeLock.isHeld()) {
            c("releaseWakeLock", new Object[0]);
            ie0.a.c(wakeLock, "com/tencent/luggage/sdk/runtime/AppBrandRuntimeLU", "releaseWakeLock", "(Landroid/os/PowerManager$WakeLock;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLock.release();
            ie0.a.f(wakeLock, "com/tencent/luggage/sdk/runtime/AppBrandRuntimeLU", "releaseWakeLock", "(Landroid/os/PowerManager$WakeLock;)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        }
    }

    public void R1() {
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void S0() {
        LinkedList linkedList;
        ib1.g gVar = this.O1;
        synchronized (gVar.f269102d) {
            linkedList = new LinkedList(gVar.f269102d);
            gVar.f269102d.clear();
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((ib1.k) it.next()).a(ib1.j.f269121g);
        }
    }

    public boolean S1() {
        return false;
    }

    public boolean T1(AppBrandInitConfig appBrandInitConfig) {
        return !TextUtils.isEmpty(appBrandInitConfig.f72853i);
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void Z0(boolean z16, int i16, boolean z17) {
        m2.j("Luggage.WXA.AppBrandRuntimeLU", "reportCapsuleBlinkMutation isStart:%b, status:%d, isCustomStatus:%b", Boolean.valueOf(z16), Integer.valueOf(i16), Boolean.valueOf(z17));
        u1((z16 ? cb1.y0.f21711e : cb1.y0.f21712f).f21714d, (z17 ? i16 == 1 ? z0.f21727m : i16 == 0 ? z0.f21728n : z0.f21722e : a1.e(i16)).f21730d, (this.f70493y.f21688f.f21649f.f21535a > 0 ? z0.f21723f : z0.f21722e).f21730d);
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.SUSPEND == bVar) {
            PowerManager.WakeLock wakeLock = this.Y1;
            this.Y1 = null;
            Q1(wakeLock);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void a1(int i16) {
        m2.j("Luggage.WXA.AppBrandRuntimeLU", "reportCapsuleMutationClick type:%d", Integer.valueOf(i16));
        cb1.y0 y0Var = cb1.y0.f21711e;
        z0 z0Var = z0.f21722e;
        u1(3, i16, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void b1(boolean z16, int i16) {
        m2.j("Luggage.WXA.AppBrandRuntimeLU", "reportCapsuleBlinkMutation isStart:%b type:%d", Boolean.valueOf(z16), Integer.valueOf(i16));
        u1((z16 ? cb1.y0.f21711e : cb1.y0.f21712f).f21714d, i16, a1.d(this).f21730d);
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public final boolean r0() {
        return a0().f28802s1;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0035  */
    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r1(com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r10) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ge.n.r1(com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig):void");
    }

    public final void t1() {
        PowerManager.WakeLock wakeLock = this.Y1;
        if (!w1()) {
            Q1(wakeLock);
            return;
        }
        if (wakeLock == null || !wakeLock.isHeld()) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f70463d.getSystemService("power")).newWakeLock(1, "wx:appbrand_headless");
            wakeLockNewWakeLock.setReferenceCounted(false);
            if (!wakeLockNewWakeLock.isHeld()) {
                c("acquireWakeLock", new Object[0]);
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(60000L);
                ie0.a.d(wakeLockNewWakeLock, aVar.b(), "com/tencent/luggage/sdk/runtime/AppBrandRuntimeLU", "acquireWakeLock", "()Landroid/os/PowerManager$WakeLock;", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
                je0.c.f279565a.set(aVar);
                long jLongValue = ((Long) aVar.a(0)).longValue();
                je0.c.a();
                wakeLockNewWakeLock.acquire(jLongValue);
                ie0.a.f(wakeLockNewWakeLock, "com/tencent/luggage/sdk/runtime/AppBrandRuntimeLU", "acquireWakeLock", "()Landroid/os/PowerManager$WakeLock;", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "(J)V");
            }
            this.Y1 = wakeLockNewWakeLock;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public t1 u() {
        com.tencent.mm.plugin.appbrand.jsapi.file.f fVarB;
        if (i0() == null) {
            m2.e("Luggage.WXA.AppBrandRuntimeLU", "createFileSystem but get NUL sysConfig, appId:%s", this.f70470m);
            fVarB = new com.tencent.mm.plugin.appbrand.jsapi.file.f();
        } else {
            fVarB = com.tencent.mm.plugin.appbrand.config.a.b(a0());
        }
        return new f2(this, fVarB);
    }

    public final void u1(int i16, int i17, int i18) {
        if (i16 <= 0 || i17 <= 0) {
            m2.j("Luggage.WXA.AppBrandRuntimeLU", "action <= 0 || type <= 0", null);
            return;
        }
        g2 g2Var = (g2) n0.c(g2.class);
        String str = this.f70470m;
        String strT = d0() != null ? ym5.l.t(a0.a(d0().getCurrentUrl()), 0, 1024) : "";
        String strT2 = d0() != null ? ym5.l.t(a0.b(d0().getCurrentUrl()), 0, 1024) : "";
        if (a0() != null) {
            String str2 = a0().f28806v;
        }
        int iD1 = D1();
        com.tencent.mm.plugin.appbrand.trade.a aVar = (com.tencent.mm.plugin.appbrand.trade.a) g2Var;
        aVar.getClass();
        WeAppCapsuleMutationReportStruct weAppCapsuleMutationReportStruct = new WeAppCapsuleMutationReportStruct();
        weAppCapsuleMutationReportStruct.f59318d = i16;
        weAppCapsuleMutationReportStruct.f59319e = i17;
        weAppCapsuleMutationReportStruct.f59320f = i18;
        weAppCapsuleMutationReportStruct.f59321g = weAppCapsuleMutationReportStruct.b("appid", str, true);
        weAppCapsuleMutationReportStruct.f59322h = weAppCapsuleMutationReportStruct.b(ConstantsKinda.INTENT_LITEAPP_PATH, strT, true);
        weAppCapsuleMutationReportStruct.f59323i = weAppCapsuleMutationReportStruct.b("query", strT2, true);
        weAppCapsuleMutationReportStruct.f59324j = weAppCapsuleMutationReportStruct.b("sessionid", weAppCapsuleMutationReportStruct.f59324j, true);
        weAppCapsuleMutationReportStruct.f59325k = iD1;
        m2.j(aVar.f84020d, weAppCapsuleMutationReportStruct.n(), null);
        weAppCapsuleMutationReportStruct.k();
    }

    public Bitmap v1() {
        v vVar = this.f70493y;
        if (vVar != null && vVar.f21684b != null) {
            vVar.c().cancelPendingInputEvents();
        }
        if (h0() != null) {
            h0().cancelPendingInputEvents();
        }
        try {
            if (d0() != null) {
                d0().getCurrentPage().getCurrentPageView().H.cancelPendingInputEvents();
            }
        } catch (NullPointerException unused) {
        }
        return com.tencent.mm.plugin.appbrand.page.ee.b(this.f70478r);
    }

    public final boolean w1() {
        return !q0() && com.tencent.luggage.sdk.launching.p.HEADLESS == a0().M1;
    }

    public final boolean x1() {
        if (q0()) {
            return false;
        }
        return a0().M1.h();
    }

    public boolean y1() {
        return 1030 == H1().f82713f;
    }

    public fa z1() {
        return new fa(U(), this);
    }

    public n(xb xbVar) {
        super(xbVar.h());
        this.f70464e = xbVar;
        this.f70465f = null;
        this.N1 = null;
        this.P1 = WxAppLibServerMode.f81122f;
        this.Q1 = new la1.g[]{null};
        this.R1 = new com.tencent.mm.plugin.appbrand.jsapi.auth.h[]{null};
        this.S1 = new com.tencent.mm.plugin.appbrand.jsapi.auth.h[]{null};
        this.T1 = x0.a(new w0() { // from class: ge.n$$a
            @Override // v55.w0
            public final Object a() {
                n nVar = this.f237668a;
                nVar.getClass();
                return new ee(nVar);
            }
        }, new n$$b());
        this.U1 = x0.a(new w0() { // from class: ge.n$$c
            @Override // v55.w0
            public final Object a() {
                n nVar = this.f237669a;
                nVar.getClass();
                return new id(nVar);
            }
        }, new n$$d());
        this.Y1 = null;
    }
}
