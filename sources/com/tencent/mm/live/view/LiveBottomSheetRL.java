package com.tencent.mm.live.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\u000f\u0010\u0011J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/live/view/LiveBottomSheetRL;", "Landroid/widget/RelativeLayout;", "Landroid/view/View;", "contentView", "Loh5/f0;", "setContentView", "Landroid/graphics/drawable/Drawable;", "background", "setContentBg", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-logic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class LiveBottomSheetRL extends RelativeLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveBottomSheetRL(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.bqm, this);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View target, float f16, float f17, boolean z16) {
        o.g(target, "target");
        ViewConfiguration.getMinimumFlingVelocity();
        int i16 = (f17 > 0.0f ? 1 : (f17 == 0.0f ? 0 : -1));
        return super.onNestedFling(target, f16, f17, z16);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View target, int i16, int i17, int[] consumed) {
        o.g(target, "target");
        o.g(consumed, "consumed");
        target.toString();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View target, int i16, int i17, int i18, int i19) {
        o.g(target, "target");
        target.toString();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View child, View target, int i16) {
        o.g(child, "child");
        o.g(target, "target");
        target.toString();
        return (i16 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View child) {
        o.g(child, "child");
        child.toString();
    }

    public final void setContentBg(Drawable drawable) {
        setBackground(drawable);
    }

    public final void setContentView(View contentView) {
        o.g(contentView, "contentView");
        addView(contentView);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveBottomSheetRL(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
