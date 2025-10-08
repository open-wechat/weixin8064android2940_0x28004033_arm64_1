package com.tencent.mm.plugin.appbrand.floatball;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.widget.AppBrandGlobalNativeWidgetContainerView;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton;
import com.tencent.mm.plugin.ball.view.ContentFloatBallEduView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;

/* loaded from: classes6.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wt.d0 f73740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f73741e;

    public y(u uVar, wt.d0 d0Var) {
        this.f73741e = uVar;
        this.f73740d = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f73741e;
        uVar.getClass();
        wt.d0 d0Var = (wt.d0) bv4.n0.c(wt.d0.class);
        k6 k6Var = uVar.f73714a;
        AppBrandGlobalNativeWidgetContainerView appBrandGlobalNativeWidgetContainerView = k6Var.f70483t1;
        if (appBrandGlobalNativeWidgetContainerView == null) {
            m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView, GlobalNativeWidgetContainerView is null", null);
        } else if (appBrandGlobalNativeWidgetContainerView.getWidth() == 0) {
            m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView, width is 0", null);
        } else {
            com.tencent.mm.plugin.appbrand.page.z zVar = k6Var.f70485u1;
            if (zVar == null) {
                m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView, GlobalNativeWidgetContainerView is null", null);
            } else {
                cb1.v vVar = k6Var.f70493y;
                if (vVar == null) {
                    m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView, AppBrandCapsuleBarManager is null", null);
                } else {
                    AppBrandOptionButton appBrandOptionButtonD = vVar.d();
                    if (appBrandOptionButtonD.getWidth() == 0 || appBrandOptionButtonD.getHeight() == 0) {
                        m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView, optionButton width=" + appBrandOptionButtonD.getWidth() + ",height=" + appBrandOptionButtonD.getHeight(), null);
                    } else {
                        int[] iArr = new int[2];
                        appBrandOptionButtonD.getLocationInWindow(iArr);
                        Context context = k6Var.f70463d;
                        if (context == null) {
                            m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView, context is null", null);
                        } else {
                            Activity activityU = k6Var.U();
                            if (activityU == null) {
                                m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView, activity is null", null);
                            } else if (activityU.isFinishing() || activityU.isDestroyed()) {
                                m2.j("MicroMsg.AppBrandFloatBallLogic", "addFloatBallEduView, activity isDestroyed", null);
                            } else {
                                ContentFloatBallEduView contentFloatBallEduView = new ContentFloatBallEduView(context);
                                contentFloatBallEduView.setEduText(((vt.f0) d0Var).fa(wt.b0.f416951g));
                                contentFloatBallEduView.setArrowIconPosition(((appBrandGlobalNativeWidgetContainerView.getWidth() - iArr[0]) - (appBrandOptionButtonD.getWidth() / 2)) - lk.a(context, 15));
                                contentFloatBallEduView.setTopOffsetY(appBrandOptionButtonD.getHeight() + iArr[1]);
                                contentFloatBallEduView.animate().alphaBy(0.0f).alpha(1.0f).setDuration(100L).start();
                                contentFloatBallEduView.setDismissListener(new a0(uVar, zVar));
                                ViewGroup frameLayout = new FrameLayout(context);
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                layoutParams.topMargin = 0;
                                layoutParams.leftMargin = 0;
                                layoutParams.gravity = 8388613;
                                frameLayout.setPadding(0, lk.a(context, 6), 0, 0);
                                frameLayout.addView(contentFloatBallEduView, layoutParams);
                                zVar.A(frameLayout);
                                uVar.f73726m = true;
                            }
                        }
                    }
                }
            }
        }
        ((vt.f0) this.f73740d).sa(wt.b0.f416951g, true);
    }
}
