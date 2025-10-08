package com.tencent.mm.plugin.finder.ui;

import android.content.Context;

/* loaded from: classes2.dex */
public final class ta extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostAtUI f122113d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(FinderPostAtUI finderPostAtUI) {
        super(0);
        this.f122113d = finderPostAtUI;
    }

    @Override // di5.a
    public Object invoke() {
        Context contextXg = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Xg();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextXg);
        b4Var.f198353c = "notify " + ah0.v.t(this.f122113d.f120994w) + " success";
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
