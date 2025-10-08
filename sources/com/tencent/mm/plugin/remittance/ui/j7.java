package com.tencent.mm.plugin.remittance.ui;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class j7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceRemarkInputHalfPage f148456d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148457e;

    public j7(RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f148456d = remittanceRemarkInputHalfPage;
        this.f148457e = o3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        if (com.tencent.mm.ui.o9.c(this.f148456d.f148247d) || oj.d0() || oj.c0() || !eo.h.a(30)) {
            return;
        }
        View view = this.f148457e.f198538g;
        Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        view.setPadding(0, 0, 0, ((Integer) animatedValue).intValue());
    }
}
