package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u00a2\u0006\u0004\b\"\u0010#B!\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010$\u001a\u00020\u000e\u00a2\u0006\u0004\b\"\u0010%J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/StrokeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/view/ViewGroup$LayoutParams;", "params", "Loh5/f0;", "setLayoutParams", "Landroid/widget/TextView;", "g", "Landroid/widget/TextView;", "getStrokeTextView", "()Landroid/widget/TextView;", "setStrokeTextView", "(Landroid/widget/TextView;)V", "strokeTextView", "", "h", "I", "getStrokeColor", "()I", "setStrokeColor", "(I)V", "strokeColor", "", "i", "F", "getStrokeWidth", "()F", "setStrokeWidth", "(F)V", "strokeWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class StrokeTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public TextView strokeTextView;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int strokeColor;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public float strokeWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrokeTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.strokeTextView = new TextView(context, attrs);
        f(attrs, 0);
    }

    public void a(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        TextView textView = this.strokeTextView;
        if (textView != null) {
            textView.getPaint().setStrokeWidth(this.strokeWidth);
            textView.getPaint().setStyle(Paint.Style.STROKE);
            textView.setTextColor(this.strokeColor);
            textView.setGravity(getGravity());
            textView.setTextSize(0, getTextSize());
            textView.draw(canvas);
        }
    }

    public void f(AttributeSet attrs, int i16) {
        kotlin.jvm.internal.o.g(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, yc0.a.f433696f, i16, 0);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.strokeWidth = typedArrayObtainStyledAttributes.getFloat(1, 4.0f);
        this.strokeColor = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.BW_100_Alpha_0_5));
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final TextView getStrokeTextView() {
        return this.strokeTextView;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        a(canvas);
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        TextView textView = this.strokeTextView;
        if (textView != null) {
            textView.layout(i16, i17, i18, i19);
        }
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        TextView textView = this.strokeTextView;
        if (textView != null) {
            textView.measure(i16, i17);
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        TextView textView = this.strokeTextView;
        if (textView != null) {
            textView.setLayoutParams(layoutParams);
        }
        super.setLayoutParams(layoutParams);
    }

    public final void setStrokeColor(int i16) {
        this.strokeColor = i16;
    }

    public final void setStrokeTextView(TextView textView) {
        this.strokeTextView = textView;
    }

    public final void setStrokeWidth(float f16) {
        this.strokeWidth = f16;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        TextView textView = this.strokeTextView;
        if (textView != null) {
            textView.setText(charSequence);
        }
        super.setText(charSequence, bufferType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrokeTextView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.strokeTextView = new TextView(context, attrs, i16);
        f(attrs, i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrokeTextView(Context context) {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.strokeTextView = new TextView(context);
    }
}
