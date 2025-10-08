package com.tencent.mm.plugin.sns.ad.widget.animlabel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB%\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u00a2\u0006\u0004\b\f\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/widget/animlabel/LabelBackgroundView;", "Landroid/widget/FrameLayout;", "", "outContentW", "Loh5/f0;", "setContentWidth", "leftEdge", "setMidDrawLeftEdge", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class LabelBackgroundView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f153736d;

    /* renamed from: e, reason: collision with root package name */
    public int f153737e;

    /* renamed from: f, reason: collision with root package name */
    public GradientDrawable f153738f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f153739g;

    /* renamed from: h, reason: collision with root package name */
    public GradientDrawable f153740h;

    /* renamed from: i, reason: collision with root package name */
    public int f153741i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f153742m;

    /* renamed from: n, reason: collision with root package name */
    public int f153743n;

    public LabelBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        o.g(canvas, "canvas");
        super.dispatchDraw(canvas);
        SnsMethodCalculate.markStartTimeMs("refreshDraw", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        if (this.f153742m) {
            SnsMethodCalculate.markEndTimeMs("refreshDraw", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        } else {
            Drawable drawable = this.f153739g;
            if (drawable == null) {
                o.o("mMidDrawable");
                throw null;
            }
            int i16 = this.f153741i;
            drawable.setBounds(i16, 0, getMeasuredWidth() + i16, getMeasuredHeight());
            GradientDrawable gradientDrawable = this.f153738f;
            if (gradientDrawable == null) {
                o.o("mLeftDrawable");
                throw null;
            }
            int i17 = this.f153741i;
            gradientDrawable.setBounds(i17 - this.f153737e, 0, i17, getMeasuredHeight());
            GradientDrawable gradientDrawable2 = this.f153740h;
            if (gradientDrawable2 == null) {
                o.o("mRightDrawable");
                throw null;
            }
            gradientDrawable2.setBounds(this.f153741i + getMeasuredWidth(), 0, this.f153741i + getMeasuredWidth() + this.f153737e, getMeasuredHeight());
            GradientDrawable gradientDrawable3 = this.f153738f;
            if (gradientDrawable3 == null) {
                o.o("mLeftDrawable");
                throw null;
            }
            gradientDrawable3.draw(canvas);
            Drawable drawable2 = this.f153739g;
            if (drawable2 == null) {
                o.o("mMidDrawable");
                throw null;
            }
            drawable2.draw(canvas);
            GradientDrawable gradientDrawable4 = this.f153740h;
            if (gradientDrawable4 == null) {
                o.o("mRightDrawable");
                throw null;
            }
            gradientDrawable4.draw(canvas);
            SnsMethodCalculate.markEndTimeMs("refreshDraw", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        }
        SnsMethodCalculate.markEndTimeMs("dispatchDraw", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
    }

    public final void setContentWidth(int i16) {
        SnsMethodCalculate.markStartTimeMs("setContentWidth", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        this.f153743n = i16;
        SnsMethodCalculate.markEndTimeMs("setContentWidth", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
    }

    public final void setMidDrawLeftEdge(int i16) {
        SnsMethodCalculate.markStartTimeMs("setMidDrawLeftEdge", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        if (!this.f153742m) {
            this.f153741i = i16;
            invalidate();
        }
        SnsMethodCalculate.markEndTimeMs("setMidDrawLeftEdge", "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelBackgroundView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.d(context);
        this.f153736d = "LabelBackgroundView";
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
        this.f153737e = a.b(getContext(), 80);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setColors(new int[]{Color.parseColor("#00000000"), Color.parseColor("#7f000000")});
        this.f153738f = gradientDrawable;
        this.f153739g = new ColorDrawable(Color.parseColor("#7f000000"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setGradientType(0);
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable2.setColors(new int[]{Color.parseColor("#7f000000"), Color.parseColor("#00000000")});
        this.f153740h = gradientDrawable2;
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.animlabel.LabelBackgroundView");
    }
}
