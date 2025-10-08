package com.tencent.mm.plugin.appbrand.page;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.eclipsesource.mmv8.V8;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.cf;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.widget.recent.AppBrandCommonUsedTaskView;
import com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentTaskView;
import com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentView;
import com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskContainer;
import com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskView;
import com.tencent.mm.plugin.appbrand.widget.recent.BaseAppBrandRecentView;
import com.tencent.mm.plugin.appbrand.widget.recent.MenuAppBrandRecentView;
import com.tencent.mm.plugin.appbrand.widget.recent.o$$a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.skyline.SkylineRuntime;
import com.tencent.xweb.WebView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import tq4.lf;
import wq4.aj3;
import wq4.oa0;

/* loaded from: classes8.dex */
public class h7 extends com.tencent.luggage.sdk.jsapi.component.b {
    public com.tencent.mm.plugin.appbrand.k6 F1;
    public com.tencent.mm.plugin.appbrand.service.r5 G1;
    public AppBrandRecentView H1;
    public rd1.n0 I1;
    public AppBrandTaskView J1;
    public boolean K1;
    public int L1;
    public List M1;
    public final AtomicBoolean N1;
    public final AtomicBoolean O1;
    public f3 P1;
    public a9 Q1;
    public rd1.n R1;
    public final Object S1;
    public volatile zd T1;
    public final com.tencent.mm.plugin.appbrand.report.quality.j0[] U1;
    public final LinkedList V1;
    public int W1;
    public String X1;
    public boolean Y1;
    public Boolean Z1;

    /* renamed from: a2 */
    public final com.tencent.mm.plugin.appbrand.platform.window.activity.r0 f81608a2;

    static {
        u6 u6Var = u6.f82033a;
        u6.f82036d = new ta();
    }

    public h7() {
        this(f7.class);
    }

