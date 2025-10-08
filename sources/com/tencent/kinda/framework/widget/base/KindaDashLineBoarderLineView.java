package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.facebook.yoga.android.YogaLayout;
import com.tencent.kinda.framework.widget.tools.ColorUtil;
import com.tencent.kinda.gen.DynamicColor;
import com.tencent.kinda.gen.KDashLineBoarderLineView;
import com.tencent.mm.R;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016R\u0016\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/kinda/framework/widget/base/KindaDashLineBoarderLineView;", "Lcom/tencent/kinda/framework/widget/base/MMKViewLayout;", "Lcom/facebook/yoga/android/YogaLayout;", "Lcom/tencent/kinda/gen/KDashLineBoarderLineView;", "Loh5/f0;", "updateBackgroundDrawable", "Landroid/content/Context;", "context", "createView", "", "value", "setDashWidth", "getDashWidth", "Lcom/tencent/kinda/gen/DynamicColor;", "setDashColor", "getDashColor", "dashWidth", "F", "dashColor", "Lcom/tencent/kinda/gen/DynamicColor;", "<init>", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaDashLineBoarderLineView extends MMKViewLayout<YogaLayout> implements KDashLineBoarderLineView {
    private DynamicColor dashColor;
    private float dashWidth;

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateBackgroundDrawable() {
        float f16 = this.dashWidth;
        if ((f16 == 0.0f) || this.dashColor == null) {
            return;
        }
        float fA = a.a(this.mContext, f16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(a.b(this.mContext, 4));
        gradientDrawable.setStroke(a.h(this.mContext, R.dimen.f36457bh), (int) ColorUtil.getColorByMode(this.dashColor), fA, fA);
        ((YogaLayout) getView()).setBackground(gradientDrawable);
    }

    @Override // com.tencent.kinda.gen.KDashLineBoarderLineView
    public DynamicColor getDashColor() {
        return this.dashColor;
    }

    @Override // com.tencent.kinda.gen.KDashLineBoarderLineView
    public float getDashWidth() {
        return this.dashWidth;
    }

    @Override // com.tencent.kinda.gen.KDashLineBoarderLineView
    public void setDashColor(DynamicColor dynamicColor) {
        this.dashColor = dynamicColor;
        updateBackgroundDrawable();
    }

    @Override // com.tencent.kinda.gen.KDashLineBoarderLineView
    public void setDashWidth(float f16) {
        this.dashWidth = f16;
        updateBackgroundDrawable();
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKViewLayout, com.tencent.kinda.framework.widget.base.MMKView
    public YogaLayout createView(Context context) {
        YogaLayout yogaLayout = (YogaLayout) super.createView(context);
        updateBackgroundDrawable();
        o.d(yogaLayout);
        return yogaLayout;
    }
}
