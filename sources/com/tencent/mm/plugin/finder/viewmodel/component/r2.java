package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;

/* loaded from: classes2.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.s4 f127599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(com.tencent.mm.plugin.finder.view.s4 s4Var) {
        super(1);
        this.f127599d = s4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderCommentDrawer finderCommentDrawer;
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.finder.view.s4 s4Var = this.f127599d;
        if (s4Var != null && (finderCommentDrawer = s4Var.f124980a) != null) {
            finderCommentDrawer.h(it);
        }
        return oh5.f0.f319900a;
    }
}
