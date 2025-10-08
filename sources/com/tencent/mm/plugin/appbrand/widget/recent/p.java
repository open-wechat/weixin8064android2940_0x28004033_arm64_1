package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f86754d;

    public p(q qVar) {
        this.f86754d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f86754d;
        AppBrandCommonUsedTaskView appBrandCommonUsedTaskView = qVar.f86760a;
        appBrandCommonUsedTaskView.getClass();
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "stopLoading", null);
        appBrandCommonUsedTaskView.f86614o.cancel();
        appBrandCommonUsedTaskView.f86612m.setVisibility(8);
        AppBrandCommonUsedTaskView appBrandCommonUsedTaskView2 = qVar.f86760a;
        if (appBrandCommonUsedTaskView2.f86609g.isEmpty()) {
            appBrandCommonUsedTaskView2.setVisibility(8);
        } else {
            appBrandCommonUsedTaskView2.c();
        }
    }
}
