package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class k5 implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainerWC f79152a;

    public k5(AppBrandRuntimeContainerWC appBrandRuntimeContainerWC) {
        this.f79152a = appBrandRuntimeContainerWC;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i16) {
        Activity activityR;
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.f79152a;
        FrameLayout frameLayout = appBrandRuntimeContainerWC.f70513q;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.b(frameLayout) || (activityR = appBrandRuntimeContainerWC.r()) == null || activityR.getWindow() == null) {
            return;
        }
        oj.e0(activityR.getWindow(), !gk.g(activityR.getWindow().getNavigationBarColor()));
    }
}
