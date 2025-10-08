package com.tencent.mm.plugin.appbrand.appusage;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.taskbar.ui.TaskBarView;
import java.lang.ref.WeakReference;
import wq4.ii4;
import wq4.j24;
import wq4.w20;

/* loaded from: classes8.dex */
public final class c1 extends ht4.q0 {

    /* renamed from: m */
    public static volatile c1 f71990m;

    /* renamed from: g */
    public Runnable f71994g;

    /* renamed from: d */
    public final AppBrandLocationInfo f71991d = new AppBrandLocationInfo();

    /* renamed from: e */
    public boolean f71992e = true;

    /* renamed from: f */
    public volatile boolean f71993f = false;

    /* renamed from: h */
    public boolean f71995h = false;

    /* renamed from: i */
    public ru0.c f71996i = null;

    public static c1 G0() {
        if (f71990m == null) {
            synchronized (c1.class) {
                if (f71990m == null) {
                    f71990m = new c1();
                }
            }
        }
        return f71990m;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e0(com.tencent.mm.plugin.appbrand.appusage.c1 r16, int r17, int r18, int r19, long r20, boolean r22, android.os.Bundle r23, int r24, long r25, com.tencent.mm.plugin.appbrand.appusage.b1 r27, yr.i r28) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appusage.c1.e0(com.tencent.mm.plugin.appbrand.appusage.c1, int, int, int, long, boolean, android.os.Bundle, int, long, com.tencent.mm.plugin.appbrand.appusage.b1, yr.i):void");
    }

