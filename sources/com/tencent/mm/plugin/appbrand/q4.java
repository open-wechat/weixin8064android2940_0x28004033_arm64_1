package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.ui.gk;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class q4 implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainer f82638a;

    public q4(AppBrandRuntimeContainer appBrandRuntimeContainer) {
        this.f82638a = appBrandRuntimeContainer;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i16) {
        int i17;
        Activity activityA;
        AppBrandRuntimeContainer appBrandRuntimeContainer = this.f82638a;
        if (appBrandRuntimeContainer.f70513q.isShown()) {
            FrameLayout frameLayout = appBrandRuntimeContainer.f70513q;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (!g4.a1.b(frameLayout) || (i17 = Build.VERSION.SDK_INT) < 26 || (appBrandRuntimeContainer.f70513q.getWindowSystemUiVisibility() & 2) != 0 || (activityA = mt4.a.a(appBrandRuntimeContainer.f82549d)) == null || activityA.getWindow() == null) {
                return;
            }
            boolean zG = gk.g(activityA.getWindow().getNavigationBarColor());
            Window window = activityA.getWindow();
            boolean z16 = !zG;
            if (window == null || window.getDecorView() == null || i17 < 26) {
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z16 ? systemUiVisibility | 16 : systemUiVisibility & (-17));
        }
    }
}
