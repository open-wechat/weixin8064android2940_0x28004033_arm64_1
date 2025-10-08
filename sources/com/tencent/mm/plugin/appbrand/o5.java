package com.tencent.mm.plugin.appbrand;

import android.util.SparseIntArray;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI;

/* loaded from: classes8.dex */
public class o5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f81198d;

    public o5(p5 p5Var) {
        this.f81198d = p5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5Var = this.f81198d;
        p5Var.f81270d.run();
        if (p5Var.f81273g.getActiveRuntime() == null || AppBrandRuntimeWCAccessible.isGame(p5Var.f81273g.getActiveRuntime())) {
            return;
        }
        AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = p5Var.f81273g;
        SparseIntArray sparseIntArray = AppBrandRuntimeContainerWC.B;
        if (appBrandRuntimeContainerWC.f82549d instanceof AppBrandPluginUI) {
            tw4.f.c(appBrandRuntimeContainerWC.r(), null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainerWC", "reset convertActivityToTranslucent", null);
        }
    }
}
