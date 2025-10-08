package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\fB\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/CornerMaskImageView;", "Lcom/tencent/mm/plugin/sns/ui/MaskImageView;", "", "radius", "Loh5/f0;", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/sns/ui/z1", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class CornerMaskImageView extends MaskImageView {
    public int T;
    public final y45.h2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CornerMaskImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.U = new y45.h2(this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pq3.v2.f330091b);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        setClipToOutline(true);
        setOutlineProvider(new z1(this.T));
    }

    @Override // com.tencent.mm.plugin.sns.ui.MaskImageView, com.tencent.mm.memory.ui.QPictureView, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView");
        super.onAttachedToWindow();
        this.U.a();
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView");
    }

    @Override // com.tencent.mm.plugin.sns.ui.MaskImageView, com.tencent.mm.memory.ui.QPictureView, com.tencent.mm.ui.widget.QImageView, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView");
        super.onDetachedFromWindow();
        this.U.getClass();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView");
    }

    @Override // android.view.View
    public boolean post(Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("post", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView");
        this.U.getClass();
        boolean zPost = super.post(runnable);
        SnsMethodCalculate.markEndTimeMs("post", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView");
        return zPost;
    }

    public final void setRadius(int i16) {
        SnsMethodCalculate.markStartTimeMs("setRadius", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView");
        this.T = i16;
        setClipToOutline(true);
        setOutlineProvider(new z1(i16));
        SnsMethodCalculate.markEndTimeMs("setRadius", "com.tencent.mm.plugin.sns.ui.CornerMaskImageView");
    }
}
