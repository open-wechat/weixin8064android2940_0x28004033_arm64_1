package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;

/* loaded from: classes.dex */
public final class jc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f126762d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc(xc xcVar) {
        super(0);
        this.f126762d = xcVar;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f126762d.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = "\u6700\u7ec8\u6761\u6570\u4e0d\u591f";
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
