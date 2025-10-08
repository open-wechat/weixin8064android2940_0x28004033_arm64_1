package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.view.WindowManager;
import com.tencent.mm.ui.n9;

/* loaded from: classes8.dex */
public class q0 implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f82544a;

    public q0(Activity activity) {
        this.f82544a = activity;
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.m0
    public boolean a() {
        return ue.y.f372555a.h(this.f82544a);
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.m0
    public void b(WindowManager.LayoutParams layoutParams) {
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.m0
    public int c() {
        Activity activity = this.f82544a;
        if (activity == null) {
            return 0;
        }
        ue.z zVar = ue.y.f372556b;
        return zVar != null ? zVar.c(activity) : n9.b(activity);
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.m0
    public void d(Configuration configuration) {
    }
}
