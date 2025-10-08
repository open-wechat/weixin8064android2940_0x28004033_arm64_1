package com.tencent.mm.plugin.card.ui.v2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.TextView;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB!\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u00a2\u0006\u0004\b\r\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/card/ui/v2/CardLabelTextView;", "Landroid/widget/TextView;", "", "color", "Loh5/f0;", "setFillColor", "", "radius", "setRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-card_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class CardLabelTextView extends TextView {

    /* renamed from: d, reason: collision with root package name */
    public float f89831d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f89832e;

    /* renamed from: f, reason: collision with root package name */
    public int f89833f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardLabelTextView(Context context) {
        super(context);
        o.g(context, "context");
        this.f89831d = a.b(getContext(), 1);
        this.f89832e = new Paint();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        RectF rectF = new RectF();
        rectF.left = 0.0f;
        rectF.right = getWidth();
        rectF.top = 0.0f;
        rectF.bottom = getHeight();
        Paint paint = this.f89832e;
        paint.setAntiAlias(true);
        paint.setColor(this.f89833f);
        paint.setStyle(Paint.Style.FILL);
        float f16 = this.f89831d;
        canvas.drawRoundRect(rectF, f16, f16, paint);
        super.onDraw(canvas);
    }

    public final void setFillColor(int i16) {
        this.f89833f = i16;
    }

    public final void setRadius(float f16) {
        this.f89831d = f16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardLabelTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f89831d = a.b(getContext(), 1);
        this.f89832e = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardLabelTextView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f89831d = a.b(getContext(), 1);
        this.f89832e = new Paint();
    }
}
