package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g2 f117499d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(g2 g2Var) {
        super(0);
        this.f117499d = g2Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderRefreshLayout rlLayout = this.f117499d.getRlLayout();
        kotlin.jvm.internal.o.f(rlLayout, "access$getRlLayout(...)");
        return new com.tencent.mm.plugin.finder.view.ph(rlLayout);
    }
}
