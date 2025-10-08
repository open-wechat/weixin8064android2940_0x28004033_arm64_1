package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class qj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ yj f117265d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(yj yjVar) {
        super(0);
        this.f117265d = yjVar;
    }

    @Override // di5.a
    public Object invoke() {
        yj yjVar = this.f117265d;
        FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) ((oh5.n) yjVar.f117531m).getValue();
        kotlin.jvm.internal.o.f(finderRefreshLayout, "access$getRlLayout(...)");
        return new pj(yjVar, finderRefreshLayout);
    }
}
