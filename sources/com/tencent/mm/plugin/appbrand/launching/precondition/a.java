package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.plugin.appbrand.launching.WeAppOpenUICallbackIPCProxy;
import com.tencent.mm.plugin.appbrand.launching.g5;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import j11.w0;
import j11.z0;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public abstract class a extends MutableContextWrapper {

    /* renamed from: d */
    public volatile boolean f80064d;

    /* renamed from: e */
    public volatile boolean f80065e;

    /* renamed from: f */
    public boolean f80066f;

    /* renamed from: g */
    public final Queue f80067g;

    /* renamed from: h */
    public LaunchParcel f80068h;

    public a() {
        super(a3.f181960a);
        this.f80064d = false;
        this.f80065e = false;
        this.f80066f = true;
        this.f80067g = new ConcurrentLinkedQueue();
    }

    public final boolean c() {
        Context baseContext = getBaseContext();
        if (!(baseContext instanceof AppBrandLaunchProxyUI)) {
            return false;
        }
        AppBrandLaunchProxyUI appBrandLaunchProxyUI = (AppBrandLaunchProxyUI) baseContext;
        return (appBrandLaunchProxyUI.isDestroyed() || appBrandLaunchProxyUI.isFinishing()) ? false : true;
    }

    public final void d() {
        this.f80064d = true;
        ((ConcurrentLinkedQueue) this.f80067g).clear();
        super.setBaseContext(a3.f181960a);
    }

    public void e(final AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject) {
        w0 w0VarF;
        z0 z0Var;
        if (appBrandInitConfigWC != null) {
            l0.a(f(), this.f80068h.f80038x, appBrandInitConfigWC, appBrandStatObject);
            m2.j("MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess", "finish, after startAppOnInitConfigGot", null);
            zc1.k0.b(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.a$$a
                @Override // java.lang.Runnable
                public final void run() {
                    m2.j("MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess", "finish, dispatch onStartAppBrandUI", null);
                    WeAppOpenUICallbackIPCProxy weAppOpenUICallbackIPCProxy = appBrandInitConfigWC.f72877p2;
                    if (weAppOpenUICallbackIPCProxy != null) {
                        z0 z0Var2 = weAppOpenUICallbackIPCProxy.f79606g;
                        if (z0Var2 != null) {
                            z0Var2.f();
                        }
                        weAppOpenUICallbackIPCProxy.f79606g = null;
                    }
                }
            });
        } else {
            this.f80066f = true;
            LaunchParcel launchParcel = this.f80068h;
            if (launchParcel != null && (w0VarF = g5.f79741a.f(launchParcel.Q)) != null && (z0Var = w0VarF.K) != null) {
                z0Var.b();
            }
        }
        if (this.f80066f) {
            j(new b(this), false);
        }
        this.f80065e = true;
    }

    public final Context f() {
        Context baseContext = getBaseContext();
        Context contextH = h();
        if (!(baseContext instanceof Activity) && contextH != null) {
            baseContext = contextH;
        }
        Activity activityA = mt4.a.a(baseContext);
        return (activityA == null || activityA.isFinishing()) ? a3.f181960a : baseContext;
    }

    public final boolean g() {
        return c() && ((AppBrandLaunchProxyUI) getBaseContext()).isFinishing();
    }

    public Context h() {
        return null;
    }

    public void i() {
        m2.s("MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess", "requireUiEnv is not supported", null);
    }

    public final void j(Runnable runnable, boolean z16) {
        if (runnable == null) {
            return;
        }
        if (c()) {
            ((Activity) getBaseContext()).runOnUiThread(runnable);
            return;
        }
        if (this.f80064d) {
            m2.e("MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess", "runOnUiEnv but destroyed, clear mUiEnvQueue, call stack = %s", Log.getStackTraceString(new Throwable()));
            ((ConcurrentLinkedQueue) this.f80067g).clear();
        } else {
            ((ConcurrentLinkedQueue) this.f80067g).offer(runnable);
            if (z16) {
                i();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean k(com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r12, com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r13) {
        /*
            r11 = this;
            boolean r0 = com.tencent.mm.plugin.appbrand.debugger.DebuggerShell.f73159d
            r1 = 1
            if (r0 == 0) goto L14
            boolean r0 = r12.k()
            if (r0 != 0) goto L14
            r12 = 0
            java.lang.String r13 = "MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess"
            java.lang.String r0 = "shouldCheckTbsBeforeAppLaunch inMonkeyEnv"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r0, r12)
            return r1
        L14:
            com.tencent.mm.plugin.appbrand.task.s0 r0 = com.tencent.mm.plugin.appbrand.task.s0.B()
            java.lang.String r2 = r12.f72848d
            boolean r0 = r0.z(r2)
            r2 = 0
            if (r0 != 0) goto L2a
            boolean r0 = r12.k()
            if (r0 == 0) goto L28
            goto L2a
        L28:
            r0 = r2
            goto L2b
        L2a:
            r0 = r1
        L2b:
            boolean r13 = com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.h.a(r12, r13)
            r13 = r13 | r0
            boolean r0 = r12.U1
            if (r0 == 0) goto Lb0
            java.lang.String r0 = com.tencent.mm.plugin.appbrand.d0.f73134a
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r3 = iw1.d0.clicfg_android_appbrand_fakenative_check_xweb_required
            oy1.e r0 = (oy1.e) r0
            java.lang.String r4 = com.tencent.mm.plugin.appbrand.d0.f73134a
            java.lang.String r5 = r0.Fa(r3, r4, r1)
            java.lang.String r0 = "getExpt(...)"
            kotlin.jvm.internal.o.f(r5, r0)
            java.lang.String r0 = ","
            java.lang.String[] r6 = new java.lang.String[]{r0}
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            java.util.List r0 = wk5.n0.b0(r5, r6, r7, r8, r9, r10)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r0 = r0.iterator()
        L64:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L80
            java.lang.Object r4 = r0.next()
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L79
            r5 = r1
            goto L7a
        L79:
            r5 = r2
        L7a:
            if (r5 != 0) goto L64
            r3.add(r4)
            goto L64
        L80:
            java.util.ArrayList r0 = new java.util.ArrayList
            r4 = 10
            int r4 = ph5.d0.q(r3, r4)
            r0.<init>(r4)
            java.util.Iterator r3 = r3.iterator()
        L8f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto La7
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.CharSequence r4 = wk5.n0.q0(r4)
            java.lang.String r4 = r4.toString()
            r0.add(r4)
            goto L8f
        La7:
            java.lang.String r3 = r12.f72848d
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Lb0
            goto Lb1
        Lb0:
            r2 = r13
        Lb1:
            boolean r12 = r12.k()
            if (r12 == 0) goto Lc6
            java.lang.Class<lz.h> r12 = lz.h.class
            bv4.m r12 = bv4.n0.c(r12)
            lz.h r12 = (lz.h) r12
            java.lang.String r13 = "appbrand"
            kz.a r12 = (kz.a) r12
            r12.da(r13)
        Lc6:
            r12 = r2 & 1
            r12 = r12 ^ r1
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.precondition.a.k(com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC, com.tencent.mm.plugin.appbrand.report.AppBrandStatObject):boolean");
    }

    public void onDestroy() {
        d();
    }

    @Override // android.content.MutableContextWrapper
    public final void setBaseContext(Context context) {
        super.setBaseContext(context);
        if (c()) {
            if (this.f80064d) {
                ((ConcurrentLinkedQueue) this.f80067g).clear();
                return;
            }
            while (!((ConcurrentLinkedQueue) this.f80067g).isEmpty()) {
                if (!c()) {
                    m2.e("MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess", "fileAllPendingUiTasks but !currentInUiEnv, return", null);
                    ((ConcurrentLinkedQueue) this.f80067g).clear();
                    return;
                }
                try {
                    ((Runnable) ((ConcurrentLinkedQueue) this.f80067g).poll()).run();
                } catch (ClassCastException e16) {
                    if (!e16.getMessage().endsWith("cannot be cast to com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI")) {
                        throw e16;
                    }
                    m2.n("MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess", e16, "mUiEnvQueue.poll().run()", new Object[0]);
                    ((ConcurrentLinkedQueue) this.f80067g).clear();
                    return;
                }
            }
        }
    }
}
