package com.tencent.mm.plugin.finder.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class a extends ImageSpan {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f123776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Drawable drawable) {
        super(drawable);
        kotlin.jvm.internal.o.g(drawable, "drawable");
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        WeakReference weakReference = this.f123776d;
        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
        if (drawable == null) {
            drawable = getDrawable();
            this.f123776d = new WeakReference(drawable);
        }
        if (drawable == null) {
            super.draw(canvas, charSequence, i16, i17, f16, i18, i19, i26, paint);
            return;
        }
        canvas.save();
        canvas.translate(f16, (i26 + paint.getFontMetricsInt().ascent) - paint.getFontMetricsInt().descent);
        drawable.draw(canvas);
        canvas.restore();
    }
}
