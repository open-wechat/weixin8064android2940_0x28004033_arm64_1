package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class fm extends com.tencent.mm.ui.widget.dialog.v1 {
    public final com.tencent.mm.ui.widget.dialog.e2 I;

    /* renamed from: J */
    public com.tencent.mm.ui.widget.dialog.e2 f111820J;

    public fm(Context context) {
        super(context);
        dm dmVar = new dm(this);
        this.I = dmVar;
        m(dmVar);
    }

    @Override // com.tencent.mm.ui.widget.dialog.v1
    public void m(com.tencent.mm.ui.widget.dialog.e2 e2Var) {
        if (kotlin.jvm.internal.o.b(e2Var, this.I)) {
            this.f198628s = e2Var;
        } else {
            this.f111820J = e2Var;
        }
    }

    @Override // com.tencent.mm.ui.widget.dialog.v1
    public void q() {
        ViewTreeObserver viewTreeObserver;
        super.q();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMMCustomHalfBottomDialog", "start openPanel", null);
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).Ta(this);
        View view = this.f198618f;
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new em(this));
    }
}