    public static void b2(h7 h7Var, View view, boolean z16, int i16) {
        String str;
        Activity activityL0;
        AppBrandTaskView appBrandTaskView = h7Var.J1;
        if (appBrandTaskView == null || appBrandTaskView.getRecentCount() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "not show MultiTaskView", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "showMultiTaskView", null);
        AppBrandTaskView appBrandTaskView2 = h7Var.J1;
        String appId = h7Var.getAppId();
        String strE1 = h7Var.e1();
        AppBrandTaskContainer appBrandTaskContainer = (AppBrandTaskContainer) appBrandTaskView2;
        appBrandTaskContainer.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "open appId:%s\uff0c openTaskType:%d", appId, Integer.valueOf(i16));
        appBrandTaskContainer.f86645v = System.currentTimeMillis();
        try {
            str = com.tencent.mm.plugin.appbrand.l.b(appId).a0().f28806v;
            if (str == null) {
                str = "";
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandTask.AppBrandTaskContainer", "innerMenuClickReport, get runtime by %s, e = %s", appId, e16);
            str = null;
        }
        String str2 = str + "_" + appId + "_" + System.currentTimeMillis();
        appBrandTaskContainer.f86642s = str2;
        appBrandTaskContainer.f86643t = appId;
        appBrandTaskContainer.f86644u = strE1;
        com.tencent.mm.plugin.appbrand.report.s0.e(appId, strE1, i16 == 3 ? 66 : 62, str2, com.tencent.mm.sdk.platformtools.x8.i1(), 1, 0);
        com.tencent.mm.plugin.appbrand.widget.recent.b1.a(appId, appBrandTaskContainer.f86642s, 1, "" + appBrandTaskContainer.getRecentCount(), "" + i16, "");
        appBrandTaskContainer.f86632f.f86616q = appBrandTaskContainer.f86642s;
        if (appBrandTaskContainer.getSceneFactory() != null) {
            appBrandTaskContainer.f86632f.f86615p = appBrandTaskContainer.getSceneFactory().getScene();
        }
        AppBrandCommonUsedTaskView appBrandCommonUsedTaskView = appBrandTaskContainer.f86632f;
        appBrandCommonUsedTaskView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "startLoadData", null);
        if (appBrandCommonUsedTaskView.f86609g.isEmpty()) {
            com.tencent.mm.plugin.appbrand.widget.recent.o oVar = new com.tencent.mm.plugin.appbrand.widget.recent.o(appBrandCommonUsedTaskView);
            aj3 aj3Var = com.tencent.mm.plugin.appbrand.widget.recent.k.f86729a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedCache", "getResponse", null);
            aj3 aj3Var2 = com.tencent.mm.plugin.appbrand.widget.recent.k.f86729a;
            if (aj3Var2 != null) {
                appBrandCommonUsedTaskView.post(new o$$a(oVar, aj3Var2));
            }
            if (com.tencent.mm.plugin.appbrand.widget.recent.k.f86729a == null) {
                ((rd5.t0) rd5.t0.f344539d).p(new com.tencent.mm.plugin.appbrand.widget.recent.i(oVar));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "data is valid, show it", null);
            appBrandCommonUsedTaskView.f86610h.setVisibility(0);
            appBrandCommonUsedTaskView.f86611i.notifyDataSetChanged();
            appBrandCommonUsedTaskView.d();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = appBrandTaskContainer.animate();
        appBrandTaskContainer.setScaleX(0.8f);
        appBrandTaskContainer.setScaleY(0.8f);
        appBrandTaskContainer.setAlpha(0.0f);
        viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setInterpolator(new DecelerateInterpolator()).setDuration(250L).setListener(new com.tencent.mm.plugin.appbrand.widget.recent.s0(appBrandTaskContainer, viewPropertyAnimatorAnimate)).start();
        AppBrandRecentTaskView appBrandRecentTaskView = appBrandTaskContainer.f86631e;
        Iterator it = appBrandRecentTaskView.f86625g.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            com.tencent.mm.plugin.appbrand.widget.recent.w0 w0Var = (com.tencent.mm.plugin.appbrand.widget.recent.w0) it.next();
            appBrandRecentTaskView.f86606e.d(3, w0Var.f86803a.f71954d, "" + i17, "");
            i17++;
        }
        if (z16) {
            h7Var.J1.b();
        }
        if (h7Var.I1 == null || (activityL0 = h7Var.L0()) == null || activityL0.getWindow() == null) {
            return;
        }
        activityL0.getWindow().setFlags(1024, 1024);
        h7Var.I1.showAtLocation(activityL0.getWindow().getDecorView(), 17, 0, 0);
        h7Var.K1 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d2(com.tencent.mm.plugin.appbrand.k6 r8) {
        /*
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r1 = r8.a0()
            if (r1 != 0) goto Lb
            return r0
        Lb:
            java.lang.String r8 = r8.f70470m
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            java.lang.Class<iw1.e0> r3 = iw1.e0.class
            r4 = 1
            if (r2 == 0) goto L17
            goto L39
        L17:
            java.lang.String r2 = cc1.b.f22039c
            if (r2 != 0) goto L2d
            bv4.m r2 = bv4.n0.c(r3)
            iw1.e0 r2 = (iw1.e0) r2
            iw1.d0 r5 = iw1.d0.clicfg_android_wxa_skyline_texture_by_appid
            oy1.e r2 = (oy1.e) r2
            java.lang.String r6 = ""
            java.lang.String r2 = r2.Fa(r5, r6, r4)
            cc1.b.f22039c = r2
        L2d:
            java.lang.String r2 = cc1.b.f22039c
            if (r2 == 0) goto L39
            kotlin.jvm.internal.o.d(r8)
            boolean r8 = wk5.n0.y(r2, r8, r0)
            goto L3a
        L39:
            r8 = r0
        L3a:
            if (r8 == 0) goto L3d
            return r4
        L3d:
            java.lang.Boolean r8 = cc1.b.f22038b
            if (r8 == 0) goto L47
            boolean r8 = r8.booleanValue()
            goto Lbf
        L47:
            if (r8 != 0) goto La0
            bv4.m r8 = bv4.n0.c(r3)
            iw1.e0 r8 = (iw1.e0) r8
            iw1.d0 r2 = iw1.d0.clicfg_android_wxa_skyline_texture_by_refresh_rate
            oy1.e r8 = (oy1.e) r8
            int r8 = r8.sa(r2, r0)
            if (r4 != r8) goto L5b
            r8 = r4
            goto L5c
        L5b:
            r8 = r0
        L5c:
            if (r8 == 0) goto L9c
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.o.f(r8, r2)
            java.lang.String r2 = "window"
            java.lang.Object r8 = r8.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.WindowManager"
            kotlin.jvm.internal.o.e(r8, r2)
            android.view.WindowManager r8 = (android.view.WindowManager) r8
            android.view.Display r8 = r8.getDefaultDisplay()
            android.view.Display$Mode[] r8 = r8.getSupportedModes()
            kotlin.jvm.internal.o.d(r8)
            int r2 = r8.length
            r3 = r0
        L80:
            if (r3 >= r2) goto L96
            r5 = r8[r3]
            float r6 = r5.getRefreshRate()
            r7 = 1114636288(0x42700000, float:60.0)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L93
            r5.getRefreshRate()
            r8 = r4
            goto L97
        L93:
            int r3 = r3 + 1
            goto L80
        L96:
            r8 = r0
        L97:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L9e
        L9c:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
        L9e:
            cc1.b.f22038b = r8
        La0:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "sRefreshRateForTexture:"
            r8.<init>(r2)
            java.lang.Boolean r2 = cc1.b.f22038b
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.SkylineABTest"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r2)
            java.lang.Boolean r8 = cc1.b.f22038b
            kotlin.jvm.internal.o.d(r8)
            boolean r8 = r8.booleanValue()
        Lbf:
            if (r8 == 0) goto Lc2
            return r4
        Lc2:
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r8 = r1.D1
            boolean r1 = r8.c()
            if (r1 == 0) goto Ld1
            h21.c2 r8 = r8.Q
            h21.c2 r1 = h21.c2.f258131d
            if (r8 != r1) goto Ld1
            r0 = r4
        Ld1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.h7.d2(com.tencent.mm.plugin.appbrand.k6):boolean");
    }

    public static h7 e2(com.tencent.mm.plugin.appbrand.t8 t8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("SkylinePreloader", "createForSkyline stack:%s", Log.getStackTraceString(new Throwable()));
        return new h7(g7.class, new t7(t8Var));
    }

    public boolean l2() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_recent_use_new, 0);
        return iSa == 1 || iSa == 2 || iSa == 4 || iSa == 5;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.b, com.tencent.mm.plugin.appbrand.page.p5
    public void A1() {
        O1(null);
        super.A1();
        AppBrandRecentView appBrandRecentView = this.H1;
        if (appBrandRecentView != null) {
            BaseAppBrandRecentView baseAppBrandRecentView = (BaseAppBrandRecentView) appBrandRecentView;
            com.tencent.mm.plugin.appbrand.widget.recent.l0 l0Var = baseAppBrandRecentView.f86652d2;
            if (l0Var == com.tencent.mm.plugin.appbrand.widget.recent.l0.MY_APP_BRAND) {
                if (bv4.n0.c(com.tencent.mm.plugin.appbrand.appusage.y5.class) != null) {
                    ((com.tencent.mm.plugin.appbrand.appusage.y5) bv4.n0.c(com.tencent.mm.plugin.appbrand.appusage.y5.class)).remove(baseAppBrandRecentView);
                }
            } else if (l0Var == com.tencent.mm.plugin.appbrand.widget.recent.l0.RECENT_APP_BRAND && bv4.n0.c(com.tencent.mm.plugin.appbrand.appusage.a6.class) != null) {
                ((com.tencent.mm.plugin.appbrand.appusage.a6) bv4.n0.c(com.tencent.mm.plugin.appbrand.appusage.a6.class)).remove(baseAppBrandRecentView);
            }
            ((ArrayList) baseAppBrandRecentView.Y1).clear();
            com.tencent.mm.sdk.platformtools.q3 q3Var = baseAppBrandRecentView.f86655g2;
            if (q3Var != null) {
                q3Var.quit();
            }
        }
        rd1.n0 n0Var = this.I1;
        if (n0Var != null) {
            n0Var.dismiss();
            FrameLayout frameLayout = n0Var.f344431d;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
                n0Var.f344431d = null;
            }
        }
        AppBrandTaskView appBrandTaskView = this.J1;
        if (appBrandTaskView != null) {
            AppBrandTaskContainer appBrandTaskContainer = (AppBrandTaskContainer) appBrandTaskView;
            appBrandTaskContainer.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "release", null);
            com.tencent.mm.sdk.platformtools.q3 q3Var2 = appBrandTaskContainer.f86640q;
            if (q3Var2 != null) {
                q3Var2.quit();
            }
            appBrandTaskContainer.f86631e.getClass();
            appBrandTaskContainer.f86632f.getClass();
            appBrandTaskContainer.f86633g.getClass();
        }
        this.P1 = null;
        this.V1.clear();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void B1() {
        rd1.n0 n0Var = this.I1;
        if (n0Var != null) {
            this.L1 = 6;
            n0Var.dismiss();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void C1() {
        this.P = false;
        synchronized (ge.f81589a) {
            if (ge.f81590b) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StatisticsPageView", "removePageView " + this, null);
                ge.f81591c.remove(this);
            }
        }
        synchronized (this.S1) {
            if (this.T1 != null) {
                this.T1.f82221b.removeCallbacksAndMessages(null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void D1() {
        cb1.v vVar = T1().f70493y;
        d8 d8Var = new d8(this);
        cb1.i iVar = vVar.f21685c;
        if (iVar == null) {
            kotlin.jvm.internal.o.o("capsuleBarView");
            throw null;
        }
        iVar.getCapsuleHomeButton().setOnLongClickListener(d8Var);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_recent_use_new, 0) == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "setCapsuleOptionButtonLongClickListener for recent multi task view", null);
            cb1.v vVar2 = T1().f70493y;
            e8 e8Var = new e8(this);
            cb1.i iVar2 = vVar2.f21685c;
            if (iVar2 != null) {
                iVar2.getOptionBtn().setOnLongClickListener(e8Var);
            } else {
                kotlin.jvm.internal.o.o("capsuleBarView");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public o E0() {
        return new p(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void E1() {
        if (z().compareTo(T1().l2(false)) != 0) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "onPageReady appId[%s] mismatch libReader, self[%s] runtime[%s]", getAppId(), z().Z0(), T1().l2(false).Z0()));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public final List F0() {
        oa0 oa0Var;
        oa0 oa0Var2 = null;
        if (vt0.h.f385975a.b(null, getAppId())) {
            String appId = getAppId();
            LinkedList linkedList = new LinkedList();
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 3, true, true);
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 4, true, true);
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 23, false, false);
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 24, false, false);
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 27, false, false);
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 25, false, false);
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 35, false, false);
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 36, false, false);
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 26, false, false);
            HashMap map = n1.f81799g;
            synchronized (map) {
                if (map.containsKey(appId)) {
                    oa0Var2 = (oa0) map.get(appId);
                } else {
                    n1.a(appId);
                }
            }
            if (oa0Var2 != null && oa0Var2.f406391d) {
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList, 40, false, false);
            }
            this.M1 = linkedList;
            return linkedList;
        }
        if (cf.a(T1())) {
            int i16 = T1().a0().f28816z;
            int i17 = T1().a0().F1;
            getAppId();
            LinkedList linkedList2 = new LinkedList();
            if (i17 != 0) {
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 13, true, false);
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 24, true, false);
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 34, true, false);
            } else {
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 3, true, true);
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 4, true, true);
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 28, true, false);
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 31, true, true);
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 13, false, false);
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 24, false, false);
                com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 34, false, false);
                if (i16 == 4) {
                    com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList2, 25, false, false);
                }
            }
            this.M1 = linkedList2;
            return linkedList2;
        }
        String appId2 = getAppId();
        boolean zGa = ((com.tencent.mm.plugin.multitask.i1) ((com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class))).ga();
        LinkedList linkedList3 = new LinkedList();
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 3, true, true);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 4, true, true);
        if (zGa) {
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 39, true, false);
        }
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 28, true, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 12, true, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 32, true, false);
        AppBrandSysConfigWC appBrandSysConfigWCE = com.tencent.mm.plugin.appbrand.l.e(appId2);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 11, true, !vs4.c.a() && (appBrandSysConfigWCE == null || appBrandSysConfigWCE.f258277r.f71036d == 1));
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 29, true, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 31, true, true);
        if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa()) {
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 22, false, false);
        }
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 33, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 0, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 2, false, false);
        if (!zGa) {
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 39, false, false);
        }
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 23, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 24, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 34, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 27, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 30, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 37, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 38, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 25, false, false);
        com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 26, false, false);
        HashMap map2 = n1.f81799g;
        synchronized (map2) {
            if (map2.containsKey(appId2)) {
                oa0Var = (oa0) map2.get(appId2);
            } else {
                n1.a(appId2);
                oa0Var = null;
            }
        }
        if (oa0Var != null && oa0Var.f406391d) {
            com.tencent.mm.plugin.appbrand.menu.k1.a(linkedList3, 40, false, false);
        }
        this.M1 = linkedList3;
        return linkedList3;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public View G0(ViewGroup viewGroup) {
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.F1;
        if (k6Var == null || !cf.a(k6Var) || !(viewGroup instanceof RelativeLayout) || this.F1.a0().F1 != 0) {
            return null;
        }
        if (this.Q1 == null) {
            this.Q1 = new a9(this.F1.f70463d);
        }
        this.Q1.setJumpBtnOnClickListener(new b8(this));
        this.Q1.c(this.F1.a0().f72850f, this.F1.a0().f72849e, com.tencent.mm.plugin.appbrand.appcache.p.a(this.F1.i0().f258277r.f71036d), this.F1.a0());
        if (vt0.h.f385975a.b(this.F1.Q(), this.F1.f70470m) && this.F1.a0().f28805u1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "set single litegame info", null);
            this.Q1.setLiteGameInfo(this.F1.a0().f28805u1.f72776e);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.topMargin = -getF139119d().getResources().getDimensionPixelSize(R.dimen.nu);
        viewGroup.addView(this.Q1, layoutParams);
        return this.Q1;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void G1(boolean z16) {
        ne.s1 s1VarI0;
        if (!m1() || (s1VarI0 = ((ne.w) Y0()).i0()) == null) {
            return;
        }
        ke.z1 z1Var = s1VarI0.f310641i;
        kotlin.jvm.internal.o.d(z1Var);
        z1Var.v(z16);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.b, com.tencent.mm.plugin.appbrand.page.p5
    public void I1(boolean z16, rd1.h0 h0Var) {
        if (!vt0.h.f385975a.b(null, getAppId())) {
            super.I1(z16, h0Var);
        } else {
            p(new v7(this, z16));
            super.I1(false, rd1.h0.LiteGame);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public final void O1(nb1.g gVar) {
        if (gVar != null) {
            if (gVar.compareTo(this.Y) != 0) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                super.O1(gVar);
                if (T1() != null && T1().U() != null) {
                    o2(T1().U());
                }
                p2();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "setWindowAndroid changed, old:%s, new:%s, appId:%s, url:%s, cost:%dms, stack:%s", this.Y, gVar, getAppId(), e1(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Log.getStackTraceString(new Throwable()));
                return;
            }
            return;
        }
        Context context = ((vg0.c) rg0.j1.p().a()).f381490c;
        com.tencent.mm.plugin.appbrand.platform.window.activity.r0 r0Var = this.f81608a2;
        if (r0Var.f82549d == context && r0Var == this.Y) {
            return;
        }
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        r0Var.y(context);
        super.O1(r0Var);
        o2(context);
        p2();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageViewWC", "setWindowAndroid, impl==null, appId:%s, url:%s, isRunning:%b, cost:%dms", getAppId(), e1(), Boolean.valueOf(isRunning()), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public String Q(String str, String str2, String str3, int i16, boolean z16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, int i17) {
        ib1.a aVar = this.f76747h instanceof ib1.a ? (ib1.a) this.f76747h : null;
        boolean z17 = aVar != null && aVar.g(str, i16);
        try {
            return super.Q(str, str2, str3, i16, z16, c0Var, i17);
        } finally {
            if (z17) {
                aVar.f(str, i16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public void V() {
        if (!com.tencent.mm.plugin.appbrand.jsruntime.m1.e(this) || m1()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "page initNativeTransLogic", null);
        if (xe1.o.f422864a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWebNativeTransInitLogic", "bind already", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWebNativeTransInitLogic", "bind", null);
            fk.x.a();
            String[] strArr = {String.valueOf(V8.getNativeTransManager())};
            try {
                zf5.h hVarB = zf5.j.b(WebView.getCurrentModuleWebCoreType());
                if (hVarB == null) {
                    gg5.w3.c("XWebViewProviderWrapper", "Invoke current runtime native failed, core is null.");
                } else {
                    hVarB.invokeNativeChannel(CdnLogic.PCDNAppID.kGame, strArr);
                }
            } catch (Throwable unused) {
                gg5.w3.c("XWebViewProviderWrapper", "Invoke current runtime native failed. [cmd:30003][params:" + Arrays.toString(strArr) + "]");
            }
            xe1.o.f422864a = true;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = getF139120e();
        final int componentId = getComponentId();
        final String appId = getAppId();
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.NativeTransLogic", "enableXwebNativeTrans componentId:%s ,appId:%s , stack:%s", Integer.valueOf(componentId), appId, Log.getStackTraceString(new Throwable()));
        f139120e.evaluateJavascript("xweb.enableNativeTrans()", null);
        f139120e.evaluateJavascript(";(function(){ return typeof ntrans })();", new ValueCallback() { // from class: com.tencent.mm.plugin.appbrand.jsruntime.m1$$b
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                m2.j("Luggage.NativeTransLogic", "enableXwebNativeTrans componentId:%s, appId:%s, typeof ntrans:%s", Integer.valueOf(componentId), appId, (String) obj);
            }
        });
        com.tencent.mm.plugin.appbrand.jsruntime.m1.a(getF139120e(), getComponentId(), getAppId());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.d0
    public void W(JSONObject jSONObject) {
        super.W(jSONObject);
        b0(jSONObject, "clientVersion", Integer.valueOf(lf.f366626g));
        xe1.n nVar = xe1.n.f422849a;
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebVideo", Boolean.TRUE);
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "XWebVideoMinVersion", 300);
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "supportXWebTouch", Boolean.valueOf(com.tencent.xweb.z2.m()));
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebMap", Boolean.valueOf(xe1.n.d()));
        boolean zM = com.tencent.xweb.z2.m();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", "openXWebSameLayerRendering for Live:%b", Boolean.valueOf(zM));
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebLive", Boolean.valueOf(zM));
        xe1.n nVar2 = xe1.n.f422849a;
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "abtestXWebCameraEnable", Boolean.valueOf(nVar2.a()));
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebCamera", Boolean.valueOf(((Boolean) ((oh5.n) xe1.n.f422858j).getValue()).booleanValue()));
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebTextarea", Boolean.valueOf(((Boolean) ((oh5.n) xe1.n.f422854f).getValue()).booleanValue()));
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "supportXWebTextarea", Boolean.valueOf(nVar2.c()));
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebInput", Boolean.valueOf(((Boolean) ((oh5.n) xe1.n.f422856h).getValue()).booleanValue()));
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "supportXWebInput", Boolean.valueOf(nVar2.b()));
        com.tencent.mm.plugin.appbrand.extendplugin.a.a(jSONObject, "useXWebVoipRoom", Boolean.valueOf(xe1.n.e()));
        b0(jSONObject, "useXWebWebGLCanvas", Boolean.valueOf(xe1.n.f()));
        b0(jSONObject, "useSkiaCanvasRaf", Boolean.valueOf(xe1.n.h()));
        b0(jSONObject, "useNewXWebCanvasToTFP", Boolean.valueOf(xe1.n.g()));
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.b
    public final void W1() {
        FrameLayout frameLayout = this.I;
        if (frameLayout == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewLU", "hideScreenshotCover, pageArea is null", null);
            return;
        }
        FrameLayout frameLayout2 = (FrameLayout) frameLayout.findViewById(R.id.ys);
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
            Bitmap bitmap = frameLayout2.getBackground() instanceof BitmapDrawable ? ((BitmapDrawable) frameLayout2.getBackground()).getBitmap() : null;
            frameLayout2.setBackground(null);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0022  */
    @Override // com.tencent.mm.plugin.appbrand.page.p5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String X0() {
        /*
            r2 = this;
            com.tencent.mm.plugin.appbrand.k6 r0 = r2.T1()
            java.lang.String r1 = "embedWxa"
            kotlin.jvm.internal.o.g(r0, r1)
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r0 = r0.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r0 = r0.D1
            java.lang.String r1 = "halfScreenConfig"
            kotlin.jvm.internal.o.f(r0, r1)
            boolean r1 = r0.c()
            if (r1 == 0) goto L22
            h21.e2 r1 = h21.e2.f258156e
            h21.e2 r0 = r0.D
            if (r0 != r1) goto L22
            r0 = 1
            goto L23
        L22:
            r0 = 0
        L23:
            if (r0 == 0) goto L28
            java.lang.String r0 = "portrait"
            return r0
        L28:
            java.lang.String r0 = super.X0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.h7.X0():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0034  */
    @Override // com.tencent.luggage.sdk.jsapi.component.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y1() {
        /*
            r4 = this;
            com.tencent.mm.plugin.appbrand.k6 r0 = r4.T1()
            boolean r0 = r0.w2()
            r1 = 1
            if (r0 == 0) goto Lf
            r4.n2()
            goto L39
        Lf:
            ge.n r0 = r4.T1()
            de.a r0 = r0.d0()
            int r0 = r0.getPageCount()
            r2 = 0
            if (r0 != r1) goto L34
            com.tencent.mm.plugin.appbrand.page.o r0 = r4.N
            boolean r3 = r0.f81831b
            if (r3 != 0) goto L2b
            boolean r0 = r0.f81832c
            if (r0 != 0) goto L29
            goto L2b
        L29:
            r0 = r2
            goto L2c
        L2b:
            r0 = r1
        L2c:
            if (r0 == 0) goto L34
            rd1.b r0 = r4.H
            r0.setNavHidden(r1)
            goto L39
        L34:
            rd1.b r0 = r4.H
            r0.setNavHidden(r2)
        L39:
            com.tencent.mm.plugin.appbrand.k6 r0 = r4.F1
            com.tencent.mm.plugin.appbrand.weishi.c.a(r0)
            com.tencent.mm.plugin.appbrand.k6 r0 = r4.T1()
            boolean r0 = com.tencent.mm.plugin.appbrand.cf.a(r0)
            if (r0 == 0) goto L4d
            rd1.b r0 = r4.H
            r0.m(r1)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.h7.Y1():void");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public Bitmap Z0() {
        jd.g gVar = (jd.g) P0(jd.g.class);
        if (gVar == null) {
            return a1(false);
        }
        try {
            Bitmap bitmapD = ((jd.o) gVar).f279266g.getMagicBrush().f30030n.d();
            if (bitmapD != null) {
                FrameLayout frameLayout = this.I;
                WeakHashMap weakHashMap = g4.o1.f235921a;
                if (g4.a1.c(frameLayout) && (bitmapD.getWidth() < this.I.getWidth() || bitmapD.getHeight() < this.I.getHeight())) {
                    try {
                        return Bitmap.createScaledBitmap(bitmapD, this.I.getWidth(), this.I.getHeight(), false);
                    } finally {
                        bitmapD.recycle();
                    }
                }
            }
            return bitmapD;
        } catch (NullPointerException | OutOfMemoryError e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandPageViewWC", e16, "hy: exception in get snapshot", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public int b1() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_number_kb_send_height_event, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "getSendNumKeyboardChangeEventValue: %b", Integer.valueOf(iSa));
        return iSa;
    }

    public void c2(ea eaVar) {
        if (Y0() instanceof f7) {
            ((f7) Y0()).I.add(eaVar);
            return;
        }
        if (Y0() instanceof ne.w) {
            if ("wxca8d4b8e8feedc2a".equals(T1().f70470m)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageViewWC", "addOverScrolledListener ignore, miniStore", null);
                return;
            }
            ne.w wVar = (ne.w) Y0();
            wVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageRendererSkylineImpl", "addOverScrolledListener l:%s", eaVar);
            Set set = wVar.H;
            set.add(eaVar);
            if (set.size() == 1) {
                wVar.j0().listenRootScrollViewChange(wVar.M());
                SkylineRuntime skylineRuntimeJ0 = wVar.j0();
                if (skylineRuntimeJ0 != null) {
                    int iM = wVar.M();
                    com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageRendererSkylineImpl", "skylineRuntime:%s componentId:%d", skylineRuntimeJ0, Integer.valueOf(iM));
                    skylineRuntimeJ0.addSkylineScrollViewChange(iM, wVar.I);
                }
            }
        }
    }

    public c81.r1 f2() {
        try {
            ViewGroup viewGroup = this.F;
            Objects.requireNonNull(viewGroup);
            View viewFindViewById = viewGroup.findViewById(R.id.yt);
            if (viewFindViewById instanceof c81.r1) {
                return (c81.r1) viewFindViewById;
            }
        } catch (NullPointerException unused) {
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5, com.tencent.mm.plugin.appbrand.jsapi.c0
    /* renamed from: g2, reason: merged with bridge method [inline-methods] */
    public com.tencent.mm.plugin.appbrand.k6 getRuntime() {
        return (com.tencent.mm.plugin.appbrand.k6) super.T1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    /* renamed from: h2 */
    public com.tencent.mm.plugin.appbrand.service.c0 c1() {
        return (com.tencent.mm.plugin.appbrand.service.c0) super.V1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void i1() {
        super.i1();
        if (this.L == null || this.N == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.F1;
        com.tencent.mm.plugin.appbrand.report.s0.g(k6Var == null ? "" : k6Var.f70470m, e1(), 2);
    }

    public final zd i2() {
        if (this.T1 == null) {
            if (T1() == null) {
                return null;
            }
            synchronized (this.S1) {
                if (this.T1 == null) {
                    this.T1 = new zd(this);
                }
            }
        }
        return this.T1;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.b, com.tencent.mm.plugin.appbrand.page.p5
    public void j1(Context context, AppBrandRuntime appBrandRuntime) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "AppBrandPageViewProfile| init start", null);
        com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) appBrandRuntime;
        this.F1 = k6Var;
        if (z() == null) {
            c0(k6Var.l2(false));
        }
        super.j1(context, appBrandRuntime);
        if (fa1.b.f227592a && !m1()) {
            c2(new y7(this));
        }
        this.H.setCloseButtonClickListener(new z7(this));
        if (appBrandRuntime.f70497z1 && ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).w2()) {
            this.H.setNavButtonLongClickListener(new a8(this));
        }
        this.f76747h = new ib1.a((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime, this);
        x(new com.tencent.mm.plugin.appbrand.jsapi.v() { // from class: com.tencent.mm.plugin.appbrand.page.h7$$b
            @Override // com.tencent.mm.plugin.appbrand.jsapi.v
            public final void c() {
                h7 h7Var = this.f81611d;
                com.tencent.mm.plugin.appbrand.report.quality.j0 j0VarK2 = h7Var.k2(false);
                if (j0VarK2 != null) {
                    if ((j0VarK2.f83123b || j0VarK2.f83124c) && !j0VarK2.f83125d) {
                        com.tencent.mm.plugin.appbrand.report.quality.f1 f1Var = h7Var.T1().F2;
                        com.tencent.mm.plugin.appbrand.report.quality.b1 b1Var = f1Var == null ? null : f1Var.f83107d;
                        if (b1Var != null) {
                            try {
                                if (b1Var.f83068b && !b1Var.c(h7Var)) {
                                    b1Var.b(h7Var, com.tencent.mm.plugin.appbrand.report.quality.h0.f83117g, 0L);
                                }
                            } finally {
                                j0VarK2.f83125d = true;
                            }
                        }
                    }
                }
            }
        });
        h0(new com.tencent.mm.plugin.appbrand.jsapi.z() { // from class: com.tencent.mm.plugin.appbrand.page.h7$$c
            @Override // com.tencent.mm.plugin.appbrand.jsapi.z
            public final void onReady() {
                h7 h7Var = this.f81612a;
                com.tencent.mm.plugin.appbrand.report.quality.f1 f1Var = h7Var.T1().F2;
                com.tencent.mm.plugin.appbrand.report.quality.b1 b1Var = f1Var == null ? null : f1Var.f83107d;
                if (b1Var == null || !b1Var.f83068b || b1Var.c(h7Var)) {
                    return;
                }
                b1Var.b(h7Var, com.tencent.mm.plugin.appbrand.report.quality.h0.f83115e, h7Var.f2() != null ? b1Var.f83071e : b1Var.f83070d);
            }
        });
        n1.a(getAppId());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "AppBrandPageViewProfile| init end", null);
    }

    public p9 j2() {
        if (Y0() instanceof f7) {
            return ((f7) Y0()).k0();
        }
        return null;
    }

    public final com.tencent.mm.plugin.appbrand.report.quality.j0 k2(boolean z16) {
        com.tencent.mm.plugin.appbrand.report.quality.j0[] j0VarArr = this.U1;
        if (j0VarArr[0] == null) {
            synchronized (j0VarArr) {
                com.tencent.mm.plugin.appbrand.report.quality.j0[] j0VarArr2 = this.U1;
                if (j0VarArr2[0] == null) {
                    if (!z16) {
                        return null;
                    }
                    j0VarArr2[0] = new com.tencent.mm.plugin.appbrand.report.quality.j0(this);
                }
            }
        }
        return this.U1[0];
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public boolean l1() {
        AppBrandRuntime runtime = getRuntime();
        if (runtime != null) {
            return (runtime instanceof com.tencent.mm.plugin.appbrand.k6) && cf.a((com.tencent.mm.plugin.appbrand.k6) runtime);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public final boolean m1() {
        return Y0() instanceof ne.w;
    }

    public final void m2(List list, Runnable runnable, final Runnable runnable2, boolean z16) {
        f3 f3Var = this.P1;
        if (f3Var != null) {
            f3Var.d();
        }
        this.Y1 = z16;
        f3 f3Var2 = new f3(this, list);
        this.P1 = f3Var2;
        if (runnable != null) {
            ((HashSet) f3Var2.f81379i).add(runnable);
        }
        f3 f3Var3 = this.P1;
        ((HashSet) f3Var3.f81380m).add(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.h7$$a
            @Override // java.lang.Runnable
            public final void run() {
                h7 h7Var = this.f81609d;
                Runnable runnable3 = runnable2;
                if (runnable3 != null) {
                    h7Var.getClass();
                    runnable3.run();
                }
                h7Var.P1 = null;
            }
        });
        this.P1.g();
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.b, com.tencent.mm.plugin.appbrand.page.p5
    public final boolean n1(long j16, String str, qd qdVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "AppBrandPageViewProfile| loadURL appId:%s, url:%s, stack:%s", getAppId(), str, Log.getStackTraceString(new Throwable()));
        O1(T1().k0());
        return super.n1(j16, str, qdVar);
    }

    public final void n2() {
        HalfScreenConfig halfScreenConfig = T1().a0().D1;
        if (halfScreenConfig.c() && !halfScreenConfig.B && T1().d0().getPageCount() == 1) {
            this.H.setNavHidden(true);
        } else {
            this.H.setNavHidden(false);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public boolean o1() {
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.F1;
        if (k6Var == null || !cf.a(k6Var)) {
            return super.o1();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "SinglePageModeLogic onBackPressed", null);
        com.tencent.mm.plugin.appbrand.x0.g(getAppId(), com.tencent.mm.plugin.appbrand.w0.BACK);
        this.F1.n();
        return true;
    }

    public final void o2(Context context) {
        l lVar;
        rd1.l lVar2 = this.G;
        if (lVar2 != null) {
            lVar2.G(context);
        }
        rd1.b bVar = this.H;
        if (bVar != null && (bVar.getContext() instanceof MutableContextWrapper)) {
            ((MutableContextWrapper) this.H.getContext()).setBaseContext(context);
        }
        if ((Y0() instanceof a) && (lVar = ((a) Y0()).f81327s) != null) {
            lVar.setBaseContext(context);
        }
        if (Y0() instanceof jd.o) {
            jd.o oVar = (jd.o) Y0();
            if (oVar.f279265f != null) {
                Activity activityA = mt4.a.a(context);
                if (activityA != null) {
                    oVar.f279265f.f28790e = activityA;
                } else {
                    oVar.f279265f.f28790e = null;
                }
                jd.y yVar = oVar.f279277u;
                if (yVar != null) {
                    kotlin.jvm.internal.o.g(context, "context");
                    l31.t tVarB = ((com.tencent.mm.minigame.b0) yVar).b();
                    if (tVarB == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("WVA.WVAActivityDelegate", "resetContext, getRenderer is null", null);
                    } else {
                        if (tVarB.f279265f.f28790e != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("WVA.WVAActivityDelegate", "WVA.resetContext: activity attached", null);
                            Activity activityA2 = mt4.a.a(context);
                            if (activityA2 == null) {
                                throw new IllegalStateException("WVA.resetContext: Renderer said attached, but activity is null");
                            }
                            new Handler(Looper.getMainLooper()).post(new com.tencent.mm.minigame.z(activityA2));
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.s("WVA.WVAActivityDelegate", "WVA.resetContext: activity removed", null);
                        }
                    }
                }
            }
        }
        za zaVar = this.L;
        if (zaVar != null) {
            zaVar.f(context);
        }
        c81.r1 r1VarF2 = f2();
        if (r1VarF2 != null) {
            r1VarF2.f(context);
        }
        Iterator it = this.V1.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.appbrand.jsapi.webview.o) it.next()).f(context);
        }
    }

    public final void p2() {
        ba customViewContainer;
        w6 w6VarY0 = Y0();
        if (w6VarY0 != null && (customViewContainer = w6VarY0.getCustomViewContainer()) != null) {
            nb1.k kVarQ0 = Q0();
            customViewContainer.f81398h = kVarQ0;
            kVarQ0.d(new s9(customViewContainer));
        }
        za zaVar = this.L;
        if (zaVar != null) {
            zaVar.setFullscreenImpl(Q0());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public final View q1() {
        return r1(getF139119d());
    }

    public final void q2(boolean z16) {
        T0();
        List list = this.M1;
        if (list == null || ((LinkedList) list).size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageViewWC", "showPageActionSheet appId[%s], url[%s], empty list skip", getAppId(), e1());
        } else {
            m2(this.M1, null, null, z16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.r
    public void r0() {
        s0();
        h0(new w7(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public View r1(Context context) {
        if (cf.a(T1()) || vt0.h.f385975a.b(null, getAppId())) {
            return null;
        }
        AppBrandMenuHeader appBrandMenuHeader = new AppBrandMenuHeader(context);
        appBrandMenuHeader.setPage(this);
        return appBrandMenuHeader;
    }

    public void r2() throws JSONException {
        boolean zBooleanValue;
        String str;
        rd1.b bVar = this.H;
        boolean z16 = true;
        if (bVar != null) {
            bVar.setVisibility(4);
            this.H.l(false, rd1.h0.PageConfig);
            this.H.m(false);
            if (this.H.f344380w) {
                str = T1().P().c(e1()).f258330o.f258224a;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    str = T1().P().a().f258330o.f258224a;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    str = "float";
                }
            } else {
                str = "squeezed";
            }
            K0(!"squeezed".equals(str));
            this.H.setFullscreenMode(false);
        }
        if (this.R1 == null) {
            String str2 = T1().P().c(e1()).f258330o.f258227d;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                if (this.Z1 == null) {
                    this.Z1 = Boolean.valueOf(oj.C());
                }
                zBooleanValue = this.Z1.booleanValue();
            } else {
                zBooleanValue = !"BLACK".equalsIgnoreCase(str2);
            }
            if (!zBooleanValue && !T1().M1()) {
                z16 = false;
            }
            this.R1 = (rd1.n) this.X.a(getF139119d(), rd1.n.class);
            this.G.removeAllViews();
            this.G.addView(this.R1, new ViewGroup.LayoutParams(-1, -1));
            this.G.setStatusBarForegroundStyle(!z16);
            rd1.n nVar = this.R1;
            nVar.setBackgroundColor(z16 ? nVar.getContext().getResources().getColor(R.color.do_res_0x7f06033e) : nVar.getContext().getResources().getColor(R.color.dp));
            nVar.setForegroundColor(z16 ? -1 : -16777216);
            m21.a aVar = nVar.f344427f;
            aVar.f302020b.setImageDrawable(fv4.a.e(nVar.getContext().getResources(), z16 ? R.raw.actionbar_icon_light_close : R.raw.actionbar_icon_dark_close, 0.0f));
            aVar.f302024f.setImageDrawable(fv4.a.e(nVar.getContext().getResources(), z16 ? R.raw.actionbar_icon_light_more : R.raw.actionbar_icon_dark_more, 0.0f));
            aVar.f302027i.setTextColor(z16 ? -1 : -16777216);
            this.R1.setOptionButtonClickListener(new r7(this));
            this.R1.setCloseButtonClickListener(new s7(this));
            rd1.b bVar2 = this.H;
            if (bVar2 != null) {
                this.R1.setMainTitle(bVar2.getMainTitle());
            }
            String string = null;
            if (T1().a0().F1 == 0) {
                h21.k kVar = T1().P().c(e1()).f258330o;
                String str3 = kVar.f258225b;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    try {
                        this.R1.setBackgroundColor(zc1.z.l(str3));
                    } catch (Exception unused) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageViewWC", "decorateSinglePageModeNavigationBarFromPageConfig color parse error", null);
                    }
                }
                double d16 = kVar.f258226c;
                if (d16 >= 0.0d) {
                    this.R1.setBackgroundAlpha(d16);
                }
                String str4 = kVar.f258228e;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                    return;
                }
                this.R1.setMainTitle(str4);
                return;
            }
            if (T1().i0() != null) {
                String str5 = T1().i0().D;
                ht4.e0 e0Var = com.tencent.mm.plugin.appbrand.launching.g9.I;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                    try {
                        string = new JSONObject(str5).getJSONObject("op_info").getString("singlepage_tips");
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LaunchWxaAppInfo", "parseActionBarSecurityTipsWording e:%s", e16);
                    }
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    this.R1.setSecurityTipsTitle(string);
                }
            }
            if ((T1().a0().F1 & 2) == 2) {
                rd1.n nVar2 = this.R1;
                m21.a aVar2 = nVar2.f344427f;
                aVar2.f302028j.setVisibility(8);
                aVar2.f302026h.setVisibility(0);
                aVar2.f302021c.setVisibility(0);
                aVar2.f302025g.getLayoutParams().height = nVar2.getContext().getResources().getDimensionPixelSize(R.dimen.lw);
            } else {
                rd1.n nVar3 = this.R1;
                m21.a aVar3 = nVar3.f344427f;
                aVar3.f302028j.setVisibility(8);
                aVar3.f302026h.setVisibility(0);
                aVar3.f302021c.setVisibility(8);
                aVar3.f302025g.getLayoutParams().height = nVar3.getContext().getResources().getDimensionPixelSize(R.dimen.lv);
            }
            this.R1.setForwardOnClickListener(new u7(this));
            String strQ = this.F1.i0().f28827v;
            if (com.tencent.mm.sdk.platformtools.x8.K0(strQ)) {
                strQ = this.F1.Q();
                if (strQ.length() > 5) {
                    strQ = String.format("%s...", strQ.substring(0, 4));
                }
            }
            this.R1.setForwardText(getF139119d().getString(R.string.a55, strQ));
        }
    }

    public void s2(View view, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "tryEnableMultiTaskView", null);
        if (!l2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "AppBrandTaskView is disable", null);
            return;
        }
        if (T1().w2() || L0() == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "can enable MultiTaskView", null);
        AppBrandTaskContainer appBrandTaskContainer = new AppBrandTaskContainer(L0());
        this.J1 = appBrandTaskContainer;
        appBrandTaskContainer.setSceneFactory(new k7(this));
        rd1.n0 n0Var = new rd1.n0(getF139119d());
        this.I1 = n0Var;
        n0Var.setWidth(-1);
        this.I1.setHeight(-1);
        Bitmap bitmapB2 = T1().b2(false);
        if (bitmapB2 == null || bitmapB2.isRecycled()) {
            this.I1.setBackgroundDrawable(is4.a.i(getF139119d(), R.drawable.bt_));
        } else {
            Bitmap bitmapS = com.tencent.mm.sdk.platformtools.x.S(bitmapB2, 200);
            if (bitmapS != null && !bitmapS.isRecycled()) {
                this.I1.setBackgroundDrawable(new BitmapDrawable(getF139119d().getResources(), bitmapS));
            }
        }
        this.I1.setOnDismissListener(new l7(this));
        this.J1.b();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.I1.a(this.J1, layoutParams);
        this.J1.setTaskViewListener(new m7(this, view, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void t1(boolean z16, Map map, qd qdVar, JSONObject jSONObject) throws JSONException {
        boolean zB;
        super.t1(z16, map, qdVar, jSONObject);
        if (qdVar == qd.NAVIGATE_BACK) {
            String strE1 = e1();
            g21.c cVar = (g21.c) T1().i1(g21.c.class);
            if (cVar != null) {
                v41.g gVar = (v41.g) cVar;
                synchronized (gVar) {
                    zB = kotlin.jvm.internal.o.b("subpackage", gVar.f378229h);
                }
                if (!zB || g21.b.a(T1().L1(), T1().a0().N.F, strE1)) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "refreshChatToolMode pagePath:%s isn't chat tool path.", strE1);
                gVar.b();
            }
        }
    }

    public void t2() {
        ((com.tencent.mm.plugin.appbrand.widget.recent.a2) bv4.n0.c(com.tencent.mm.plugin.appbrand.widget.recent.a2.class)).getClass();
        if (T1().w2()) {
            return;
        }
        try {
            com.tencent.mm.plugin.appbrand.widget.recent.a2 a2Var = (com.tencent.mm.plugin.appbrand.widget.recent.a2) bv4.n0.c(com.tencent.mm.plugin.appbrand.widget.recent.a2.class);
            Context f139119d = getF139119d();
            f8 f8Var = new f8(this);
            ((com.tencent.mm.plugin.appbrand.widget.recent.m0) a2Var).getClass();
            MenuAppBrandRecentView menuAppBrandRecentView = new MenuAppBrandRecentView(f139119d);
            menuAppBrandRecentView.setSceneFactory(f8Var);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) f139119d.getResources().getDimension(R.dimen.ni));
            menuAppBrandRecentView.setPadding(0, (int) f139119d.getResources().getDimension(R.dimen.nj), 0, 0);
            menuAppBrandRecentView.setLayoutParams(layoutParams);
            this.H1 = menuAppBrandRecentView;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandPageViewWC", e16, "appId[%s]", getAppId());
        }
        if (this.H1 == null) {
            return;
        }
        rd1.n0 n0Var = new rd1.n0(getF139119d());
        this.I1 = n0Var;
        n0Var.setWidth(-1);
        this.I1.setBackgroundDrawable(new ColorDrawable());
        this.H1.f1();
        this.I1.setHeight(this.H1.getLayoutParams().height);
        this.H1.setBackground(is4.a.i(getF139119d(), R.drawable.cn));
        this.I1.setContentView(this.H1);
        this.H1.setOnItemClickListener(new j7(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public final boolean w1(View view, Runnable runnable) {
        if (!this.Z) {
            return false;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(view) || T1() == null || !T1().x1()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.x3.h(runnable);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public final boolean x1(View view, Runnable runnable, long j16) {
        if (!this.Z) {
            return false;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(view) || T1() == null || !T1().x1()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.x3.i(runnable, j16);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void y0() {
        super.y0();
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.F1;
        com.tencent.mm.plugin.appbrand.report.s0.g(k6Var == null ? "" : k6Var.f70470m, e1(), 1);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void z0(qd qdVar) {
        super.z0(qdVar);
        h21.f fVarW0 = W0();
        boolean zA = T1().O1.a(this, com.tencent.luggage.sdk.jsapi.component.k.class);
        super.I1((fVarW0.f258321f && zA) ? false : true, rd1.h0.PageConfig);
        if (zA && fVarW0.f258321f && T1().a0().f28816z == 7 && !this.H.f344380w) {
            qe1.v vVar = new qe1.v(fVarW0.f258320e, new n7(this));
            vVar.f336070f = new p7(this);
            vVar.b();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "hasPermission:" + zA + " navigationBarRightButtonHide:" + fVarW0.f258321f + " appServiceType:" + T1().a0().f28816z + " isFullscreenMode:" + this.H.f344380w, null);
        }
        if (cf.a(T1())) {
            v0(new q7(this));
        } else {
            com.tencent.mm.plugin.appbrand.weishi.c.a(T1());
            if (T1() != null && T1().w2()) {
                n2();
            }
        }
        T1().f79175w2.u(this, qdVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void z1(List list, Runnable runnable, Runnable runnable2) {
        m2(list, runnable, runnable2, false);
    }

    public h7(Class cls) {
        this(cls, new x7());
    }

    public h7(Class cls, com.tencent.luggage.sdk.jsapi.component.m mVar) {
        super(cls, mVar);
        this.K1 = false;
        this.L1 = 0;
        this.N1 = new AtomicBoolean(false);
        this.O1 = new AtomicBoolean(false);
        this.R1 = null;
        this.S1 = new byte[0];
        this.U1 = new com.tencent.mm.plugin.appbrand.report.quality.j0[]{null};
        this.V1 = new LinkedList();
        this.W1 = -1;
        this.X1 = "";
        this.Y1 = false;
        this.f81608a2 = new com.tencent.mm.plugin.appbrand.platform.window.activity.r0();
        synchronized (ge.f81589a) {
            if (ge.f81590b) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StatisticsPageView", "addPageView " + this, null);
                ge.f81591c.add(this);
            }
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f76753q = vs4.c.a();
    }
}
