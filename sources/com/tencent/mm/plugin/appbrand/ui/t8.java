package com.tencent.mm.plugin.appbrand.ui;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.ui.oj;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public enum t8 implements bd {
    INSTANCE;

    public static void a(AppBrandRuntime appBrandRuntime, int i16, Animation.AnimationListener animationListener) throws Resources.NotFoundException {
        com.tencent.mm.plugin.appbrand.widget.q qVar = appBrandRuntime.f70478r;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        boolean zC = g4.a1.c(qVar);
        com.tencent.mm.plugin.appbrand.widget.q qVar2 = appBrandRuntime.f70478r;
        if (!zC) {
            qVar2.setWillNotDraw(true);
            qVar2.post(new r8(appBrandRuntime, i16, animationListener));
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(com.tencent.mm.sdk.platformtools.a3.f181960a, i16);
        animationLoadAnimation.setAnimationListener(new s8(animationListener, appBrandRuntime));
        qVar2.startAnimation(animationLoadAnimation);
        if (appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6) {
            HalfScreenConfig halfScreenConfig = ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).a0().D1;
            if (halfScreenConfig.c()) {
                if (halfScreenConfig.D == h21.e2.f258156e) {
                    View viewFindViewById = qVar2.getRootView().findViewById(R.id.w_);
                    if (viewFindViewById instanceof yc1.e) {
                        yc1.e eVar = (yc1.e) viewFindViewById;
                        eVar.getClass();
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, (int) animationLoadAnimation.getDuration());
                        valueAnimatorOfInt.setDuration(animationLoadAnimation.getDuration() * 10);
                        valueAnimatorOfInt.addUpdateListener(new yc1.a(eVar, animationLoadAnimation, valueAnimatorOfInt));
                        valueAnimatorOfInt.start();
                    }
                }
            }
        }
    }

    public static boolean h() {
        return oj.s0() && !c1.Companion.b();
    }

    public static int i(AppBrandStatObject appBrandStatObject) {
        if (appBrandStatObject == null) {
            return 0;
        }
        return appBrandStatObject.f82713f;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean n(com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r5) {
        /*
            boolean r0 = r5 instanceof com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L19
            r3 = r5
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r3 = (com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC) r3
            com.tencent.mm.plugin.appbrand.api.ParcelableMultiTaskData r4 = r3.f72879r2
            if (r4 != 0) goto L17
            com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r3 = r3.R1
            int r3 = i(r3)
            r4 = 1187(0x4a3, float:1.663E-42)
            if (r3 != r4) goto L19
        L17:
            r3 = r1
            goto L1a
        L19:
            r3 = r2
        L1a:
            if (r3 == 0) goto L1d
            return r1
        L1d:
            if (r0 == 0) goto L24
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r5 = (com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC) r5
            boolean r5 = r5.f72885x2
            return r5
        L24:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.t8.n(com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig):boolean");
    }

    public static boolean o(AppBrandRuntime appBrandRuntime) {
        if (!(appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6)) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.k6 k6Var = (com.tencent.mm.plugin.appbrand.k6) appBrandRuntime;
        return k6Var.w2() || k6Var.H1().f82713f == 1099;
    }

    public void j(Activity activity, AppBrandInitConfig appBrandInitConfig) {
        if (activity == null) {
            return;
        }
        if (appBrandInitConfig == null && (activity instanceof AppBrandUI)) {
            com.tencent.mm.plugin.appbrand.xb xbVarH7 = ((AppBrandUI) activity).h7();
            AppBrandRuntime activeRuntime = xbVarH7 == null ? null : xbVarH7.getActiveRuntime();
            if (activeRuntime != null) {
                appBrandInitConfig = activeRuntime.a0();
            }
        }
        if (appBrandInitConfig instanceof AppBrandInitConfigWC) {
            AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) appBrandInitConfig;
            if (h21.e3.DISABLED == appBrandInitConfigWC.m()) {
                activity.overridePendingTransition(0, 0);
                return;
            }
            if (h21.e3.POPUP == appBrandInitConfigWC.m()) {
                activity.overridePendingTransition(R.anim.p, R.anim.a7);
                return;
            }
            HalfScreenConfig halfScreenConfig = appBrandInitConfigWC.D1;
            if (halfScreenConfig != null && halfScreenConfig.c() && (activity instanceof AppBrandPluginUI)) {
                ((AppBrandPluginUI) activity).j7(appBrandInitConfigWC);
                return;
            } else if (appBrandInitConfigWC.U1 || appBrandInitConfigWC.C1 == 1) {
                activity.overridePendingTransition(com.tencent.mm.ui.nc.f196247c, com.tencent.mm.ui.nc.f196248d);
                return;
            }
        }
        if (h()) {
            activity.overridePendingTransition(0, R.anim.a7);
        } else {
            activity.overridePendingTransition(R.anim.a6, R.anim.a7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(android.app.Activity r7, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r8) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.ui.t8.k(android.app.Activity, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig):void");
    }

    public void l(AppBrandRuntime appBrandRuntime, Runnable runnable, AppBrandRuntime appBrandRuntime2, Runnable runnable2) throws Resources.NotFoundException {
        int iOrdinal;
        if (appBrandRuntime2 == null) {
            return;
        }
        HalfScreenConfig halfScreenConfig = appBrandRuntime2 instanceof com.tencent.mm.plugin.appbrand.k6 ? ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime2).a0().D1 : null;
        int i16 = R.anim.p;
        int i17 = R.anim.a7;
        if (halfScreenConfig == null || !halfScreenConfig.c()) {
            if (h21.e3.DISABLED == ((AppBrandInitConfigWC) appBrandRuntime2.a0()).m()) {
                i16 = 0;
            } else if (o(appBrandRuntime2)) {
                i17 = com.tencent.mm.ui.nc.f196248d;
                i16 = com.tencent.mm.ui.nc.f196247c;
            }
        } else if (!com.tencent.mm.plugin.appbrand.widget.halfscreen.f.shouldUseCenterPopStyle(halfScreenConfig.D) && (iOrdinal = halfScreenConfig.a(appBrandRuntime2.U()).ordinal()) != 0) {
            i17 = iOrdinal != 1 ? i16 : com.tencent.mm.ui.nc.f196248d;
        }
        if (i17 != 0) {
            a(appBrandRuntime2, i17, new p8(this, appBrandRuntime2, runnable2));
        } else if (runnable2 != null) {
            com.tencent.mm.sdk.platformtools.x3.h(runnable2);
        }
        if (appBrandRuntime != null) {
            if (i16 != 0) {
                a(appBrandRuntime, i16, new q8(this, runnable));
            } else if (runnable != null) {
                com.tencent.mm.sdk.platformtools.x3.h(runnable);
            }
        }
    }

    public void m(AppBrandRuntime appBrandRuntime, Runnable runnable, AppBrandRuntime appBrandRuntime2, Runnable runnable2) {
        int iOrdinal;
        if (appBrandRuntime == null) {
            return;
        }
        boolean z16 = appBrandRuntime instanceof com.tencent.mm.plugin.appbrand.k6;
        HalfScreenConfig halfScreenConfig = z16 ? ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).a0().D1 : null;
        int i16 = R.anim.p;
        int i17 = R.anim.a9;
        if (halfScreenConfig == null || !halfScreenConfig.c()) {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = z16 ? ((com.tencent.mm.plugin.appbrand.k6) appBrandRuntime).a0() : null;
            if (appBrandInitConfigWCA0 != null && h21.e3.DISABLED == appBrandInitConfigWCA0.l()) {
                if (runnable != null) {
                    runnable.run();
                }
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            }
            if (o(appBrandRuntime)) {
                i17 = com.tencent.mm.ui.nc.f196245a;
            }
            if (o(appBrandRuntime)) {
                i16 = com.tencent.mm.ui.nc.f196246b;
            }
        } else if (!com.tencent.mm.plugin.appbrand.widget.halfscreen.f.shouldUseCenterPopStyle(halfScreenConfig.D) && (iOrdinal = halfScreenConfig.a(appBrandRuntime.U()).ordinal()) != 0) {
            i17 = iOrdinal != 1 ? R.anim.p : com.tencent.mm.ui.nc.f196245a;
        }
        a(appBrandRuntime, i17, new n8(this, appBrandRuntime, runnable));
        if (appBrandRuntime2 != null) {
            a(appBrandRuntime2, i16, new o8(this, runnable2));
        }
    }
}