    public static boolean q0() {
        if (rg0.j1.a()) {
            return ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_HISTORY_HAS_MORE_BOOLEAN, Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public void s0(long j16, boolean z16, Bundle bundle, int i16, int i17) {
        t0(j16, z16, bundle, i16, i17, -1, -1L, null, null);
    }

    public void t0(long j16, boolean z16, Bundle bundle, int i16, int i17, int i18, long j17, b1 b1Var, yr.i iVar) {
        zc1.k0.a().postToWorker(new v0(this, i16, i17, z16, j16, bundle, i18, j17, b1Var, iVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x0(int i16, int i17, int i18, long j16, boolean z16, Bundle bundle, int i19, long j17, b1 b1Var, yr.i iVar) {
        String str;
        ii4 ii4Var;
        String str2;
        ii4 ii4Var2;
        j24 j24Var;
        int i26;
        int i27;
        String str3;
        String str4;
        j24 j24Var2;
        int iCurrentTimeMillis = 0;
        boolean z17 = j17 != -1;
        long jLongValue = z17 ? j17 : ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_HISTORY_LIST_PAGING_LAST_SERVER_MIN_UPDATE_TIME_LONG, -1L)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z16 && j0.f()) {
            if (this.f71995h) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryLogic[collection]", "only sync common used list", null);
                i27 = 8;
            } else {
                i27 = i18 | 8;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryLogic[collection]", "sync all list", null);
            }
            if (TextUtils.isEmpty(j0.f72065d)) {
                w20 w20VarB = j0.b();
                str3 = w20VarB != null ? w20VarB.f413089i : "";
                j0.f72065d = str3;
            } else {
                str3 = j0.f72065d;
            }
            if (iVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "startLoading", null);
                WeakReference weakReference = ((com.tencent.mm.plugin.taskbar.ui.y1) iVar).f162852a;
                final TaskBarView taskBarView = weakReference != null ? (TaskBarView) weakReference.get() : null;
                if (taskBarView != null) {
                    ((com.tencent.mm.feature.appbrand.support.c0) ((yr.j) bv4.n0.c(yr.j.class))).getClass();
                    long jMin = j0.f72071j;
                    if (jMin >= 0) {
                        str4 = "MicroMsg.AppBrandHistoryLogic[collection]";
                    } else {
                        long j18 = j0.b() != null ? r12.f413090m : 0L;
                        j0.f72071j = j18;
                        str4 = "MicroMsg.AppBrandHistoryLogic[collection]";
                        jMin = Math.min(j18, 5000L);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "ljd startLoading updateLoadingWaitMs:%d", Long.valueOf(jMin));
                    if (jMin > 0) {
                        taskBarView.post(new Runnable() { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarView$$a
                            @Override // java.lang.Runnable
                            public final void run() {
                                i44.m mVar = taskBarView.f162624g2;
                                if (mVar != null) {
                                    ImageView imageView = mVar.f266819w;
                                    if (imageView != null) {
                                        imageView.setVisibility(0);
                                    }
                                    if (mVar.f266820x == null) {
                                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 360.0f);
                                        objectAnimatorOfFloat.setDuration(2000L);
                                        objectAnimatorOfFloat.setRepeatCount(-1);
                                        objectAnimatorOfFloat.setRepeatMode(1);
                                        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                                        mVar.f266820x = objectAnimatorOfFloat;
                                    }
                                    ObjectAnimator objectAnimator = mVar.f266820x;
                                    if (objectAnimator != null) {
                                        objectAnimator.start();
                                    }
                                }
                            }
                        });
                        taskBarView.postDelayed(new com.tencent.mm.plugin.taskbar.ui.g1(taskBarView), jMin);
                    }
                } else {
                    str4 = "MicroMsg.AppBrandHistoryLogic[collection]";
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TaskBarView", "startLoading view is recycle", null);
                }
            } else {
                str4 = "MicroMsg.AppBrandHistoryLogic[collection]";
            }
            int count = ((l0) h9.Ma(l0.class)).getCount();
            boolean zE = j0.e();
            boolean zD = j0.d();
            str = str4;
            com.tencent.mm.sdk.platformtools.m2.j(str, "commonAppCount:%d, reportSsid:%b, reportLocation:%b", Integer.valueOf(count), Boolean.valueOf(zE), Boolean.valueOf(zD));
            ii4 ii4VarC = (count <= 0 || !zE) ? null : j0.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (count <= 0 || !zD) {
                j24Var2 = null;
            } else {
                j24Var2 = new j24();
                AppBrandLocationInfo appBrandLocationInfo = this.f71991d;
                j24Var2.f402051e = appBrandLocationInfo.f71940d;
                j24Var2.f402050d = appBrandLocationInfo.f71941e;
                j24Var2.f402052f = appBrandLocationInfo.f71944h;
                if (this.f71992e && appBrandLocationInfo.f71946m > 0) {
                    iCurrentTimeMillis = (int) (System.currentTimeMillis() - appBrandLocationInfo.f71946m);
                }
                j24Var2.f402053g = iCurrentTimeMillis;
                com.tencent.mm.sdk.platformtools.m2.j(str, "isUseCache:%b, cacheTime:%d", Boolean.valueOf(this.f71992e), Integer.valueOf(j24Var2.f402053g));
            }
            i26 = i27;
            ii4Var2 = ii4VarC;
            str2 = str3;
            j24Var = j24Var2;
        } else {
            str = "MicroMsg.AppBrandHistoryLogic[collection]";
            if (z16) {
                ii4Var = null;
                com.tencent.mm.sdk.platformtools.m2.j(str, "not support fetch CommonUsedWeApp", null);
            } else {
                ii4Var = null;
            }
            str2 = "";
            ii4Var2 = ii4Var;
            j24Var = ii4Var2;
            i26 = i18;
        }
        String string = bundle != null ? bundle.getString("session_id", "") : "";
        com.tencent.mm.sdk.platformtools.m2.j(str, "fetchNextPageFromServerImpl reason:%d, sessionId:%s", Integer.valueOf(i16), string);
        new x0(this, i16, i17, i26, (z16 || jLongValue <= 0) ? Integer.MAX_VALUE : (int) jLongValue, i19 > 0 ? i19 : 32, str2, ii4Var2, j24Var, string, b1Var, iVar, i18, i16, z17, bundle, j16, z16, jCurrentTimeMillis).j();
    }
}
