package com.tencent.mm.plugin.wallet_core.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.wxpay.j;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB%\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u00a2\u0006\u0004\b\f\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/wallet_core/ui/view/WalletMaxHeightLinearLayout;", "Landroid/widget/LinearLayout;", "", "maxHeightDp", "Loh5/f0;", "setMaxHeightDp", "maxHeightPx", "setMaxHeightPx", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class WalletMaxHeightLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f170681d;

    /* renamed from: e, reason: collision with root package name */
    public int f170682e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletMaxHeightLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f170682e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, j.f178370i, 0, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(0, -1);
            this.f170681d = integer;
            this.f170682e = integer != -1 ? a.b(getContext(), this.f170681d) : -1;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(this.f170682e, Integer.MIN_VALUE));
    }

    public final void setMaxHeightDp(int i16) {
        this.f170681d = i16;
        this.f170682e = i16 != -1 ? a.b(getContext(), this.f170681d) : -1;
        invalidate();
    }

    public final void setMaxHeightPx(int i16) {
        this.f170682e = i16;
        invalidate();
    }

    public WalletMaxHeightLinearLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f170682e = -1;
    }
}
