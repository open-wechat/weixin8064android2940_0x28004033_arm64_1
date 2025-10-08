package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class s4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f83356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfig f83357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainer f83358f;

    public s4(AppBrandRuntimeContainer appBrandRuntimeContainer, AppBrandRuntime appBrandRuntime, AppBrandInitConfig appBrandInitConfig) {
        this.f83358f = appBrandRuntimeContainer;
        this.f83356d = appBrandRuntime;
        this.f83357e = appBrandInitConfig;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntimeContainer appBrandRuntimeContainer = this.f83358f;
        Activity activityR = appBrandRuntimeContainer.r();
        LinkedList linkedList = com.tencent.mm.plugin.appbrand.widget.input.g1.f86191u;
        com.tencent.mm.plugin.appbrand.widget.input.g1 g1Var = (com.tencent.mm.plugin.appbrand.widget.input.g1) activityR.findViewById(R.id.a0o);
        if (g1Var != null) {
            g1Var.c();
        }
        AppBrandInitConfig appBrandInitConfig = this.f83357e;
        AppBrandRuntime appBrandRuntime = this.f83356d;
        if (appBrandRuntime == null) {
            appBrandRuntimeContainer.D(appBrandInitConfig.f72848d);
        }
        AppBrandRuntime appBrandRuntimeE = appBrandRuntimeContainer.E(appBrandInitConfig.f72848d);
        if (appBrandRuntimeE == null) {
            appBrandRuntimeContainer.H(appBrandRuntime, appBrandRuntimeContainer.B(appBrandInitConfig), appBrandInitConfig);
        } else {
            appBrandRuntimeContainer.G(appBrandRuntime, appBrandRuntimeE, appBrandInitConfig);
        }
    }
}
