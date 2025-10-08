package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class v0 implements a1, z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f80377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f80378b;

    public v0(kotlinx.coroutines.q qVar, a1 a1Var) {
        this.f80377a = qVar;
        this.f80378b = a1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.a1
    public boolean a(String[] instanceIdHolder) {
        kotlin.jvm.internal.o.g(instanceIdHolder, "instanceIdHolder");
        a1 a1Var = this.f80378b;
        if (a1Var != null) {
            return a1Var.a(instanceIdHolder);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p0
    /* renamed from: c */
    public void b(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject, int i16) {
        kotlinx.coroutines.q qVar = this.f80377a;
        if (((kotlinx.coroutines.r) qVar).m()) {
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(appBrandInitConfigWC));
        }
    }
}
