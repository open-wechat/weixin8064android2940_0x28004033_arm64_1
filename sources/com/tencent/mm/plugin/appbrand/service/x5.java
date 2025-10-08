package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;
import com.tencent.mm.plugin.appbrand.t8;
import vj.z6;

/* loaded from: classes8.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b6 f83643d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(b6 b6Var) {
        super(0);
        this.f83643d = b6Var;
    }

    @Override // di5.a
    public Object invoke() {
        b6 b6Var = this.f83643d;
        if (b6Var.f() == null || b6Var.g() == null) {
            return null;
        }
        t8 t8Var = b6Var.f83470a;
        if ((t8Var != null ? t8Var.getRuntime() : null) == null) {
            return null;
        }
        z6 z6VarF = b6Var.f();
        kotlin.jvm.internal.o.d(z6VarF);
        AppBrandCommonBindingJni appBrandCommonBindingJniG = b6Var.g();
        kotlin.jvm.internal.o.d(appBrandCommonBindingJniG);
        return new u5(z6VarF, appBrandCommonBindingJniG, new w5(b6Var), b6Var.f83471b, (com.tencent.mm.plugin.appbrand.jsruntime.t) ((gi5.a) b6Var.f83472c).a(b6Var, b6.f83469g[0]));
    }
}
