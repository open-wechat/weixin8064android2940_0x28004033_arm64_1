package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$HalfPage;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.page.p9;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.widget.AppBrandGlobalNativeWidgetContainerView;
import com.tencent.mm.plugin.appbrand.xb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes8.dex */
public final class j0 {

    /* renamed from: k */
    public static final m f85924k = new m(null);

    /* renamed from: a */
    public final k6 f85925a;

    /* renamed from: b */
    public boolean f85926b;

    /* renamed from: c */
    public boolean f85927c;

    /* renamed from: d */
    public com.tencent.mm.plugin.appbrand.widget.f0 f85928d;

    /* renamed from: e */
    public yd1.h f85929e;

    /* renamed from: f */
    public k f85930f;

    /* renamed from: g */
    public boolean f85931g;

    /* renamed from: h */
    public final oh5.g f85932h;

    /* renamed from: i */
    public boolean f85933i;

    /* renamed from: j */
    public final Set f85934j;

    public j0(k6 runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f85925a = runtime;
        int i16 = yd1.h.f434876a;
        this.f85929e = yd1.f.f434871a;
        this.f85932h = oh5.h.b(oh5.i.f319905f, new t(this));
        this.f85934j = new LinkedHashSet();
    }

    public final boolean a(k6 k6Var, qd qdVar) {
        if (qdVar == qd.SWITCH_TAB) {
            return false;
        }
        HalfScreenConfig halfScreenConfig = k6Var.a0().D1;
        return halfScreenConfig.c() && halfScreenConfig.f72944o;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r5) {
        /*
            r4 = this;
            r4.k()
            com.tencent.mm.plugin.appbrand.k6 r0 = r4.f85925a
            r1 = 1
            r2 = 0
            if (r5 == 0) goto L30
            boolean r5 = r0.s0()
            if (r5 == 0) goto L75
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r5 = r0.a0()
            java.lang.String r5 = r5.f72858q
            if (r5 == 0) goto L20
            int r5 = r5.length()
            if (r5 != 0) goto L1e
            goto L20
        L1e:
            r5 = r2
            goto L21
        L20:
            r5 = r1
        L21:
            if (r5 != 0) goto L75
            com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar r5 = r4.c()
            if (r5 == 0) goto L75
            r5.a(r1)
            r5.g(r2)
            goto L75
        L30:
            com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar r5 = r4.c()
            if (r5 == 0) goto L75
            boolean r3 = r4.q()
            if (r3 != 0) goto L52
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r3 = r0.a0()
            java.lang.String r3 = r3.f72858q
            if (r3 == 0) goto L4d
            int r3 = r3.length()
            if (r3 != 0) goto L4b
            goto L4d
        L4b:
            r3 = r2
            goto L4e
        L4d:
            r3 = r1
        L4e:
            if (r3 == 0) goto L52
            r3 = r1
            goto L53
        L52:
            r3 = r2
        L53:
            r5.a(r3)
            boolean r3 = r0.s0()
            if (r3 == 0) goto L71
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r0 = r0.a0()
            java.lang.String r0 = r0.f72858q
            if (r0 == 0) goto L6d
            int r0 = r0.length()
            if (r0 != 0) goto L6b
            goto L6d
        L6b:
            r0 = r2
            goto L6e
        L6d:
            r0 = r1
        L6e:
            if (r0 != 0) goto L71
            goto L72
        L71:
            r1 = r2
        L72:
            r5.g(r1)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.j0.b(boolean):void");
    }

    public final BaseAppBrandSingleCloseCapsuleBar c() {
        View viewA;
        cb1.v vVar = this.f85925a.f70493y;
        if (vVar == null || (viewA = vVar.a(R.id.gwu)) == null || !(viewA instanceof BaseAppBrandSingleCloseCapsuleBar)) {
            return null;
        }
        return (BaseAppBrandSingleCloseCapsuleBar) viewA;
    }

    public final String d(AppBrandInitConfigWC appBrandInitConfigWC) {
        boolean z16;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo;
        WxaAttributes$HalfPage wxaAttributes$HalfPage;
        if (vs4.c.a()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        boolean z17 = z16 ? r4.G().getBoolean("appbrand_half_screen_debug_force_firstPageNavigationStyleCustom", false) : false;
        String str2 = null;
        m2.j("MicroMsg.HalfScreenDebugger", "isForceFirstPageNavigationStyleCustom[" + z17 + ']', null);
        if (z17) {
            return "custom";
        }
        if (appBrandInitConfigWC != null && (wxaAttributes$WxaVersionInfo = appBrandInitConfigWC.N) != null && (wxaAttributes$HalfPage = wxaAttributes$WxaVersionInfo.A) != null) {
            str2 = wxaAttributes$HalfPage.f72981d;
        }
        return str2 == null ? "default" : str2;
    }

    public final HalfScreenConfig e() {
        HalfScreenConfig halfScreenConfig = this.f85925a.a0().D1;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        return halfScreenConfig;
    }

    public final boolean f(u2 u2Var) {
        int size;
        l5 l5VarD0 = this.f85925a.d0();
        int i16 = 0;
        while (true) {
            LinkedList linkedList = l5VarD0.f81556p;
            size = -1;
            if (i16 >= linkedList.size()) {
                break;
            }
            if (u2Var == linkedList.get(i16)) {
                size = (linkedList.size() - 1) - i16;
                break;
            }
            i16++;
        }
        boolean z16 = size == 0;
        m2.j("MicroMsg.HalfScreenManger", "wantAnimateHeader backToStackBottomPage[" + z16 + ']', null);
        return z16;
    }

    public final boolean g() {
        com.tencent.mm.plugin.appbrand.widget.f0 f0Var = this.f85928d;
        return (f0Var != null ? f0Var.getCurrentStatus() : null) == com.tencent.mm.plugin.appbrand.widget.o0.f86517f;
    }

    public final boolean h(u2 u2Var) {
        int size;
        l5 l5VarD0 = this.f85925a.d0();
        int i16 = 0;
        while (true) {
            LinkedList linkedList = l5VarD0.f81556p;
            size = -1;
            if (i16 >= linkedList.size()) {
                break;
            }
            if (u2Var == linkedList.get(i16)) {
                size = (linkedList.size() - 1) - i16;
                break;
            }
            i16++;
        }
        boolean z16 = size == 0;
        m2.j("MicroMsg.HalfScreenManger", "wantAnimateHeader navigateToNewPageFromStackBottomPage[" + z16 + ']', null);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(android.graphics.Canvas r5, android.view.View r6, com.tencent.mm.plugin.appbrand.widget.halfscreen.n r7) {
        /*
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.o.g(r7, r0)
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r7 = r4.e()
            boolean r0 = r7.c()
            if (r0 == 0) goto L6e
            boolean r0 = r7.f72950u
            if (r0 != 0) goto L1e
            boolean r0 = r7.f72943n
            if (r0 == 0) goto L6e
        L1e:
            boolean r7 = r7.M
            if (r7 == 0) goto L29
            boolean r7 = r4.g()
            if (r7 == 0) goto L29
            return
        L29:
            com.tencent.mm.plugin.appbrand.k6 r7 = r4.f85925a
            java.lang.String r0 = "embedWxa"
            kotlin.jvm.internal.o.g(r7, r0)
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r0 = r7.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r0 = r0.D1
            java.lang.String r1 = "halfScreenConfig"
            kotlin.jvm.internal.o.f(r0, r1)
            boolean r1 = r0.c()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L4b
            h21.e2 r1 = h21.e2.f258156e
            h21.e2 r0 = r0.D
            if (r0 != r1) goto L4b
            r0 = r2
            goto L4c
        L4b:
            r0 = r3
        L4c:
            if (r0 == 0) goto L59
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r7 = r7.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r7 = r7.D1
            boolean r7 = r7.T
            if (r7 == 0) goto L59
            goto L5a
        L59:
            r2 = r3
        L5a:
            if (r2 == 0) goto L5d
            return
        L5d:
            yd1.h r7 = r4.f85929e
            android.view.View r7 = r7.g()
            boolean r7 = kotlin.jvm.internal.o.b(r7, r6)
            if (r7 == 0) goto L6e
            yd1.h r7 = r4.f85929e
            r7.f(r5, r6)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.j0.i(android.graphics.Canvas, android.view.View, com.tencent.mm.plugin.appbrand.widget.halfscreen.n):void");
    }

    public final void j() {
        BaseAppBrandSingleCloseCapsuleBar baseAppBrandSingleCloseCapsuleBarC;
        boolean z16 = e().f72936d == -1 && !e().f72943n && e().f72944o;
        k6 k6Var = this.f85925a;
        if (k6Var.f70493y != null) {
            if (((this.f85933i && e().c()) || z16) && (baseAppBrandSingleCloseCapsuleBarC = c()) != null) {
                int color = baseAppBrandSingleCloseCapsuleBarC.getContext().getResources().getColor(baseAppBrandSingleCloseCapsuleBarC.h(R.color.aaw));
                cb1.v vVar = k6Var.f70493y;
                if (vVar.f21684b != null) {
                    vVar.c().setBackgroundColor(color);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k() {
        /*
            r7 = this;
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r0 = r7.e()
            boolean r1 = r0.c()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L12
            boolean r1 = r0.f72943n
            if (r1 == 0) goto L12
            r1 = r2
            goto L13
        L12:
            r1 = r3
        L13:
            r4 = 0
            if (r1 == 0) goto L17
            goto L18
        L17:
            r0 = r4
        L18:
            r1 = 2131100271(0x7f06026f, float:1.7812919E38)
            if (r0 == 0) goto Lab
            com.tencent.mm.plugin.appbrand.widget.halfscreen.w r0 = new com.tencent.mm.plugin.appbrand.widget.halfscreen.w
            r0.<init>(r7)
            com.tencent.mm.sdk.platformtools.x3.h(r0)
            com.tencent.mm.plugin.appbrand.k6 r0 = r7.f85925a
            h21.r r5 = r0.P()
            if (r5 == 0) goto L41
            com.tencent.mm.plugin.appbrand.page.h7 r6 = r0.g2()
            if (r6 == 0) goto L38
            java.lang.String r6 = r6.e1()
            goto L39
        L38:
            r6 = r4
        L39:
            h21.f r5 = r5.c(r6)
            if (r5 == 0) goto L41
            java.lang.String r4 = r5.f258319d
        L41:
            int r4 = zc1.z.l(r4)     // Catch: java.lang.Exception -> L46
            goto L47
        L46:
            r4 = -1
        L47:
            boolean r5 = r7.g()
            com.tencent.mm.plugin.appbrand.widget.halfscreen.m r6 = com.tencent.mm.plugin.appbrand.widget.halfscreen.j0.f85924k
            if (r5 == 0) goto L61
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r5 = r7.e()
            boolean r5 = r5.M
            if (r5 == 0) goto L61
            yc1.e r5 = r6.a(r0)
            if (r5 == 0) goto L6a
            r5.setBackgroundColor(r4)
            goto L6a
        L61:
            yc1.e r5 = r6.a(r0)
            if (r5 == 0) goto L6a
            r5.setBackgroundColor(r3)
        L6a:
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r5 = r0.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r5 = r5.D1
            java.lang.String r6 = "halfScreenConfig"
            kotlin.jvm.internal.o.f(r5, r6)
            boolean r6 = r5.c()
            if (r6 == 0) goto L83
            h21.e2 r6 = h21.e2.f258156e
            h21.e2 r5 = r5.D
            if (r5 != r6) goto L83
            r5 = r2
            goto L84
        L83:
            r5 = r3
        L84:
            if (r5 == 0) goto L91
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r0 = r0.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r0 = r0.D1
            boolean r0 = r0.P
            if (r0 == 0) goto L91
            goto L92
        L91:
            r2 = r3
        L92:
            if (r2 == 0) goto La9
            boolean r0 = r7.g()
            if (r0 == 0) goto La0
            yd1.h r0 = r7.f85929e
            r0.b(r4)
            goto La9
        La0:
            yd1.h r0 = r7.f85929e
            int r2 = com.tencent.mm.sdk.platformtools.a3.a(r1)
            r0.b(r2)
        La9:
            oh5.f0 r4 = oh5.f0.f319900a
        Lab:
            if (r4 != 0) goto Lb6
            yd1.h r0 = r7.f85929e
            int r1 = com.tencent.mm.sdk.platformtools.a3.a(r1)
            r0.b(r1)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.j0.k():void");
    }

    public final void l() {
        k6 k6Var = this.f85925a;
        cb1.v vVar = k6Var.f70493y;
        if (vVar != null) {
            vVar.g(R.id.gwu);
            vVar.g(R.id.wr);
        }
        yc1.e eVarA = f85924k.a(k6Var);
        if (eVarA != null) {
            ViewGroup viewGroup = eVarA.f433706f;
            if (viewGroup != null) {
                eVarA.removeView(viewGroup);
            }
            eVarA.f433707g = null;
        }
    }

    public final void m() {
        com.tencent.mm.plugin.appbrand.page.x xVar;
        HalfScreenConfig halfScreenConfigE = e();
        boolean zC = halfScreenConfigE.c();
        k6 k6Var = this.f85925a;
        if (zC && halfScreenConfigE.f72943n) {
            h7 h7VarG2 = k6Var.g2();
            p9 p9VarJ2 = h7VarG2 != null ? h7VarG2.j2() : null;
            xVar = p9VarJ2 instanceof com.tencent.mm.plugin.appbrand.page.x ? (com.tencent.mm.plugin.appbrand.page.x) p9VarJ2 : null;
            if (xVar != null) {
                xVar.R0(true, gb1.b.f237070d);
                return;
            }
            return;
        }
        h7 h7VarG22 = k6Var.g2();
        p9 p9VarJ22 = h7VarG22 != null ? h7VarG22.j2() : null;
        xVar = p9VarJ22 instanceof com.tencent.mm.plugin.appbrand.page.x ? (com.tencent.mm.plugin.appbrand.page.x) p9VarJ22 : null;
        if (xVar != null) {
            int i16 = com.tencent.mm.plugin.appbrand.page.x.L;
            xVar.R0(false, gb1.b.f237070d);
        }
    }

    public final void n(com.tencent.mm.plugin.appbrand.widget.i iVar) {
        AppBrandGlobalNativeWidgetContainerView appBrandGlobalNativeWidgetContainerView;
        k6 k6Var;
        xb xbVar;
        try {
            k6Var = this.f85925a;
            xbVar = k6Var.f70464e;
        } catch (Throwable unused) {
        }
        AppBrandRuntime appBrandRuntimeI = xbVar != null ? xbVar.i(k6Var) : null;
        if (!(appBrandRuntimeI instanceof k6) || (appBrandGlobalNativeWidgetContainerView = ((k6) appBrandRuntimeI).f70483t1) == null) {
            return;
        }
        appBrandGlobalNativeWidgetContainerView.setCapsuleBarBackgroundRenderer(iVar);
    }

    public final void o() {
        b bVar = f.Companion;
        k6 k6Var = this.f85925a;
        boolean zA = bVar.a(k6Var.a0().D1.D);
        HalfScreenConfig halfScreenConfig = k6Var.a0().D1;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        k6Var.f70478r.setRoundCornerProvider(zA ? new x(halfScreenConfig) : (!halfScreenConfig.c() || k6Var.f79175w2.q()) ? null : new y(halfScreenConfig));
    }

    public final boolean p() {
        WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener;
        HalfScreenConfig halfScreenConfig = this.f85925a.a0().D1;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        return halfScreenConfig.c() && (weAppHalfScreenStatusChangeListener = halfScreenConfig.f72945p) != null && weAppHalfScreenStatusChangeListener.f72975d;
    }

    public final boolean q() {
        return e().d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x009c, code lost:
    
        if ((r0.c() == 1.0f) != false) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:99:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.j0.r(boolean, boolean):void");
    }

    public final ValueAnimator s(long j16) {
        yd1.h hVar = this.f85929e;
        return hVar.d(hVar.h(), this.f85929e.e(), j16);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t() {
        /*
            r2 = this;
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r0 = r2.e()
            boolean r1 = r0.c()
            if (r1 == 0) goto L12
            h21.e2 r1 = h21.e2.f258156e
            h21.e2 r0 = r0.D
            if (r0 != r1) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            if (r0 == 0) goto L1e
            com.tencent.mm.plugin.appbrand.widget.halfscreen.b0 r0 = new com.tencent.mm.plugin.appbrand.widget.halfscreen.b0
            r0.<init>(r2)
            r2.n(r0)
            goto L22
        L1e:
            r0 = 0
            r2.n(r0)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.j0.t():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(com.tencent.mm.plugin.appbrand.page.h7 r23, com.tencent.mm.plugin.appbrand.page.qd r24) {
        /*
            Method dump skipped, instructions count: 1104
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.j0.u(com.tencent.mm.plugin.appbrand.page.h7, com.tencent.mm.plugin.appbrand.page.qd):void");
    }

    public final void v() {
        HalfScreenConfig halfScreenConfig;
        BaseAppBrandSingleCloseCapsuleBar baseAppBrandSingleCloseCapsuleBarC = c();
        AppBrandInitConfigWC appBrandInitConfigWCA0 = this.f85925a.a0();
        if (baseAppBrandSingleCloseCapsuleBarC != null) {
            if (((appBrandInitConfigWCA0 == null || (halfScreenConfig = appBrandInitConfigWCA0.D1) == null || !halfScreenConfig.f72947r) ? false : true) && kotlin.jvm.internal.o.b(d(appBrandInitConfigWCA0), "custom")) {
                r(false, true);
            }
        }
    }

    public final void w() {
        String username = this.f85925a.a0().f28810x;
        kotlin.jvm.internal.o.f(username, "username");
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new HalfScreenManger$UpdateHistoryListData(username, this.f85925a.f70472o.f72851g, false, 0, 5, null, false), q.class, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(float r9, int r10) {
        /*
            r8 = this;
            com.tencent.mm.plugin.appbrand.k6 r0 = r8.f85925a
            com.tencent.mm.plugin.appbrand.widget.q r0 = r0.f70478r
            android.view.View r0 = r0.getRootView()
            r1 = 2131308998(0x7f0931c6, float:1.8236267E38)
            android.view.View r0 = r0.findViewById(r1)
            if (r0 == 0) goto L27
            com.tencent.mm.plugin.appbrand.widget.halfscreen.k r1 = r8.f85930f
            if (r1 == 0) goto L20
            kotlin.jvm.internal.o.d(r1)
            android.view.View r1 = r1.f85939a
            boolean r1 = kotlin.jvm.internal.o.b(r1, r0)
            if (r1 != 0) goto L27
        L20:
            com.tencent.mm.plugin.appbrand.widget.halfscreen.k r1 = new com.tencent.mm.plugin.appbrand.widget.halfscreen.k
            r1.<init>(r0)
            r8.f85930f = r1
        L27:
            com.tencent.mm.plugin.appbrand.widget.halfscreen.k r0 = r8.f85930f
            if (r0 == 0) goto L44
            android.view.View r3 = r0.f85940b     // Catch: java.lang.Exception -> L44
            android.view.View r4 = r0.f85941c     // Catch: java.lang.Exception -> L44
            if (r3 == 0) goto L44
            if (r4 == 0) goto L44
            r4.getAlpha()     // Catch: java.lang.Exception -> L44
            r3.getLayoutParams()     // Catch: java.lang.Exception -> L44
            com.tencent.mm.plugin.appbrand.widget.halfscreen.j r1 = com.tencent.mm.plugin.appbrand.widget.halfscreen.k.f85935e
            android.view.View r2 = r0.f85939a     // Catch: java.lang.Exception -> L44
            int r7 = r0.f85942d     // Catch: java.lang.Exception -> L44
            r5 = r9
            r6 = r10
            r1.a(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L44
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.j0.x(float, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l y(com.tencent.mm.plugin.appbrand.page.u2 r3, com.tencent.mm.plugin.appbrand.page.u2 r4, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r5) {
        /*
            r2 = this;
            boolean r3 = r2.h(r3)
            boolean r4 = r2.f(r4)
            if (r4 != 0) goto L14
            if (r3 != 0) goto L14
            oh5.l r3 = new oh5.l
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.<init>(r4, r4)
            return r3
        L14:
            java.lang.String r3 = r2.d(r5)
            java.lang.String r0 = "custom"
            boolean r3 = kotlin.jvm.internal.o.b(r3, r0)
            r0 = 1
            r1 = 0
            if (r3 == 0) goto L38
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r3 = r5.D1
            boolean r3 = r3.f72947r
            if (r3 == 0) goto L38
            com.tencent.mm.plugin.appbrand.widget.f0 r3 = r2.f85928d
            if (r3 == 0) goto L31
            com.tencent.mm.plugin.appbrand.widget.o0 r3 = r3.getCurrentStatus()
            goto L32
        L31:
            r3 = 0
        L32:
            com.tencent.mm.plugin.appbrand.widget.o0 r5 = com.tencent.mm.plugin.appbrand.widget.o0.f86517f
            if (r3 != r5) goto L38
            r3 = r0
            goto L39
        L38:
            r3 = r1
        L39:
            if (r4 == 0) goto L45
            if (r3 == 0) goto L45
            oh5.l r3 = new oh5.l
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.<init>(r4, r4)
            return r3
        L45:
            if (r4 != 0) goto L61
            if (r3 == 0) goto L61
            com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar r3 = r2.c()
            if (r3 == 0) goto L56
            boolean r3 = r3.b()
            if (r3 != r0) goto L56
            goto L57
        L56:
            r0 = r1
        L57:
            if (r0 == 0) goto L61
            oh5.l r3 = new oh5.l
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.<init>(r4, r4)
            return r3
        L61:
            oh5.l r3 = new oh5.l
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.<init>(r5, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.j0.y(com.tencent.mm.plugin.appbrand.page.u2, com.tencent.mm.plugin.appbrand.page.u2, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC):oh5.l");
    }

    public final boolean z() {
        k6 k6Var = this.f85925a;
        if (k6Var.a0().f28805u1 != null) {
            return false;
        }
        return k6Var.a0().D1.f72943n || e().f72936d != -1;
    }
}
