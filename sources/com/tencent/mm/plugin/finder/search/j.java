package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import dz0.w6;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderContactSearchIncludeFollowUI f118288d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI) {
        super(0);
        this.f118288d = finderContactSearchIncludeFollowUI;
    }

    @Override // di5.a
    public Object invoke() {
        Context contextXg = ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Xg();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextXg);
        b4Var.f198353c = "notify " + ah0.v.t(this.f118288d.f118067u) + " failed";
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
