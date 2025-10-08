package u83;

import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class a0 extends View {

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f371462d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f371463e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f371464f;

    /* renamed from: g, reason: collision with root package name */
    public Path f371465g;

    /* renamed from: h, reason: collision with root package name */
    public Rect f371466h;

    /* renamed from: i, reason: collision with root package name */
    public Rect f371467i;

    /* renamed from: m, reason: collision with root package name */
    public int f371468m;

    /* renamed from: n, reason: collision with root package name */
    public int f371469n;

    /* renamed from: o, reason: collision with root package name */
    public RectF f371470o;

    /* renamed from: p, reason: collision with root package name */
    public int f371471p;

    /* renamed from: q, reason: collision with root package name */
    public int f371472q;

    /* renamed from: r, reason: collision with root package name */
    public int f371473r;

    /* renamed from: s, reason: collision with root package name */
    public int f371474s;

    /* renamed from: t, reason: collision with root package name */
    public int f371475t;

    /* renamed from: u, reason: collision with root package name */
    public int f371476u;

    /* renamed from: v, reason: collision with root package name */
    public int f371477v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f371478w;

    /* renamed from: x, reason: collision with root package name */
    public int f371479x;

    /* renamed from: y, reason: collision with root package name */
    public AnimatorListenerAdapter f371480y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f371481z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Context context, Bitmap contentBitmap, Rect rect, Integer num, Integer num2) {
        RectF rectF;
        super(context);
        kotlin.jvm.internal.o.g(contentBitmap, "contentBitmap");
        new Paint();
        this.f371477v = -1;
        this.f371481z = true;
        int iIntValue = num != null ? num.intValue() : 0;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        this.f371463e = new Paint();
        this.f371465g = new Path();
        this.f371464f = new Paint();
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        Paint paint = this.f371464f;
        if (paint == null) {
            kotlin.jvm.internal.o.o("mMaskPaint");
            throw null;
        }
        paint.setXfermode(porterDuffXfermode);
        Paint paint2 = this.f371464f;
        if (paint2 == null) {
            kotlin.jvm.internal.o.o("mMaskPaint");
            throw null;
        }
        paint2.setColor(-1);
        this.f371462d = contentBitmap;
        this.f371475t = (int) (contentBitmap.getWidth() * 1.0f);
        this.f371476u = (int) (contentBitmap.getHeight() * 1.0f);
        this.f371466h = new Rect(0, 0, contentBitmap.getWidth(), contentBitmap.getHeight());
        this.f371467i = new Rect(0, 0, this.f371475t, this.f371476u);
        this.f371468m = iIntValue;
        this.f371469n = iIntValue2;
        if (rect != null) {
            rectF = new RectF(rect);
        } else {
            rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.f371475t, this.f371476u);
        }
        this.f371470o = rectF;
        String str = String.format("init: mWidth:%d mHeight:%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f371475t), Integer.valueOf(this.f371476u)}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        m2.j("MicroMsg.TransformToMultiTaskFBAnimationMaskView", str, null);
    }

    public final void a(int i16, TimeInterpolator timeInterpolator, boolean z16) {
        if (!((p1) ((l0) n0.c(l0.class))).da()) {
            int i17 = this.f371477v;
            this.f371478w = i17 > 0;
            int i18 = this.f371473r;
            if (i17 < i18) {
                i18 = i17;
            }
            PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("canvasTranslationX", i18, -i17);
            int i19 = this.f371473r;
            if (this.f371478w) {
                int i26 = this.f371477v;
                i19 = i26 < i19 ? i19 - i26 : i26;
            }
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("translationX", i19, i19), PropertyValuesHolder.ofInt("translationY", 0, this.f371474s), PropertyValuesHolder.ofFloat("scaleX", 1.0f, (this.f371472q * 2.0f) / this.f371475t), PropertyValuesHolder.ofFloat("scaleY", 1.0f, (this.f371472q * 2.0f) / this.f371476u), propertyValuesHolderOfInt, PropertyValuesHolder.ofInt("bgAlpha", 255, 0));
            valueAnimatorOfPropertyValuesHolder.setDuration(i16);
            if (timeInterpolator != null) {
                valueAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
            }
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new y(this));
            valueAnimatorOfPropertyValuesHolder.addListener(new z(this));
            valueAnimatorOfPropertyValuesHolder.start();
            return;
        }
        this.f371481z = z16;
        if (z16) {
            int i27 = this.f371477v;
            this.f371478w = i27 > 0;
            int i28 = this.f371473r;
            if (i27 < i28) {
                i28 = i27;
            }
            PropertyValuesHolder propertyValuesHolderOfInt2 = PropertyValuesHolder.ofInt("canvasTranslationX", i28, (-i27) + is4.a.b(getContext(), 6));
            int i29 = this.f371473r;
            if (this.f371478w) {
                int i36 = this.f371477v;
                if (i36 < i29) {
                    i36 = i29 - i36;
                }
                if (i29 <= this.f371475t / 2) {
                    i29 = i36;
                }
            }
            ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("translationX", 0, i29), PropertyValuesHolder.ofInt("translationY", 0, this.f371474s), PropertyValuesHolder.ofFloat("scaleX", 1.0f, (this.f371472q * 2.0f) / this.f371475t), PropertyValuesHolder.ofFloat("scaleY", 1.0f, (this.f371472q * 2.0f) / this.f371476u), propertyValuesHolderOfInt2, PropertyValuesHolder.ofInt("bgAlpha", 255, 0));
            valueAnimatorOfPropertyValuesHolder2.setDuration(i16);
            if (timeInterpolator != null) {
                valueAnimatorOfPropertyValuesHolder2.setInterpolator(timeInterpolator);
            }
            valueAnimatorOfPropertyValuesHolder2.addUpdateListener(new w(this));
            valueAnimatorOfPropertyValuesHolder2.addListener(new x(this));
            valueAnimatorOfPropertyValuesHolder2.start();
            return;
        }
        int i37 = this.f371477v;
        this.f371478w = i37 > 0;
        int i38 = this.f371473r;
        if (i37 < i38) {
            i38 = i37;
        }
        PropertyValuesHolder propertyValuesHolderOfInt3 = PropertyValuesHolder.ofInt("canvasTranslationX", i38, -i37);
        int i39 = this.f371473r;
        if (this.f371478w) {
            int i46 = this.f371477v;
            i39 = i46 < i39 ? i39 - i46 : i46;
        }
        int[] iArr = new int[2];
        RectF rectF = this.f371470o;
        if (rectF == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        iArr[0] = (int) rectF.left;
        iArr[1] = i39;
        PropertyValuesHolder propertyValuesHolderOfInt4 = PropertyValuesHolder.ofInt("translationX", iArr);
        int[] iArr2 = new int[2];
        RectF rectF2 = this.f371470o;
        if (rectF2 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        iArr2[0] = (int) rectF2.top;
        iArr2[1] = this.f371474s;
        ValueAnimator valueAnimatorOfPropertyValuesHolder3 = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderOfInt4, PropertyValuesHolder.ofInt("translationY", iArr2), PropertyValuesHolder.ofFloat("scaleX", 1.0f, (this.f371472q * 2.0f) / this.f371475t), PropertyValuesHolder.ofFloat("scaleY", 1.0f, (this.f371472q * 2.0f) / this.f371476u), propertyValuesHolderOfInt3, PropertyValuesHolder.ofFloat("curPageAlpha", 1.0f, 0.0f));
        valueAnimatorOfPropertyValuesHolder3.setDuration(i16);
        if (timeInterpolator != null) {
            valueAnimatorOfPropertyValuesHolder3.setInterpolator(timeInterpolator);
        }
        valueAnimatorOfPropertyValuesHolder3.addUpdateListener(new u(this));
        valueAnimatorOfPropertyValuesHolder3.addListener(new v(this));
        valueAnimatorOfPropertyValuesHolder3.start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        if (!((p1) ((l0) n0.c(l0.class))).da()) {
            if (this.f371478w) {
                canvas.translate(this.f371471p, 0.0f);
            } else {
                canvas.drawColor(Color.argb(this.f371479x, 0, 0, 0));
            }
            Path path = this.f371465g;
            if (path == null) {
                kotlin.jvm.internal.o.o("mClipPath");
                throw null;
            }
            path.reset();
            Path path2 = this.f371465g;
            if (path2 == null) {
                kotlin.jvm.internal.o.o("mClipPath");
                throw null;
            }
            RectF rectF = this.f371470o;
            if (rectF == null) {
                kotlin.jvm.internal.o.o("mMaskRect");
                throw null;
            }
            float f16 = this.f371472q;
            path2.addRoundRect(rectF, f16, f16, Path.Direction.CW);
            Path path3 = this.f371465g;
            if (path3 == null) {
                kotlin.jvm.internal.o.o("mClipPath");
                throw null;
            }
            canvas.clipPath(path3);
            Bitmap bitmap = this.f371462d;
            if (bitmap == null) {
                kotlin.jvm.internal.o.o("mContentBitmap");
                throw null;
            }
            Rect rect = this.f371466h;
            if (rect == null) {
                kotlin.jvm.internal.o.o("mDrawRect");
                throw null;
            }
            Rect rect2 = this.f371467i;
            if (rect2 != null) {
                canvas.drawBitmap(bitmap, rect, rect2, this.f371463e);
                return;
            } else {
                kotlin.jvm.internal.o.o("mDstRect");
                throw null;
            }
        }
        if (this.f371481z) {
            if (this.f371478w) {
                canvas.translate(this.f371471p, 0.0f);
            } else {
                canvas.drawColor(Color.argb(this.f371479x, 0, 0, 0));
            }
            Path path4 = this.f371465g;
            if (path4 == null) {
                kotlin.jvm.internal.o.o("mClipPath");
                throw null;
            }
            path4.reset();
            Path path5 = this.f371465g;
            if (path5 == null) {
                kotlin.jvm.internal.o.o("mClipPath");
                throw null;
            }
            RectF rectF2 = this.f371470o;
            if (rectF2 == null) {
                kotlin.jvm.internal.o.o("mMaskRect");
                throw null;
            }
            path5.addRoundRect(rectF2, is4.a.b(getContext(), 8), is4.a.b(getContext(), 8), Path.Direction.CW);
            Path path6 = this.f371465g;
            if (path6 == null) {
                kotlin.jvm.internal.o.o("mClipPath");
                throw null;
            }
            canvas.clipPath(path6);
            Bitmap bitmap2 = this.f371462d;
            if (bitmap2 == null) {
                kotlin.jvm.internal.o.o("mContentBitmap");
                throw null;
            }
            Rect rect3 = this.f371466h;
            if (rect3 == null) {
                kotlin.jvm.internal.o.o("mDrawRect");
                throw null;
            }
            Rect rect4 = this.f371467i;
            if (rect4 != null) {
                canvas.drawBitmap(bitmap2, rect3, rect4, this.f371463e);
                return;
            } else {
                kotlin.jvm.internal.o.o("mDstRect");
                throw null;
            }
        }
        if (this.f371478w) {
            canvas.translate(this.f371471p, 0.0f);
        } else {
            canvas.drawColor(Color.argb(this.f371479x, 0, 0, 0));
        }
        RectF rectF3 = this.f371470o;
        if (rectF3 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        float fWidth = rectF3.width();
        float f17 = this.f371475t;
        float f18 = fWidth / f17;
        int i16 = (int) (f17 * f18);
        int i17 = (int) (this.f371476u * f18);
        RectF rectF4 = this.f371470o;
        if (rectF4 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        int iCenterX = (int) rectF4.centerX();
        RectF rectF5 = this.f371470o;
        if (rectF5 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        int iCenterY = (int) rectF5.centerY();
        Rect rect5 = this.f371467i;
        if (rect5 == null) {
            kotlin.jvm.internal.o.o("mDstRect");
            throw null;
        }
        int i18 = i16 / 2;
        int i19 = i17 / 2;
        rect5.set(iCenterX - i18, iCenterY - i19, iCenterX + i18, iCenterY + i19);
        Path path7 = this.f371465g;
        if (path7 == null) {
            kotlin.jvm.internal.o.o("mClipPath");
            throw null;
        }
        path7.reset();
        Path path8 = this.f371465g;
        if (path8 == null) {
            kotlin.jvm.internal.o.o("mClipPath");
            throw null;
        }
        RectF rectF6 = this.f371470o;
        if (rectF6 == null) {
            kotlin.jvm.internal.o.o("mMaskRect");
            throw null;
        }
        path8.addRoundRect(rectF6, is4.a.b(getContext(), 8), is4.a.b(getContext(), 8), Path.Direction.CW);
        Path path9 = this.f371465g;
        if (path9 == null) {
            kotlin.jvm.internal.o.o("mClipPath");
            throw null;
        }
        canvas.clipPath(path9);
        Bitmap bitmap3 = this.f371462d;
        if (bitmap3 == null) {
            kotlin.jvm.internal.o.o("mContentBitmap");
            throw null;
        }
        Rect rect6 = this.f371466h;
        if (rect6 == null) {
            kotlin.jvm.internal.o.o("mDrawRect");
            throw null;
        }
        Rect rect7 = this.f371467i;
        if (rect7 != null) {
            canvas.drawBitmap(bitmap3, rect6, rect7, this.f371463e);
        } else {
            kotlin.jvm.internal.o.o("mDstRect");
            throw null;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Integer.max(this.f371475t, this.f371468m), 1073741824), View.MeasureSpec.makeMeasureSpec(Integer.max(this.f371476u, this.f371469n), 1073741824));
    }

    public final void setContentStartPosX(int i16) {
        this.f371477v = i16;
    }

    public final void setListener(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f371480y = animatorListenerAdapter;
    }
}
