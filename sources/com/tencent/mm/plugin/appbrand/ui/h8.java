package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC;

/* loaded from: classes8.dex */
public class h8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandUI f84538d;

    public h8(AppBrandUI appBrandUI) {
        this.f84538d = appBrandUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandUI appBrandUI = this.f84538d;
        appBrandUI.f84191x = new Configuration(AppBrandUI.g7(appBrandUI));
        appBrandUI.f84192y = false;
        com.tencent.mm.plugin.appbrand.task.z0 z0Var = appBrandUI.W;
        appBrandUI.mRuntimeContainer = new AppBrandRuntimeContainerWC(z0Var);
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = appBrandUI.mRuntimeContainer;
        View view = appBrandUI.f85090i;
        com.tencent.mm.plugin.appbrand.widget.input.g1 g1Var = (com.tencent.mm.plugin.appbrand.widget.input.g1) com.tencent.mm.plugin.appbrand.widget.input.g1.f86191u.pollFirst();
        if (g1Var != null) {
            g1Var.f86193e = view;
            Activity activityA = mt4.a.a(appBrandUI);
            if (activityA == null) {
                activityA = appBrandUI;
            }
            if (g1Var.getContext() instanceof MutableContextWrapper) {
                MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) g1Var.getContext();
                if (mutableContextWrapper.getBaseContext() != activityA) {
                    mutableContextWrapper.setBaseContext(activityA);
                    if (activityA instanceof FragmentActivity) {
                        g1Var.f86199n = new com.tencent.mm.plugin.appbrand.widget.input.p5(activityA);
                    } else {
                        g1Var.f86199n = null;
                    }
                }
            }
        } else {
            g1Var = new com.tencent.mm.plugin.appbrand.widget.input.g1(appBrandUI, view);
        }
        FrameLayout frameLayout = appBrandRuntimeContainerWC.f70513q;
        frameLayout.removeView(g1Var);
        frameLayout.addView(g1Var, frameLayout.getChildCount(), new ViewGroup.LayoutParams(-1, -1));
        appBrandRuntimeContainerWC.f70520x = g1Var;
        frameLayout.requestChildFocus(g1Var, g1Var);
        a8 a8Var = (a8) z0Var;
        a8Var.getClass();
        FrameLayout frameLayout2 = (FrameLayout) a8Var.f84283a.f85090i;
        com.tencent.mm.plugin.appbrand.widget.input.a aVar = appBrandUI.f84184q;
        Activity activity = aVar.f86016a;
        if (activity != null && activity.getWindow() != null && frameLayout2 != null && frameLayout2.getParent() != null && (frameLayout2.getParent() instanceof ViewGroup)) {
            aVar.f86017b = true;
        }
        g8 g8Var = new g8(this, appBrandUI);
        appBrandUI.f84187t = g8Var;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        try {
            boolean zA = eo.h.a(33);
            BroadcastReceiver broadcastReceiver = g8Var.f341417a;
            if (zA) {
                com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(broadcastReceiver, intentFilter);
            } else {
                com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(broadcastReceiver, intentFilter, 4);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseAppBrandUIHomePressReceiver", "register screen off receiver e = " + e16, null);
        }
    }
}
