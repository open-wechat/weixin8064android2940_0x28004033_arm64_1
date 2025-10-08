package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class e0 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f111635d;

    public e0(h0 h0Var) {
        this.f111635d = h0Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        h0 h0Var = this.f111635d;
        if (i16 > 0) {
            com.tencent.mm.ui.widget.dialog.v1 v1Var = h0Var.f111735g.f389042c;
            ViewGroup.LayoutParams layoutParams = v1Var.f198618f.getLayoutParams();
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(0, 0, 0, i16);
            }
            v1Var.f198618f.requestLayout();
            return;
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var2 = h0Var.f111735g.f389042c;
        ViewGroup.LayoutParams layoutParams2 = v1Var2.f198618f.getLayoutParams();
        marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(0, 0, 0, 0);
        }
        v1Var2.f198618f.requestLayout();
    }
}
