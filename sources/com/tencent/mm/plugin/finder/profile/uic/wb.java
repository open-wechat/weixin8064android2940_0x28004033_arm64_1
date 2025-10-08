package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class wb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fc f117443d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(fc fcVar) {
        super(0);
        this.f117443d = fcVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderRefreshLayout rlLayout = this.f117443d.getRlLayout();
        kotlin.jvm.internal.o.f(rlLayout, "access$getRlLayout(...)");
        return new com.tencent.mm.plugin.finder.view.ph(rlLayout);
    }
}
