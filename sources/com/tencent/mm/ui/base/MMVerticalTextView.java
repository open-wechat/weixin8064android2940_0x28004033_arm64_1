package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.accessibility.core.provider.TypeModifier;
import hh0.a;

/* loaded from: classes10.dex */
public class MMVerticalTextView extends View {

    /* renamed from: d, reason: collision with root package name */
    public TextPaint f186004d;

    /* renamed from: e, reason: collision with root package name */
    public String f186005e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f186006f;

    /* renamed from: g, reason: collision with root package name */
    public final int f186007g;

    /* renamed from: h, reason: collision with root package name */
    public int f186008h;

    public MMVerticalTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186006f = new Rect();
        this.f186008h = 0;
        TextPaint textPaint = new TextPaint();
        this.f186004d = textPaint;
        textPaint.setAntiAlias(true);
        this.f186004d.setTextSize(15.0f);
        this.f186004d.setColor(-16777216);
        this.f186004d.setTextAlign(Paint.Align.CENTER);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.M);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId != 0) {
            this.f186005e = context.getString(resourceId);
        }
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 15);
        if (dimensionPixelOffset > 0) {
            this.f186004d.setTextSize(dimensionPixelOffset);
        }
        this.f186004d.setColor(typedArrayObtainStyledAttributes.getColor(3, -16777216));
        this.f186007g = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f186004d.setFakeBoldText(typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
        requestLayout();
        invalidate();
    }

    public float getTextSize() {
        return this.f186004d.getTextSize();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        Path path = new Path();
        int i16 = this.f186007g;
        Rect rect = this.f186006f;
        int i17 = 0;
        if (i16 == 0) {
            int width = (getWidth() - rect.height()) / 2;
            float f16 = 0;
            path.moveTo(f16, f16);
            path.lineTo(f16, height);
            i17 = width;
        } else {
            float width2 = (getWidth() >> 1) + (rect.height() >> 1);
            path.moveTo(width2, height);
            path.lineTo(width2, 0);
        }
        canvas.drawTextOnPath(this.f186005e, path, 0.0f, -i17, this.f186004d);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        int i16 = this.f186008h;
        if (i16 == 0) {
            accessibilityNodeInfo.setClassName(TypeModifier.TEXTVIEW_CLASS);
        } else if (i16 == 1) {
            accessibilityNodeInfo.setClassName(TypeModifier.BUTTON_CLASS);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        TextPaint textPaint = this.f186004d;
        String str = this.f186005e;
        textPaint.getTextBounds(str, 0, str.length(), this.f186006f);
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        if (mode != 1073741824) {
            int i18 = (int) (this.f186004d.getFontMetrics().bottom - this.f186004d.getFontMetrics().top);
            size = mode == Integer.MIN_VALUE ? Math.min(i18, size) : i18;
        }
        int mode2 = View.MeasureSpec.getMode(i17);
        int size2 = View.MeasureSpec.getSize(i17);
        if (mode2 != 1073741824) {
            int iCeil = (int) Math.ceil(this.f186004d.measureText(this.f186005e));
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(iCeil, size2) : iCeil;
        }
        setMeasuredDimension(size, size2);
    }

    public void setAccessibilityViewType(int i16) {
        this.f186008h = i16;
    }

    public void setMediumBold(boolean z16) {
        this.f186004d.setFakeBoldText(z16);
    }

    public void setText(String str) {
        this.f186005e = str;
        requestLayout();
        invalidate();
    }

    public void setTextColor(int i16) {
        this.f186004d.setColor(i16);
        invalidate();
    }

    public void setTextSize(int i16) {
        this.f186004d.setTextSize(i16);
        requestLayout();
        invalidate();
    }

    public void setTextSize(float f16) {
        this.f186004d.setTextSize(f16);
        requestLayout();
        invalidate();
    }
}
