package com.tencent.mm.plugin.exdevice.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/exdevice/ui/ColorfulCircleProgress;", "Landroid/view/View;", "", "d", "I", "getAnimateDuration", "()I", "setAnimateDuration", "(I)V", "animateDuration", "e", "getOutDestDegree", "setOutDestDegree", "outDestDegree", "f", "getMidDestDegree", "setMidDestDegree", "midDestDegree", "g", "getInnerDestDegree", "setInnerDestDegree", "innerDestDegree", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ColorfulCircleProgress extends View {
    public final Paint A;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int animateDuration;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int outDestDegree;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int midDestDegree;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int innerDestDegree;

    /* renamed from: h, reason: collision with root package name */
    public final int f93603h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f93604i;

    /* renamed from: m, reason: collision with root package name */
    public final int f93605m;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f93606n;

    /* renamed from: o, reason: collision with root package name */
    public final int f93607o;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f93608p;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f93609q;

    /* renamed from: r, reason: collision with root package name */
    public final RectF f93610r;

    /* renamed from: s, reason: collision with root package name */
    public float f93611s;

    /* renamed from: t, reason: collision with root package name */
    public final Paint f93612t;

    /* renamed from: u, reason: collision with root package name */
    public float f93613u;

    /* renamed from: v, reason: collision with root package name */
    public final Matrix f93614v;

    /* renamed from: w, reason: collision with root package name */
    public float f93615w;

    /* renamed from: x, reason: collision with root package name */
    public final Paint f93616x;

    /* renamed from: y, reason: collision with root package name */
    public final Paint f93617y;

    /* renamed from: z, reason: collision with root package name */
    public final Paint f93618z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorfulCircleProgress(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.animateDuration = 500;
        this.f93610r = new RectF();
        this.f93614v = new Matrix();
        Paint paint = new Paint();
        this.f93616x = paint;
        this.f93617y = new Paint();
        Paint paint2 = new Paint();
        this.f93618z = paint2;
        Paint paint3 = new Paint();
        this.A = paint3;
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, pc0.a.f326512a);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.getBoolean(0, false);
        int color = typedArrayObtainStyledAttributes.getColor(8, getResources().getColor(R.color.a0p));
        int color2 = typedArrayObtainStyledAttributes.getColor(7, getResources().getColor(R.color.a0q));
        this.f93603h = typedArrayObtainStyledAttributes.getColor(9, getResources().getColor(R.color.a0r));
        this.f93604i = new int[]{color, color2};
        int color3 = typedArrayObtainStyledAttributes.getColor(5, getResources().getColor(R.color.f36242ye));
        int color4 = typedArrayObtainStyledAttributes.getColor(4, getResources().getColor(R.color.f36241yd));
        this.f93605m = typedArrayObtainStyledAttributes.getColor(6, getResources().getColor(R.color.f36243yf));
        this.f93606n = new int[]{color3, color4};
        int color5 = typedArrayObtainStyledAttributes.getColor(2, getResources().getColor(R.color.f36104ur));
        int color6 = typedArrayObtainStyledAttributes.getColor(1, getResources().getColor(R.color.f36103uq));
        this.f93607o = typedArrayObtainStyledAttributes.getColor(3, getResources().getColor(R.color.f36105us));
        this.f93608p = new int[]{color5, color6};
        typedArrayObtainStyledAttributes.recycle();
        Paint paint4 = new Paint();
        this.f93612t = paint4;
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint2.setColor(getResources().getColor(R.color.f35555f8));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.OVERLAY));
        paint2.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        paint3.setColor(getResources().getColor(R.color.BW_0_Alpha_0_9));
        this.f93609q = new int[]{getResources().getColor(R.color.f35550f3), getResources().getColor(R.color.f35550f3), getResources().getColor(R.color.f35550f3)};
        kotlin.jvm.internal.o.f(ValueAnimator.ofFloat(0.0f, 1.0f), "ofFloat(...)");
    }

    public static void b(ColorfulCircleProgress colorfulCircleProgress, Canvas canvas, int[] iArr, float f16, float f17, float f18, int i16, Object obj) {
        float f19 = (i16 & 16) != 0 ? -90.0f : f18;
        float f26 = colorfulCircleProgress.f93611s / 2;
        float[] fArr = {0.0f, f17 / 360.0f};
        if (f17 > 360.0f) {
            fArr[1] = 1.0f;
        }
        SweepGradient sweepGradient = new SweepGradient(f26, f26, iArr, fArr);
        Matrix matrix = colorfulCircleProgress.f93614v;
        if (f17 > 360.0f) {
            matrix.setRotate((f17 - v2helper.VOIP_ENC_HEIGHT_LV1) + f19, f26, f26);
        } else {
            matrix.setRotate(f19, f26, f26);
        }
        sweepGradient.setLocalMatrix(matrix);
        Paint paint = colorfulCircleProgress.f93612t;
        paint.setShader(sweepGradient);
        RectF rectF = colorfulCircleProgress.f93610r;
        float f27 = colorfulCircleProgress.f93611s - f16;
        rectF.set(f16, f16, f27, f27);
        if (f17 <= 360.0f) {
            if (canvas != null) {
                canvas.drawArc(rectF, f19, f17, false, paint);
            }
            colorfulCircleProgress.c(canvas, rectF, f26 - f16, 0.0f, iArr[0], false);
        } else if (canvas != null) {
            canvas.drawArc(rectF, f19 + (f17 - v2helper.VOIP_ENC_HEIGHT_LV1), 360.0f, false, paint);
        }
        if (iArr.length == 1) {
            return;
        }
        colorfulCircleProgress.c(canvas, rectF, f26 - f16, f17, iArr[1], false);
    }

    public final void a(Canvas canvas, int i16, float f16, float f17, float f18) {
        RectF rectF = this.f93610r;
        float f19 = this.f93611s;
        rectF.set(f16, f16, f19 - f16, f19 - f16);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i16);
        paint.setStrokeWidth(this.f93615w);
        if (canvas != null) {
            canvas.drawArc(rectF, f18, f17, false, paint);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f16, float f17, int i16, boolean z16) {
        if (z16) {
            double d16 = ((f17 - 90.0f) + 5) * 0.017453292519943295d;
            float f18 = 2;
            double d17 = f16;
            float fWidth = (float) (rectF.left + (rectF.width() / f18) + (Math.cos(d16) * d17));
            float fHeight = (float) (rectF.top + (rectF.height() / 2.0f) + (d17 * Math.sin(d16)));
            RadialGradient radialGradient = new RadialGradient(fWidth, fHeight, this.f93615w / f18, this.f93609q, (float[]) null, Shader.TileMode.CLAMP);
            Paint paint = this.f93617y;
            paint.setShader(radialGradient);
            if (canvas != null) {
                canvas.drawCircle(fWidth, fHeight, this.f93615w / f18, paint);
            }
        }
        double d18 = (f17 - 90.0f) * 0.017453292519943295d;
        Paint paint2 = this.f93616x;
        paint2.setColor(i16);
        if (canvas != null) {
            double d19 = f16;
            canvas.drawCircle((float) (rectF.left + (rectF.width() / r9) + (Math.cos(d18) * d19)), (float) (rectF.top + (rectF.height() / 2.0f) + (d19 * Math.sin(d18))), this.f93615w / 2, paint2);
        }
    }

    public final int getAnimateDuration() {
        return this.animateDuration;
    }

    public final int getInnerDestDegree() {
        return this.innerDestDegree;
    }

    public final int getMidDestDegree() {
        return this.midDestDegree;
    }

    public final int getOutDestDegree() {
        return this.outDestDegree;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        super.onDraw(canvas);
        float f16 = this.f93611s;
        float f17 = 2;
        canvas.drawCircle(f16 / f17, f16 / f17, f16 / f17, this.f93618z);
        if (this.outDestDegree < 360) {
            a(canvas, this.f93603h, this.f93615w / f17, 360.0f, 0.0f);
        }
        b(this, canvas, this.f93604i, this.f93615w / f17, this.outDestDegree, 0.0f, 16, null);
        float f18 = this.f93615w;
        float f19 = (f18 / 2.0f) + f18 + this.f93613u;
        int i16 = this.midDestDegree;
        if (i16 < 360) {
            a(canvas, this.f93605m, f19, i16 + 360.0f, (i16 - 90.0f) + f18);
        }
        b(this, canvas, this.f93606n, f19, this.midDestDegree, 0.0f, 16, null);
        float f26 = this.f93615w;
        float f27 = this.f93613u;
        float f28 = (f17 * f26) + (f26 / 2.0f) + f27 + f27;
        int i17 = this.innerDestDegree;
        if (i17 < 360) {
            a(canvas, this.f93607o, f28, i17 + 360.0f, (i17 - 90.0f) + f26);
        }
        b(this, canvas, this.f93608p, f28, this.innerDestDegree, 0.0f, 16, null);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        if (measuredWidth > measuredHeight) {
            measuredWidth = measuredHeight;
        }
        this.f93611s = measuredWidth;
        float f16 = (float) (measuredWidth * 0.12d);
        this.f93615w = f16;
        this.f93613u = measuredWidth * 0.03f;
        this.f93612t.setStrokeWidth(f16);
        this.A.setStrokeWidth(this.f93615w);
    }

    public final void setAnimateDuration(int i16) {
        this.animateDuration = i16;
    }

    public final void setInnerDestDegree(int i16) {
        this.innerDestDegree = i16;
    }

    public final void setMidDestDegree(int i16) {
        this.midDestDegree = i16;
    }

    public final void setOutDestDegree(int i16) {
        this.outDestDegree = i16;
    }
}
