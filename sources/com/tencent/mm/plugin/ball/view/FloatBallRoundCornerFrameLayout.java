package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import ki1.a1;
import ki1.b1;
import ki1.c1;
import ki1.x0;
import ki1.y0;
import ki1.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u00a2\u0006\u0004\b+\u0010,B#\b\u0016\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\u0006\u0010-\u001a\u00020\t\u00a2\u0006\u0004\b+\u0010.J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u000e\u001a\u0004\b%\u0010\"\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/FloatBallRoundCornerFrameLayout;", "Landroid/widget/FrameLayout;", "", "radius", "Loh5/f0;", "setRadius", "", "round", "setRoundCorner", "", "color", "setBackgroundColorMask", "Landroid/graphics/Path;", "d", "Loh5/g;", "getMPath", "()Landroid/graphics/Path;", "mPath", "e", "getMStrokePath", "mStrokePath", "Landroid/graphics/RectF;", "f", "getMRectF", "()Landroid/graphics/RectF;", "mRectF", "", "g", "getRoundRadiusArray", "()[F", "roundRadiusArray", "Landroid/graphics/Paint;", "h", "getMPaint", "()Landroid/graphics/Paint;", "mPaint", "i", "getMStrokePaint", "mStrokePaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FloatBallRoundCornerFrameLayout extends FrameLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public final g mPath;

    /* renamed from: e, reason: from kotlin metadata */
    public final g mStrokePath;

    /* renamed from: f, reason: from kotlin metadata */
    public final g mRectF;

    /* renamed from: g, reason: from kotlin metadata */
    public final g roundRadiusArray;

    /* renamed from: h, reason: from kotlin metadata */
    public final g mPaint;

    /* renamed from: i, reason: from kotlin metadata */
    public final g mStrokePaint;

    /* renamed from: m */
    public float f88086m;

    /* renamed from: n */
    public boolean f88087n;

    /* renamed from: o */
    public boolean f88088o;

    /* renamed from: p */
    public boolean f88089p;

    /* renamed from: q */
    public Integer f88090q;

    /* renamed from: r */
    public boolean f88091r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallRoundCornerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    private final Paint getMPaint() {
        return (Paint) ((n) this.mPaint).getValue();
    }

    private final Path getMPath() {
        return (Path) ((n) this.mPath).getValue();
    }

    private final RectF getMRectF() {
        return (RectF) ((n) this.mRectF).getValue();
    }

    private final Paint getMStrokePaint() {
        return (Paint) ((n) this.mStrokePaint).getValue();
    }

    private final Path getMStrokePath() {
        return (Path) ((n) this.mStrokePath).getValue();
    }

    private final float[] getRoundRadiusArray() {
        return (float[]) ((n) this.roundRadiusArray).getValue();
    }

    public final void a(float f16, int i16) {
        this.f88091r = true;
        if (getMStrokePaint().getStrokeWidth() == f16) {
            return;
        }
        getMStrokePaint().setAntiAlias(true);
        getMStrokePaint().setStrokeWidth(f16);
        getMStrokePaint().setColor(i16);
        getMStrokePaint().setStyle(Paint.Style.STROKE);
        if (this.f88091r) {
            RectF rectF = new RectF(getMRectF());
            rectF.inset(0.0f, 0.0f);
            b(getMStrokePath(), rectF);
        }
        invalidate();
    }

    public final void b(Path path, RectF rectF) {
        path.reset();
        if (this.f88087n) {
            float fHeight = rectF.height() / 2;
            path.addRoundRect(rectF, fHeight, fHeight, Path.Direction.CCW);
            return;
        }
        boolean z16 = this.f88088o;
        if (!z16 && !this.f88089p) {
            float f16 = this.f88086m;
            path.addRoundRect(rectF, f16, f16, Path.Direction.CCW);
            return;
        }
        float fHeight2 = z16 ? rectF.height() / 2 : 0.0f;
        getRoundRadiusArray()[0] = fHeight2;
        getRoundRadiusArray()[1] = fHeight2;
        getRoundRadiusArray()[6] = fHeight2;
        getRoundRadiusArray()[7] = fHeight2;
        float fHeight3 = this.f88089p ? rectF.height() / 2 : 0.0f;
        getRoundRadiusArray()[2] = fHeight3;
        getRoundRadiusArray()[3] = fHeight3;
        getRoundRadiusArray()[4] = fHeight3;
        getRoundRadiusArray()[5] = fHeight3;
        path.addRoundRect(rectF, getRoundRadiusArray(), Path.Direction.CCW);
    }

    public final void c() {
        b(getMPath(), getMRectF());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        try {
            canvas.save();
            canvas.clipPath(getMPath());
            Integer num = this.f88090q;
            if (num != null) {
                num.intValue();
                canvas.drawPaint(getMPaint());
            }
            if (this.f88091r) {
                canvas.drawPath(getMStrokePath(), getMStrokePaint());
            }
            super.dispatchDraw(canvas);
            canvas.restore();
        } catch (Throwable th6) {
            m2.n("MicroMsg.FloatBallRoundFrameLayout", th6, "dispatchDraw exception", new Object[0]);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        o.g(canvas, "canvas");
        canvas.save();
        canvas.clipPath(getMPath());
        Integer num = this.f88090q;
        if (num != null) {
            num.intValue();
            canvas.drawPaint(getMPaint());
        }
        if (this.f88091r) {
            canvas.drawPath(getMStrokePath(), getMStrokePaint());
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        if (i16 == i18 && i17 == i19) {
            return;
        }
        getMRectF().set(0.0f, 0.0f, i16, i17);
        c();
        if (this.f88091r) {
            RectF rectF = new RectF(getMRectF());
            rectF.inset(0.0f, 0.0f);
            b(getMStrokePath(), rectF);
        }
    }

    public final void setBackgroundColorMask(int i16) {
        Integer num = this.f88090q;
        if (num != null && num.intValue() == i16) {
            return;
        }
        this.f88090q = Integer.valueOf(i16);
        getMPaint().setColor(i16);
        getMPaint().setAntiAlias(true);
        getMPaint().setStyle(Paint.Style.FILL);
        invalidate();
    }

    public final void setRadius(float f16) {
        if (this.f88086m == f16) {
            return;
        }
        this.f88086m = f16;
        c();
    }

    public final void setRoundCorner(boolean z16) {
        this.f88088o = false;
        this.f88089p = false;
        if (this.f88087n != z16) {
            this.f88087n = z16;
            c();
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallRoundCornerFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.mPath = h.a(y0.f289892d);
        this.mStrokePath = h.a(b1.f289693d);
        this.mRectF = h.a(z0.f289898d);
        this.roundRadiusArray = h.a(c1.f289699d);
        this.mPaint = h.a(x0.f289889d);
        this.mStrokePaint = h.a(a1.f289688d);
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, vh1.h.f381753a);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f88086m = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.f88087n = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.f88088o = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f88089p = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
