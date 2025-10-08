package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;

/* loaded from: classes2.dex */
public final class gf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f126455d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf(jf jfVar) {
        super(0);
        this.f126455d = jfVar;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f126455d.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = "\u89e6\u53d1\u6295\u653e\u5b9e\u65f6\u56de\u6536";
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
