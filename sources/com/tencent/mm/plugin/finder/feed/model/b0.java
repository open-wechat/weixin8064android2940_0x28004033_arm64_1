package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.u70;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeTabFragment f101847d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(FinderHomeTabFragment finderHomeTabFragment) {
        super(0);
        this.f101847d = finderHomeTabFragment;
    }

    @Override // di5.a
    public Object invoke() {
        xm2.j7 j7VarI3;
        ym2.b0 b0Var;
        FinderHomeTabFragment fragment = this.f101847d;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        u70 u70Var = (u70) d05.z.f207384a.b(fragment).e(u70.class);
        if (u70Var != null && (j7VarI3 = u70Var.I3()) != null && (b0Var = j7VarI3.f424997n) != null) {
            b0Var.f0("GetCommentDetail");
        }
        return oh5.f0.f319900a;
    }
}
