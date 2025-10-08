package com.tencent.mm.plugin.remittance.ui;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public final class e7 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceRemarkInputHalfPage f148385d;

    public e7(RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage) {
        this.f148385d = remittanceRemarkInputHalfPage;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage = this.f148385d;
        remittanceRemarkInputHalfPage.f148253m = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRemarkInputHalfPage", "[mKeyboardHeight] \uff1a" + i16, null);
        if (i16 > 0) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var = remittanceRemarkInputHalfPage.f148251h;
            if (o3Var == null || !o3Var.h()) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = o3Var.f198538g.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i16);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new j7(remittanceRemarkInputHalfPage, o3Var));
            valueAnimatorOfInt.addListener(new k7(o3Var));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
            return;
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = remittanceRemarkInputHalfPage.f148251h;
        if (o3Var2 == null || !o3Var2.h()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = o3Var2.f198538g.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(o3Var2.f198538g.getPaddingBottom(), 0);
        valueAnimatorOfInt2.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt2.addUpdateListener(new h7(o3Var2));
        o3Var2.f198538g.getPaddingBottom();
        valueAnimatorOfInt2.addListener(new i7(o3Var2));
        valueAnimatorOfInt2.setDuration(200L);
        valueAnimatorOfInt2.start();
    }
}
