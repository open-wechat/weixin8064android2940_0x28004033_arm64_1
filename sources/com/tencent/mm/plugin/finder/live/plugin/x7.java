package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.view.FinderLiveFloatContainer;

/* loaded from: classes3.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f108957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(z7 z7Var) {
        super(0);
        this.f108957d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        z7 z7Var = this.f108957d;
        z7Var.K0(0);
        ah0.v.V(new y7(z7Var));
        FinderLiveFloatContainer finderLiveFloatContainer = z7Var.f109225r;
        kotlin.jvm.internal.o.f(finderLiveFloatContainer, "access$getRootView$p(...)");
        int i16 = FinderLiveFloatContainer.f109511J;
        finderLiveFloatContainer.g(null);
        z7Var.f109233z = true;
        return oh5.f0.f319900a;
    }
}
