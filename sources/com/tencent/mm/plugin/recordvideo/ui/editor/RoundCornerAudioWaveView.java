package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.ui.lk;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B!\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/RoundCornerAudioWaveView;", "Landroid/view/View;", "", "color", "Loh5/f0;", "setColor", "", "isShow", "setShow", "count", "setWaveCount", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RoundCornerAudioWaveView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final float f146830d;

    /* renamed from: e, reason: collision with root package name */
    public final int f146831e;

    /* renamed from: f, reason: collision with root package name */
    public final float f146832f;

    /* renamed from: g, reason: collision with root package name */
    public final int f146833g;

    /* renamed from: h, reason: collision with root package name */
    public final float f146834h;

    /* renamed from: i, reason: collision with root package name */
    public float f146835i;

    /* renamed from: m, reason: collision with root package name */
    public Paint f146836m;

    /* renamed from: n, reason: collision with root package name */
    public int f146837n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f146838o;

    /* renamed from: p, reason: collision with root package name */
    public RectF[] f146839p;

    /* renamed from: q, reason: collision with root package name */
    public float[] f146840q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerAudioWaveView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        int iA = lk.a(getContext(), 1);
        float f16 = iA;
        float f17 = 1.5f * f16;
        this.f146830d = f17;
        this.f146831e = iA;
        this.f146832f = 2.0f * f16;
        this.f146833g = iA;
        this.f146834h = f17;
        this.f146835i = f16 * 9.0f;
        int i16 = this.f146837n;
        RectF[] rectFArr = new RectF[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            rectFArr[i17] = new RectF();
        }
        this.f146839p = rectFArr;
        this.f146840q = new float[this.f146837n];
        a();
    }

    public final void a() {
        setWaveCount(20);
        Paint paint = new Paint();
        this.f146836m = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f146836m;
        o.d(paint2);
        paint2.setColor(-3355444);
        Paint paint3 = this.f146836m;
        o.d(paint3);
        paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        RectF[] rectFArr = this.f146839p;
        int length = rectFArr.length;
        float f16 = 0.0f;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            RectF rectF = rectFArr[i16];
            int i18 = i17 + 1;
            float fHeight = rectF.height();
            int i19 = this.f146831e;
            if (fHeight <= i19) {
                this.f146840q[i17] = (float) (this.f146835i * Math.random());
            } else {
                float[] fArr = this.f146840q;
                if (fHeight >= fArr[i17]) {
                    fArr[i17] = i19;
                }
            }
            float fMin = fHeight <= this.f146840q[i17] ? Math.min(fHeight + this.f146832f, this.f146835i) : Math.max(fHeight - this.f146833g, i19);
            float f17 = this.f146834h;
            float f18 = this.f146835i;
            float f19 = 2;
            float f26 = fMin / f19;
            float f27 = f16 + f17;
            float f28 = this.f146830d;
            rectF.set(f16 + f17, (f18 / f19) - f26, f27 + f28, (f18 / f19) + f26);
            f16 = rectF.right;
            Paint paint = this.f146836m;
            o.d(paint);
            canvas.drawRoundRect(rectF, f28 / f19, f28 / f19, paint);
            i16++;
            i17 = i18;
        }
        if (this.f146838o) {
            postInvalidateDelayed(33L);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f146835i = i17;
    }

    public final void setColor(int i16) {
        Paint paint = this.f146836m;
        o.d(paint);
        paint.setColor(i16);
    }

    public final void setShow(boolean z16) {
        this.f146838o = z16;
    }

    public final void setWaveCount(int i16) {
        this.f146837n = i16;
        RectF[] rectFArr = new RectF[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            rectFArr[i17] = new RectF();
        }
        this.f146839p = rectFArr;
        this.f146840q = new float[this.f146837n];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerAudioWaveView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        int iA = lk.a(getContext(), 1);
        float f16 = iA;
        float f17 = 1.5f * f16;
        this.f146830d = f17;
        this.f146831e = iA;
        this.f146832f = 2.0f * f16;
        this.f146833g = iA;
        this.f146834h = f17;
        this.f146835i = f16 * 9.0f;
        int i17 = this.f146837n;
        RectF[] rectFArr = new RectF[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            rectFArr[i18] = new RectF();
        }
        this.f146839p = rectFArr;
        this.f146840q = new float[this.f146837n];
        a();
    }
}
