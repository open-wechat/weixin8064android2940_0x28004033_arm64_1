package ua2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public abstract class a extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f371643d;

    /* renamed from: e, reason: collision with root package name */
    public float f371644e;

    /* renamed from: f, reason: collision with root package name */
    public float f371645f;

    /* renamed from: g, reason: collision with root package name */
    public float f371646g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, d data) {
        super(context);
        o.g(context, "context");
        o.g(data, "data");
        Paint paint = new Paint();
        this.f371643d = paint;
        b(data);
        paint.setAntiAlias(true);
        setVisibility(8);
    }

    public abstract void a(Canvas canvas);

    public final void b(d data) {
        o.g(data, "data");
        int i16 = data.f371648b;
        Paint paint = this.f371643d;
        paint.setColor(i16);
        paint.setStyle(data.f371651e);
        paint.setStrokeWidth(data.f371647a);
        this.f371646g = data.f371649c;
        paint.setAlpha(data.f371650d);
        if (this.f371644e == 0.0f) {
            return;
        }
        if (this.f371645f == 0.0f) {
            return;
        }
        invalidate();
    }

    public final float getCircleRadius() {
        return this.f371646g;
    }

    public final Paint getPaint() {
        return this.f371643d;
    }

    public final float getViewHeight() {
        return this.f371645f;
    }

    public final float getViewWidth() {
        return this.f371644e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        float f16 = size;
        this.f371644e = f16;
        float f17 = size2;
        this.f371645f = f17;
        setMeasuredDimension((int) f16, (int) f17);
    }

    public final void setCircleRadius(float f16) {
        this.f371646g = f16;
    }

    public final void setViewHeight(float f16) {
        this.f371645f = f16;
    }

    public final void setViewWidth(float f16) {
        this.f371644e = f16;
    }
}
