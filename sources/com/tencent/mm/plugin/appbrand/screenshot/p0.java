package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ LifecycleScope f83402d;

    /* renamed from: e */
    public final /* synthetic */ t0 f83403e;

    /* renamed from: f */
    public final /* synthetic */ String f83404f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(LifecycleScope lifecycleScope, t0 t0Var, String str) {
        super(1);
        this.f83402d = lifecycleScope;
        this.f83403e = t0Var;
        this.f83404f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        us4.i.d(this.f83402d, null, new o0(this.f83403e, this.f83404f, null), 1, null);
        return oh5.f0.f319900a;
    }
}
