package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class zh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ hi f117571d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(hi hiVar) {
        super(0);
        this.f117571d = hiVar;
    }

    @Override // di5.a
    public Object invoke() {
        hi hiVar = this.f117571d;
        RefreshLoadMoreLayout refreshLoadMoreLayoutB3 = hiVar.B3();
        kotlin.jvm.internal.o.f(refreshLoadMoreLayoutB3, "access$getRlLayout(...)");
        return new yh(hiVar, refreshLoadMoreLayoutB3);
    }
}
