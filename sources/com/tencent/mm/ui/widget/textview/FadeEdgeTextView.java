package com.tencent.mm.ui.widget.textview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.ui.kk;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s55.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/ui/widget/textview/FadeEdgeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "gradientScope", "Loh5/f0;", "setGradientScope", "color", "setTextColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FadeEdgeTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name */
    public int f199117g;

    /* renamed from: h, reason: collision with root package name */
    public Shader f199118h;

    /* renamed from: i, reason: collision with root package name */
    public int f199119i;

    /* renamed from: m, reason: collision with root package name */
    public int f199120m;

    /* renamed from: n, reason: collision with root package name */
    public int f199121n;

    /* renamed from: o, reason: collision with root package name */
    public int f199122o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FadeEdgeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final void a() {
        int currentTextColor = getCurrentTextColor();
        if (getPaint().measureText(getText().toString()) > getMeasuredWidth()) {
            currentTextColor = 0;
        }
        int i16 = currentTextColor;
        if (getMeasuredWidth() > this.f199117g) {
            this.f199118h = new LinearGradient(getMeasuredWidth() - this.f199117g, 0.0f, getMeasuredWidth(), 0.0f, getCurrentTextColor(), i16, Shader.TileMode.CLAMP);
        } else {
            this.f199118h = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, getCurrentTextColor(), i16, Shader.TileMode.CLAMP);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        if (getWidth() <= 0 || getHeight() <= 0) {
            super.onDraw(canvas);
            return;
        }
        getPaint().setShader(this.f199118h);
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        canvas.drawText(getText().toString(), 0.0f, (getMeasuredHeight() / 2) + ((-(fontMetrics.descent + fontMetrics.ascent)) / 2), getPaint());
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        a();
    }

    public final void setGradientScope(int i16) {
        this.f199117g = i16;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        this.f199121n = i17;
        this.f199122o = i19;
        super.setPadding(i16, i17 - this.f199119i, i18, i19 - this.f199120m);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i16) {
        super.setTextColor(i16);
        a();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i16, float f16) {
        super.setTextSize(i16, f16);
        Paint.FontMetricsInt fontMetricsInt = getPaint().getFontMetricsInt();
        int iAbs = Math.abs(fontMetricsInt.top);
        int iAbs2 = Math.abs(fontMetricsInt.ascent);
        int iAbs3 = Math.abs(fontMetricsInt.bottom);
        int iAbs4 = Math.abs(fontMetricsInt.descent);
        if (iAbs > iAbs2) {
            this.f199119i = (iAbs - iAbs2) / 2;
        }
        if (iAbs3 > iAbs4) {
            this.f199120m = iAbs3 - iAbs4;
        }
        kk.a("FadeEdgeTextView", "fixTopPadding:" + this.f199119i + " fixBottomPadding:" + this.f199120m + " font:" + fontMetricsInt, new Object[0]);
        super.setPadding(getPaddingLeft(), this.f199121n - this.f199119i, getPaddingRight(), this.f199122o - this.f199120m);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FadeEdgeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352106h);
            o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f199117g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        setSingleLine();
    }
}
