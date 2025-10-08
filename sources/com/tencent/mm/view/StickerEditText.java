package com.tencent.mm.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.r5;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/view/StickerEditText;", "Lcom/tencent/mm/view/PhotoEditText;", "", "maxLength", "Loh5/f0;", "setupInputFilter", "color", "setTextBackground", "", "getRoundRectRadius", "alpha", "setBgColorAlpha", "limit", "setLineBreakCountLimit", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-photoedit-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class StickerEditText extends PhotoEditText {

    /* renamed from: i */
    public int f200154i;

    /* renamed from: m */
    public final Path f200155m;

    /* renamed from: n */
    public final Paint f200156n;

    /* renamed from: o */
    public final RectF f200157o;

    /* renamed from: p */
    public TextWatcher f200158p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f200154i = -1;
        this.f200155m = new Path();
        Paint paint = new Paint();
        this.f200156n = paint;
        this.f200157o = new RectF();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
    }

    private final void setupInputFilter(int i16) {
        if (i16 > 0) {
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i16)});
        }
    }

    @Override // com.tencent.mm.view.PhotoEditText
    public void b(Canvas canvas) {
        o.g(canvas, "canvas");
        float roundRectRadius = getRoundRectRadius();
        Paint paint = this.f200156n;
        paint.setColor(this.f200057f);
        float f16 = 2 * roundRectRadius;
        Path path = this.f200155m;
        path.reset();
        if (getLineCount() == 0) {
            return;
        }
        float lineBottom = getLayout().getLineBottom(getLineCount() - 1) + getPaddingTop() + getPaddingBottom();
        int lineCount = getLineCount();
        RectF rectF = this.f200157o;
        if (lineCount == 1) {
            rectF.set(0.0f, 0.0f, getLayout().getLineWidth(0) + getPaddingLeft() + getPaddingRight(), lineBottom);
            path.addRoundRect(rectF, roundRectRadius, roundRectRadius, Path.Direction.CW);
        } else {
            float measuredWidth = getMeasuredWidth();
            float lineWidth = getLayout().getLineWidth(getLineCount() - 1);
            float f17 = measuredWidth - f16;
            if (lineWidth >= (f17 - getPaddingLeft()) - getPaddingRight()) {
                rectF.set(0.0f, 0.0f, measuredWidth, lineBottom);
                path.addRoundRect(rectF, roundRectRadius, roundRectRadius, Path.Direction.CW);
            } else {
                float lineTop = getLayout().getLineTop(getLineCount() - 1) + getPaddingTop() + getPaddingBottom();
                float paddingRight = lineWidth + getPaddingRight() + getPaddingLeft();
                path.moveTo(0.0f, roundRectRadius);
                rectF.set(0.0f, 0.0f, f16, f16);
                path.arcTo(rectF, 180.0f, 90.0f);
                path.lineTo(f17, 0.0f);
                rectF.set(f17, 0.0f, measuredWidth, f16);
                path.arcTo(rectF, 270.0f, 90.0f);
                path.lineTo(measuredWidth, lineTop - roundRectRadius);
                rectF.set(f17, lineTop - f16, measuredWidth, lineTop);
                path.arcTo(rectF, 0.0f, 90.0f);
                path.lineTo(paddingRight + roundRectRadius, lineTop);
                rectF.set(paddingRight, lineTop, paddingRight + f16, lineTop + f16);
                path.arcTo(rectF, 270.0f, -90.0f);
                path.lineTo(paddingRight, lineBottom - roundRectRadius);
                float f18 = lineBottom - f16;
                rectF.set(paddingRight - f16, f18, paddingRight, lineBottom);
                path.arcTo(rectF, 0.0f, 90.0f);
                path.lineTo(roundRectRadius, lineBottom);
                rectF.set(0.0f, f18, f16, lineBottom);
                path.arcTo(rectF, 90.0f, 90.0f);
                path.lineTo(0.0f, roundRectRadius);
            }
        }
        path.close();
        canvas.drawPath(path, paint);
    }

    public final void d(int i16) {
        setupInputFilter(i16);
    }

    public final float getRoundRectRadius() {
        return is4.a.b(getContext(), 8);
    }

    public final void setBgColorAlpha(int i16) {
        this.f200154i = i16;
    }

    public final void setLineBreakCountLimit(int i16) {
        TextWatcher textWatcher = this.f200158p;
        if (textWatcher != null) {
            removeTextChangedListener(textWatcher);
            this.f200158p = null;
        }
        if (i16 > 0) {
            r5 r5Var = new r5(this, i16);
            this.f200158p = r5Var;
            addTextChangedListener(r5Var);
        }
    }

    @Override // com.tencent.mm.view.PhotoEditText
    public void setTextBackground(int i16) {
        int i17 = this.f200154i;
        if (i17 != -1) {
            i16 &= i17;
        }
        super.setTextBackground(i16);
    }
}
