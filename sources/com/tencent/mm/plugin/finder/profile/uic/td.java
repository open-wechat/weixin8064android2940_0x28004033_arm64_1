package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class td extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ de f117358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(de deVar) {
        super(0);
        this.f117358d = deVar;
    }

    @Override // di5.a
    public Object invoke() {
        de deVar = this.f117358d;
        RefreshLoadMoreLayout refreshLoadMoreLayoutC3 = deVar.C3();
        kotlin.jvm.internal.o.f(refreshLoadMoreLayoutC3, "access$getRlLayout(...)");
        return new sd(deVar, refreshLoadMoreLayoutC3);
    }
}
