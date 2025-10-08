package com.tencent.mm.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\"\u0010\u0015\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/view/RingProgressView;", "Landroid/view/View;", "", "strokeWidth", "Loh5/f0;", "setStrokeWidth", "", "g", "I", "getProgress", "()I", "setProgress", "(I)V", "progress", "h", "getBackColor", "setBackColor", "backColor", "i", "getForeColor", "setForeColor", "foreColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RingProgressView extends View {

    /* renamed from: d, reason: collision with root package name */
    public Paint f200126d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f200127e;

    /* renamed from: f, reason: collision with root package name */
    public float f200128f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int progress;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int backColor;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int foreColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RingProgressView(Context context, AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        float dimension = getResources().getDimension(R.dimen.f36459bj);
        this.f200128f = dimension;
        this.backColor = getResources().getColor(R.color.BW_0_Alpha_0_1);
        this.foreColor = getResources().getColor(R.color.f35358z);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f200128f);
        paint.setAntiAlias(true);
        paint.setColor(this.backColor);
        paint.setStrokeCap(Paint.Cap.BUTT);
        this.f200126d = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.f200128f);
        paint2.setAntiAlias(true);
        paint2.setColor(this.foreColor);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.f200127e = paint2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, hh0.a.E);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.backColor = typedArrayObtainStyledAttributes.getColor(0, getResources().getColor(R.color.BW_0_Alpha_0_1));
            this.foreColor = typedArrayObtainStyledAttributes.getColor(2, getResources().getColor(R.color.f35358z));
            this.f200128f = typedArrayObtainStyledAttributes.getDimension(1, dimension);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.draw(canvas);
        int width = getWidth() / 2;
        float f16 = width;
        int i16 = (int) (f16 - (this.f200128f / 2));
        Paint paint = this.f200126d;
        if (paint == null) {
            o.o("backPaint");
            throw null;
        }
        paint.setColor(this.backColor);
        Paint paint2 = this.f200126d;
        if (paint2 == null) {
            o.o("backPaint");
            throw null;
        }
        paint2.setStrokeWidth(this.f200128f);
        float f17 = i16;
        Paint paint3 = this.f200126d;
        if (paint3 == null) {
            o.o("backPaint");
            throw null;
        }
        canvas.drawCircle(f16, f16, f17, paint3);
        Paint paint4 = this.f200127e;
        if (paint4 == null) {
            o.o("forePaint");
            throw null;
        }
        paint4.setColor(this.foreColor);
        Paint paint5 = this.f200127e;
        if (paint5 == null) {
            o.o("forePaint");
            throw null;
        }
        paint5.setStrokeWidth(this.f200128f);
        float f18 = width - i16;
        float f19 = width + i16;
        RectF rectF = new RectF(f18, f18, f19, f19);
        float f26 = (this.progress * v2helper.VOIP_ENC_HEIGHT_LV1) / 100.0f;
        Paint paint6 = this.f200127e;
        if (paint6 != null) {
            canvas.drawArc(rectF, -90.0f, f26, false, paint6);
        } else {
            o.o("forePaint");
            throw null;
        }
    }

    public final int getBackColor() {
        return this.backColor;
    }

    public final int getForeColor() {
        return this.foreColor;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final void setBackColor(int i16) {
        this.backColor = i16;
    }

    public final void setForeColor(int i16) {
        this.foreColor = i16;
    }

    public final void setProgress(int i16) {
        this.progress = i16;
    }

    public final void setStrokeWidth(float f16) {
        if (f16 < 0.0f) {
            return;
        }
        this.f200128f = f16;
    }
}
