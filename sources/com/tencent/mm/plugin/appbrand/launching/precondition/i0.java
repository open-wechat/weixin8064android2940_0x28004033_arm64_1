package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.task.s0;

/* loaded from: classes8.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f80126d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f80127e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f80128f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppBrandInitConfigWC appBrandInitConfigWC, k0 k0Var, AppBrandStatObject appBrandStatObject) {
        super(1);
        this.f80126d = appBrandInitConfigWC;
        this.f80127e = k0Var;
        this.f80128f = appBrandStatObject;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.appbrand.task.j process = (com.tencent.mm.plugin.appbrand.task.j) obj;
        kotlin.jvm.internal.o.g(process, "process");
        boolean zL = process.l();
        AppBrandInitConfigWC appBrandInitConfigWC = this.f80126d;
        appBrandInitConfigWC.Y1 = zL;
        appBrandInitConfigWC.X = s0.f83978h.a().k().indexOf(process);
        di5.q qVar = this.f80127e.f80137c;
        if (qVar != null) {
            qVar.invoke(appBrandInitConfigWC, this.f80128f, process);
        }
        return oh5.f0.f319900a;
    }
}
