package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.plugin.appbrand.task.y0;

/* loaded from: classes8.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f80131d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var) {
        super(2);
        this.f80131d = k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        AppBrandInitConfigWC config = (AppBrandInitConfigWC) obj;
        AppBrandStatObject stat = (AppBrandStatObject) obj2;
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(stat, "stat");
        y0 y0Var = new y0(config, stat, null);
        s0.f83978h.a().G(y0Var.f29212a, y0Var, new i0(config, this.f80131d, stat));
        return oh5.f0.f319900a;
    }
}
