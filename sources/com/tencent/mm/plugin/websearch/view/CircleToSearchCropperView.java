package com.tencent.mm.plugin.websearch.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s65.x;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bB\u001d\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\n\u0010\fJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/websearch/view/CircleToSearchCropperView;", "Landroid/view/View;", "Landroid/graphics/RectF;", "getRect", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class CircleToSearchCropperView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f171676d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f171677e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f171678f;

    /* renamed from: g, reason: collision with root package name */
    public RectF f171679g;

    public CircleToSearchCropperView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        Paint paint = new Paint(1);
        paint.setColor(a.d(getContext(), R.color.UN_BW_0_Alpha_0_5));
        this.f171676d = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f171677e = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(a.d(getContext(), R.color.f35393an));
        paint3.setStrokeWidth(x.a(getContext(), 2.0f));
        paint3.setStyle(Paint.Style.STROKE);
        this.f171678f = paint3;
        setLayerType(1, null);
    }

    /* renamed from: getRect, reason: from getter */
    public final RectF getF171679g() {
        return this.f171679g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float fA = x.a(getContext(), 8.0f);
        RectF rectF = this.f171679g;
        if (rectF != null) {
            canvas.drawRect(0.0f, 0.0f, width, height, this.f171676d);
            canvas.drawRoundRect(rectF, fA, fA, this.f171677e);
            canvas.drawRoundRect(rectF, fA, fA, this.f171678f);
        }
    }

    public CircleToSearchCropperView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        paint.setColor(a.d(getContext(), R.color.UN_BW_0_Alpha_0_5));
        this.f171676d = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f171677e = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(a.d(getContext(), R.color.f35393an));
        paint3.setStrokeWidth(x.a(getContext(), 2.0f));
        paint3.setStyle(Paint.Style.STROKE);
        this.f171678f = paint3;
        setLayerType(1, null);
    }
}
