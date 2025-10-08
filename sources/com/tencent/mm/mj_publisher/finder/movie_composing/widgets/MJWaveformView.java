package com.tencent.mm.mj_publisher.finder.movie_composing.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import fi5.d;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mr0.t;
import ph5.c0;
import ps0.l;
import u3.f;
import u3.j;
import uq0.r;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\tB'\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0011\u00a2\u0006\u0004\b \u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\b\u0010\u0004\u001a\u00020\u0002H\u0014J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/widgets/MJWaveformView;", "Landroid/view/View;", "", "getLeftFadingEdgeStrength", "getRightFadingEdgeStrength", "", "ms", "Loh5/f0;", "setVideoPosition", "Luq0/r;", "d", "Luq0/r;", "getListener", "()Luq0/r;", "setListener", "(Luq0/r;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "value", "x", "I", "setOffset", "(I)V", "offset", "getFramePixels", "()F", "framePixels", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MJWaveformView extends View {
    public static final int S = (int) (m.a(a3.f181960a).getDisplayMetrics().density * 10);
    public int A;
    public float B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public VelocityTracker G;
    public final Paint H;
    public final Paint I;

    /* renamed from: J */
    public final Paint f65322J;
    public final Paint K;
    public final Paint L;
    public final Paint M;
    public final float N;
    public final int P;
    public final Path Q;
    public final Path R;

    /* renamed from: d, reason: from kotlin metadata */
    public r com.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String;

    /* renamed from: e */
    public final float f65324e;

    /* renamed from: f */
    public long f65325f;

    /* renamed from: g */
    public long f65326g;

    /* renamed from: h */
    public long f65327h;

    /* renamed from: i */
    public long f65328i;

    /* renamed from: m */
    public float[] f65329m;

    /* renamed from: n */
    public float[] f65330n;

    /* renamed from: o */
    public int f65331o;

    /* renamed from: p */
    public float f65332p;

    /* renamed from: q */
    public int f65333q;

    /* renamed from: r */
    public float f65334r;

    /* renamed from: s */
    public final float f65335s;

    /* renamed from: t */
    public final float f65336t;

    /* renamed from: u */
    public final float f65337u;

    /* renamed from: v */
    public final float f65338v;

    /* renamed from: w */
    public final float f65339w;

    /* renamed from: x, reason: from kotlin metadata */
    public int offset;

    /* renamed from: y */
    public int f65341y;

    /* renamed from: z */
    public int f65342z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MJWaveformView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final float getFramePixels() {
        return this.f65338v + 2.0f;
    }

    private final void setOffset(int i16) {
        this.offset = i16;
        this.f65328i = (long) (((i16 * this.f65332p) * 1000) / this.f65331o);
    }

    public final void a(float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        this.f65330n = fArr2;
        int length = fArr2.length;
        for (int i16 = 0; i16 < length; i16++) {
            float[] fArr3 = this.f65330n;
            if (fArr3 == null) {
                o.o("waveformHeights");
                throw null;
            }
            fArr3[i16] = fArr[i16] * this.f65335s;
        }
    }

    public final float[] b() {
        float[] fArr = this.f65329m;
        if (fArr == null) {
            o.o("frameGains");
            throw null;
        }
        long j16 = this.f65325f;
        int i16 = this.f65331o;
        this.f65332p = i16;
        this.E = false;
        int i17 = (int) (((this.f65327h - j16) / 1000.0f) * i16);
        if (i17 < 0) {
            i17 = 0;
        }
        this.F = i17;
        if (i17 == 0) {
            this.E = true;
        }
        long j17 = this.f65328i;
        int iMax = j17 != 0 ? Math.max(d.b((j17 / 1000.0f) * i16), 0) : 0;
        int i18 = this.F;
        if (iMax > i18) {
            iMax = i18;
        }
        setOffset(iMax);
        if (this.E) {
            this.F = this.offset;
        }
        this.f65342z = this.offset;
        return t.a(fArr, 0.0f, 0.714f, 1, null);
    }

    public final float c(int i16) {
        int i17 = this.f65331o;
        if (i17 != 0) {
            return (i16 * 1.0f) / i17;
        }
        return 0.0f;
    }

    public final float d(float f16) {
        int i16 = this.f65333q;
        if (i16 <= 0) {
            return 0.0f;
        }
        return ((f16 * 1.0f) / this.f65326g) * (i16 - (this.f65339w * 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJWaveformView.e():void");
    }

    @Override // android.view.View
    /* renamed from: getLeftFadingEdgeStrength, reason: from getter */
    public float getF65324e() {
        return this.f65324e;
    }

    /* renamed from: getListener, reason: from getter */
    public final r getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String() {
        return this.com.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        return this.f65324e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f16;
        float f17;
        int i16;
        float fD;
        o.g(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f65329m == null) {
            return;
        }
        float f18 = this.f65339w;
        float f19 = this.f65336t;
        float f26 = 2;
        float f27 = this.f65335s;
        float f28 = this.f65337u;
        canvas.drawRoundRect(f18, f19, (this.f65333q - (f18 * f26)) + f18, f19 + f27, f28, f28, this.M);
        canvas.drawRect(f18, f19, this.f65334r, f19 + f27, this.H);
        float f29 = this.f65333q;
        float f36 = this.f65339w;
        int i17 = (int) (f29 - f36);
        float f37 = this.f65336t + f27;
        float[] fArr = this.f65330n;
        if (fArr == null) {
            o.o("waveformHeights");
            throw null;
        }
        int i18 = this.offset;
        int iD = (int) (f36 / d(1000.0f / this.f65331o));
        Paint paint = this.L;
        Path path = this.R;
        if (i18 > 0) {
            int i19 = i18 > iD ? iD : i18;
            float fD2 = f36 - d(1000.0f / this.f65331o);
            paint.setAlpha(25);
            path.reset();
            path.moveTo(fD2, f37);
            int i26 = i18 - 1;
            int i27 = i18 - i19;
            if (i27 <= i26) {
                while (true) {
                    float f38 = fArr[i26];
                    f17 = f27;
                    f16 = f19;
                    fD = f36 - d((((i18 - i26) - 1) * 1000.0f) / this.f65331o);
                    path.lineTo(fD, f37 - f38);
                    if (i26 == i27) {
                        break;
                    }
                    i26--;
                    f19 = f16;
                    f27 = f17;
                }
                fD2 = fD;
            } else {
                f16 = f19;
                f17 = f27;
            }
            path.lineTo(fD2, f37);
            path.close();
            canvas.drawPath(path, paint);
        } else {
            f16 = f19;
            f17 = f27;
        }
        Path path2 = this.Q;
        path2.reset();
        path2.moveTo(f36, f37);
        int i28 = 0;
        float fD3 = f36;
        while (fD3 < i17 && (i16 = i18 + i28) < fArr.length && i16 >= 0) {
            path2.lineTo(fD3, f37 - fArr[i16]);
            fD3 = d((i28 * 1000.0f) / this.f65331o) + f36;
            i28++;
        }
        path2.lineTo(fD3 - d(1000.0f / this.f65331o), f37);
        path2.close();
        canvas.drawPath(path2, this.K);
        int i29 = i18 + i28;
        if (i29 < fArr.length) {
            if (fArr.length - i29 <= iD) {
                iD = fArr.length - i29;
            }
            paint.setAlpha(25);
            path.reset();
            path.moveTo(fD3, f37);
            int i36 = iD + i29;
            for (int i37 = i29; i37 < i36; i37++) {
                float f39 = fArr[i37];
                fD3 = d(((i37 - i29) * 1000.0f) / this.f65331o) + (this.f65333q - f36);
                path.lineTo(fD3, f37 - f39);
            }
            path.lineTo(fD3, f37);
            path.close();
            canvas.drawPath(path, paint);
        }
        float f46 = this.f65339w;
        Paint paint2 = this.I;
        canvas.drawLine(f46, f16 + (paint2.getStrokeWidth() / f26), this.f65339w, (f16 + f17) - (paint2.getStrokeWidth() / f26), paint2);
        if (this.f65342z == this.offset && this.A == 0) {
            return;
        }
        e();
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f65333q = i16;
        getFramePixels();
        float f16 = this.f65336t + (this.f65335s / 2);
        Context context = getContext();
        Object obj = j.f369215a;
        int iA = f.a(context, R.color.ade);
        int iA2 = f.a(getContext(), R.color.add);
        Paint paint = this.H;
        float f17 = this.f65339w;
        paint.setShader(new LinearGradient(f17, f16, this.f65333q - f17, f16, iA, iA2, Shader.TileMode.CLAMP));
        if (this.f65330n != null || this.f65329m == null) {
            return;
        }
        a(b());
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0118  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJWaveformView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setListener(r rVar) {
        this.com.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String = rVar;
    }

    public final void setVideoPosition(long j16) {
        if (this.f65329m != null) {
            int i16 = this.f65333q;
            float f16 = this.f65339w;
            this.f65334r = (i16 <= 0 ? 0.0f : ((j16 * 1.0f) / this.f65326g) * (i16 - (2 * f16))) + f16;
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MJWaveformView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f65324e = 1.0f;
        this.f65332p = 1.0f;
        this.H = new Paint(1);
        this.I = new Paint(1);
        this.f65322J = new Paint(1);
        Paint paint = new Paint(1);
        this.K = paint;
        Paint paint2 = new Paint(1);
        this.L = paint2;
        this.M = new Paint(1);
        this.N = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.P = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.Q = new Path();
        this.R = new Path();
        float f16 = context.getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f330464h, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        for (Paint paint3 : c0.i(paint, paint2)) {
            Object obj = j.f369215a;
            paint3.setColor(f.a(context, R.color.ac_));
            paint3.setStyle(Paint.Style.FILL);
        }
        Paint paint4 = this.I;
        Object obj2 = j.f369215a;
        paint4.setColor(f.a(context, R.color.adc));
        float f17 = 2.0f * f16;
        this.I.setStrokeWidth(f17);
        this.I.setStrokeCap(Paint.Cap.ROUND);
        this.f65322J.setColor(-1);
        this.f65322J.setStrokeWidth(f17);
        this.f65322J.setStrokeCap(Paint.Cap.ROUND);
        this.H.setStyle(Paint.Style.FILL);
        this.M.setColor(-1);
        this.M.setAlpha(12);
        this.f65338v = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 23.0f * f16);
        this.f65339w = dimension;
        this.f65337u = typedArrayObtainStyledAttributes.getDimension(4, 1.0f * f16);
        this.f65335s = typedArrayObtainStyledAttributes.getDimension(5, 56.0f * f16);
        this.f65336t = typedArrayObtainStyledAttributes.getDimension(6, 0.0f * f16);
        typedArrayObtainStyledAttributes.getDimension(3, f16 * 64.0f);
        this.f65334r = dimension;
        setHorizontalFadingEdgeEnabled(true);
        setFadingEdgeLength((int) dimension);
        typedArrayObtainStyledAttributes.recycle();
    }
}
