package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;

/* loaded from: classes2.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.s4 f127827d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(com.tencent.mm.plugin.finder.view.s4 s4Var) {
        super(1);
        this.f127827d = s4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderCommentDrawer finderCommentDrawer = this.f127827d.f124980a;
        if (finderCommentDrawer != null) {
            finderCommentDrawer.t(it);
        }
        return oh5.f0.f319900a;
    }
}
