package com.tencent.mm.plugin.emoji.editor.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import j61.q0;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import s65.x;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/emoji/editor/widgets/CircularProgressBar;", "Landroid/view/View;", "", "progress", "Loh5/f0;", "setProgress", "max", "setMax", "", "color", "setProgressColor", q0.NAME, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CircularProgressBar extends View {

    /* renamed from: d, reason: collision with root package name */
    public final int f92069d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f92070e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f92071f;

    /* renamed from: g, reason: collision with root package name */
    public float f92072g;

    /* renamed from: h, reason: collision with root package name */
    public float f92073h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float fMin = Math.min(width, height) - (this.f92069d / 2.0f);
        float f16 = (this.f92072g * 360.0f) / this.f92073h;
        canvas.drawCircle(width, height, fMin, this.f92071f);
        canvas.drawArc(width - fMin, height - fMin, width + fMin, height + fMin, -90.0f, f16, false, this.f92070e);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        int iMin = Math.min(View.resolveSize(getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight(), i16), View.resolveSize(getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom(), i17));
        setMeasuredDimension(iMin, iMin);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i16) {
        this.f92071f.setColor(i16);
        invalidate();
    }

    public final void setMax(float f16) {
        this.f92073h = f16;
        invalidate();
    }

    public final void setProgress(float f16) {
        this.f92072g = f16;
        invalidate();
    }

    public final void setProgressColor(int i16) {
        this.f92070e.setColor(i16);
        invalidate();
    }

    public /* synthetic */ CircularProgressBar(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        int iA = x.a(context, 4.0f);
        this.f92069d = iA;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(iA);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f92070e = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(iA);
        this.f92071f = paint2;
        this.f92073h = 100.0f;
    }
}
