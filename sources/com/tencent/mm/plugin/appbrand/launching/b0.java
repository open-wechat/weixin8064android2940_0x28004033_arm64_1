package com.tencent.mm.plugin.appbrand.launching;

import android.R;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLaunchProxyUI f79631d;

    public b0(AppBrandLaunchProxyUI appBrandLaunchProxyUI) {
        this.f79631d = appBrandLaunchProxyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.launching.precondition.y yVar;
        AppBrandLaunchProxyUI appBrandLaunchProxyUI = this.f79631d;
        if (appBrandLaunchProxyUI.isDestroyed() || appBrandLaunchProxyUI.isFinishing() || (yVar = appBrandLaunchProxyUI.f79476i) == null || !yVar.b()) {
            return;
        }
        try {
            View view = appBrandLaunchProxyUI.f79477m;
            if (view == null) {
                FrameLayout frameLayout = (FrameLayout) appBrandLaunchProxyUI.findViewById(R.id.content);
                View viewInflate = View.inflate(appBrandLaunchProxyUI, com.tencent.mm.R.layout.c1_, null);
                frameLayout.addView(viewInflate, new FrameLayout.LayoutParams(-2, -2, 17));
                ((TextView) viewInflate.findViewById(com.tencent.mm.R.id.jma)).setText(com.tencent.mm.R.string.ggc);
                appBrandLaunchProxyUI.f79477m = viewInflate;
            } else {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/launching/AppBrandLaunchProxyUI$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/launching/AppBrandLaunchProxyUI$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            appBrandLaunchProxyUI.h6(appBrandLaunchProxyUI.f79480p);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandLaunchProxyUI", "attach dialog View e=%s", e16);
        }
    }
}
