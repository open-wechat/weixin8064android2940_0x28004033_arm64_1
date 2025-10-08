package com.tencent.mm.plugin.sns.ad.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/FullCardContentBackgroundView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FullCardContentBackgroundView extends View {

    /* renamed from: d, reason: collision with root package name */
    public View f153501d;

    /* renamed from: e, reason: collision with root package name */
    public View f153502e;

    /* renamed from: f, reason: collision with root package name */
    public GradientDrawable f153503f;

    /* renamed from: g, reason: collision with root package name */
    public GradientDrawable f153504g;

    public FullCardContentBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.ad.widget.FullCardContentBackgroundView");
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        View view = this.f153501d;
        if (view == null) {
            o.o("mTopLayer");
            throw null;
        }
        if (view.getHeight() > 0) {
            GradientDrawable gradientDrawable = this.f153503f;
            if (gradientDrawable != null) {
                View view2 = this.f153501d;
                if (view2 == null) {
                    o.o("mTopLayer");
                    throw null;
                }
                int width = view2.getWidth();
                View view3 = this.f153501d;
                if (view3 == null) {
                    o.o("mTopLayer");
                    throw null;
                }
                gradientDrawable.setBounds(0, 0, width, view3.getHeight());
            }
            GradientDrawable gradientDrawable2 = this.f153503f;
            if (gradientDrawable2 != null) {
                gradientDrawable2.draw(canvas);
            }
        }
        View view4 = this.f153502e;
        if (view4 == null) {
            o.o("mBottomLayer");
            throw null;
        }
        if (view4.getHeight() > 0) {
            int height = getHeight();
            View view5 = this.f153502e;
            if (view5 == null) {
                o.o("mBottomLayer");
                throw null;
            }
            int height2 = height - view5.getHeight();
            GradientDrawable gradientDrawable3 = this.f153504g;
            if (gradientDrawable3 != null) {
                View view6 = this.f153502e;
                if (view6 == null) {
                    o.o("mBottomLayer");
                    throw null;
                }
                gradientDrawable3.setBounds(0, height2, view6.getWidth(), getHeight());
            }
            GradientDrawable gradientDrawable4 = this.f153504g;
            if (gradientDrawable4 != null) {
                gradientDrawable4.draw(canvas);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.ad.widget.FullCardContentBackgroundView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullCardContentBackgroundView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.d(context);
    }
}
