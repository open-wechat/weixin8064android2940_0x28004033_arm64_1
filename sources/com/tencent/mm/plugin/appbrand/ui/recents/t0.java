package com.tencent.mm.plugin.appbrand.ui.recents;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f84924d;

    /* renamed from: e */
    public final /* synthetic */ u0 f84925e;

    public t0(u0 u0Var, boolean z16) {
        this.f84925e = u0Var;
        this.f84924d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        e2 e2Var;
        u0 u0Var = this.f84925e;
        if (!u0Var.f84929a.f84787y.w() && (e2Var = u0Var.f84929a.f84787y) != null) {
            try {
                e2Var.notifyItemChanged(e2Var.getItemCount() - 1);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandLauncherRecentsList", "adjustListBottomDivider notifyItemChanged e=%s", e16);
            }
        }
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = u0Var.f84929a;
        f1 f1Var = appBrandLauncherRecentsList.H;
        if (f1Var != null) {
            boolean z16 = (this.f84924d || appBrandLauncherRecentsList.f84787y.w()) ? false : true;
            View view = f1Var.f84848c;
            int i16 = z16 ? 0 : 4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListFooter", "setShowDivider", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListFooter", "setShowDivider", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
