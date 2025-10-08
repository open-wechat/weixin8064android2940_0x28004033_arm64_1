package com.tencent.mm.ui.base;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import is4.a;

/* loaded from: classes3.dex */
public class MMAutoSizeTextView extends TextView {

    /* renamed from: d, reason: collision with root package name */
    public float f185709d;

    /* renamed from: e, reason: collision with root package name */
    public float f185710e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f185711f;

    /* renamed from: g, reason: collision with root package name */
    public float f185712g;

    public MMAutoSizeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        b();
    }

    public final void a(String str, int i16) {
        m2.j("MicroMsg.MMAutoSizeTextView", "autoAdjustTextSize[text=%s, viewWidth=%d]", str, Integer.valueOf(i16));
        if (i16 <= 0) {
            return;
        }
        int paddingLeft = (i16 - getPaddingLeft()) - getPaddingRight();
        float textSize = getTextSize();
        this.f185712g = textSize;
        if (textSize <= this.f185709d) {
            this.f185712g = this.f185710e;
        }
        float f16 = this.f185712g;
        this.f185711f.setTextSize(f16);
        while (true) {
            if (f16 <= this.f185709d || this.f185711f.measureText(str) <= paddingLeft) {
                break;
            }
            f16 -= 1.0f;
            float f17 = this.f185709d;
            if (f16 <= f17) {
                f16 = f17;
                break;
            }
            this.f185711f.setTextSize(f16);
        }
        m2.j("MicroMsg.MMAutoSizeTextView", "try size[%f], maxSize[%f], measureTextSize[%f], availableWidth[%d]", Float.valueOf(f16), Float.valueOf(this.f185712g), Float.valueOf(this.f185711f.measureText(str)), Integer.valueOf(paddingLeft));
        setTextSize(0, f16);
    }

    public final void b() {
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        this.f185709d = a.b(getContext(), 8);
        this.f185710e = a.b(getContext(), 22);
        Paint paint = new Paint();
        this.f185711f = paint;
        paint.set(getPaint());
        float textSize = getTextSize();
        this.f185712g = textSize;
        if (textSize <= this.f185709d) {
            this.f185712g = this.f185710e;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int getBaseline() {
        try {
            return super.getBaseline();
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMAutoSizeTextView", th6, "", new Object[0]);
            return -1;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMAutoSizeTextView", th6, "", new Object[0]);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        try {
            super.onMeasure(i16, i17);
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMAutoSizeTextView", th6, "", new Object[0]);
        }
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        try {
            return super.onPreDraw();
        } catch (Throwable unused) {
            return true;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        m2.s("MicroMsg.MMAutoSizeTextView", "on size changed", null);
        if (i16 != i18) {
            a(getText().toString(), i16);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        m2.s("MicroMsg.MMAutoSizeTextView", "on text changed", null);
        super.onTextChanged(charSequence, i16, i17, i18);
        a(charSequence.toString(), getWidth());
    }

    public MMAutoSizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }
}
