package com.tencent.mm.plugin.finder.live.cheer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/cheer/CheerCountDownView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "a", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "i", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class CheerCountDownView extends View {

    /* renamed from: d, reason: collision with root package name */
    public Paint f105680d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f105681e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f105682f;

    /* renamed from: g, reason: collision with root package name */
    public final x0 f105683g;

    /* renamed from: h, reason: collision with root package name */
    public q2 f105684h;

    /* renamed from: i, reason: collision with root package name */
    public final float f105685i;

    /* renamed from: m, reason: collision with root package name */
    public float f105686m;

    /* renamed from: n, reason: collision with root package name */
    public float f105687n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheerCountDownView(Context context, AttributeSet a16) {
        super(context, a16);
        o.g(context, "context");
        o.g(a16, "a");
        this.f105682f = new int[]{Color.parseColor("#1391BC"), Color.parseColor("#B4CB47")};
        this.f105683g = y0.b();
        this.f105685i = -90.0f;
        this.f105686m = 360.0f;
        this.f105687n = a.b(getContext(), 4);
        a();
    }

    public final void a() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f105687n);
        paint.setAntiAlias(true);
        this.f105681e = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.f105687n);
        paint2.setAntiAlias(true);
        paint2.setColor(Color.parseColor("#80FFFFFF"));
        this.f105680d = paint2;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f16 = 2;
        float f17 = width - (this.f105687n / f16);
        Paint paint = this.f105680d;
        if (paint == null) {
            o.o("srcPaint");
            throw null;
        }
        canvas.drawCircle(width, height, f17, paint);
        float f18 = this.f105687n;
        RectF rectF = new RectF(f18 / f16, f18 / f16, getWidth() - (this.f105687n / f16), getHeight() - (this.f105687n / f16));
        float f19 = this.f105685i;
        float f26 = this.f105686m;
        Paint paint2 = this.f105681e;
        if (paint2 != null) {
            canvas.drawArc(rectF, f19, f26, false, paint2);
        } else {
            o.o("shaderPaint");
            throw null;
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        Paint paint = this.f105681e;
        if (paint == null) {
            o.o("shaderPaint");
            throw null;
        }
        SweepGradient sweepGradient = new SweepGradient(width, height, this.f105682f, (float[]) null);
        Matrix matrix = new Matrix();
        matrix.setRotate(-90.0f, width, height);
        sweepGradient.setLocalMatrix(matrix);
        paint.setShader(sweepGradient);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheerCountDownView(Context context, AttributeSet a16, int i16) {
        super(context, a16, i16);
        o.g(context, "context");
        o.g(a16, "a");
        this.f105682f = new int[]{Color.parseColor("#1391BC"), Color.parseColor("#B4CB47")};
        this.f105683g = y0.b();
        this.f105685i = -90.0f;
        this.f105686m = 360.0f;
        this.f105687n = a.b(getContext(), 4);
        a();
    }
}
