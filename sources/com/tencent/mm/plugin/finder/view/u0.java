package com.tencent.mm.plugin.finder.view;

import android.app.Activity;

/* loaded from: classes.dex */
public final class u0 extends com.tencent.mm.ui.widget.dialog.v1 {
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public final oh5.g f125109J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(Activity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.I = "CustomInputBottomPage";
        this.f125109J = oh5.h.a(new t0(context, this));
    }

    @Override // com.tencent.mm.ui.widget.dialog.v1
    public void o() {
        ((com.tencent.mm.ui.tools.z3) ((oh5.n) this.f125109J).getValue()).d();
        super.o();
    }

    @Override // com.tencent.mm.ui.widget.dialog.v1
    public void q() {
        ((com.tencent.mm.ui.tools.z3) ((oh5.n) this.f125109J).getValue()).e();
        super.q();
    }
}
