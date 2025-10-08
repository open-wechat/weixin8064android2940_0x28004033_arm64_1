package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.task.s0;

/* loaded from: classes8.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f80120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f80121e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LaunchParcel f80122f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AppBrandInitConfigWC appBrandInitConfigWC, k0 k0Var, LaunchParcel launchParcel) {
        super(1);
        this.f80120d = appBrandInitConfigWC;
        this.f80121e = k0Var;
        this.f80122f = launchParcel;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.appbrand.task.j process = (com.tencent.mm.plugin.appbrand.task.j) obj;
        kotlin.jvm.internal.o.g(process, "process");
        boolean zL = process.l();
        AppBrandInitConfigWC appBrandInitConfigWC = this.f80120d;
        appBrandInitConfigWC.Y1 = zL;
        appBrandInitConfigWC.X = s0.f83978h.a().k().indexOf(process);
        di5.q qVar = this.f80121e.f80137c;
        if (qVar != null) {
            AppBrandStatObject statObj = this.f80122f.f80024o;
            kotlin.jvm.internal.o.f(statObj, "statObj");
            qVar.invoke(appBrandInitConfigWC, statObj, process);
        }
        return oh5.f0.f319900a;
    }
}
