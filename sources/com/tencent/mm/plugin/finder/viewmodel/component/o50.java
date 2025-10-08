package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class o50 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f127255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderSpeedControlUIC f127256e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127257f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o50(float f16, FinderSpeedControlUIC finderSpeedControlUIC, c75.s0 s0Var) {
        super(0);
        this.f127255d = f16;
        this.f127256e = finderSpeedControlUIC;
        this.f127257f = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f127255d == 1.0f;
        FinderSpeedControlUIC finderSpeedControlUIC = this.f127256e;
        if (z16) {
            finderSpeedControlUIC.f125640w.e(false, this.f127257f, "");
        } else {
            jn2.j jVar = finderSpeedControlUIC.f125640w;
            String string = finderSpeedControlUIC.getContext().getString(R.string.ntk, finderSpeedControlUIC.Q3(finderSpeedControlUIC.f125643z));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            jVar.getClass();
            jVar.c().setText(string);
        }
        return oh5.f0.f319900a;
    }
}
