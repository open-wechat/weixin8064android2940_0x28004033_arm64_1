package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.ui.widget.DrawnCallBackLinearLayout;
import tw4.y8;

/* loaded from: classes9.dex */
public class OnLayoutChangedLinearLayout extends DrawnCallBackLinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public y8 f186090d;

    public OnLayoutChangedLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.widget.DrawnCallBackLinearLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        y8 y8Var = this.f186090d;
        if (y8Var != null) {
            y8Var.a();
        }
    }

    public void setOnChattingLayoutChangedListener(y8 y8Var) {
        this.f186090d = y8Var;
    }

    public OnLayoutChangedLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
