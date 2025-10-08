package t83;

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
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import x61.a1;

/* loaded from: classes9.dex */
public final class c extends a {

    /* renamed from: s, reason: collision with root package name */
    public static final int f362374s = lk.a(a3.f181960a, 8);

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f362375d;

    /* renamed from: e, reason: collision with root package name */
    public GradientDrawable f362376e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f362377f;

    /* renamed from: g, reason: collision with root package name */
    public Paint f362378g;

    /* renamed from: h, reason: collision with root package name */
    public Path f362379h;

    /* renamed from: i, reason: collision with root package name */
    public Rect f362380i;

    /* renamed from: m, reason: collision with root package name */
    public Rect f362381m;

    /* renamed from: n, reason: collision with root package name */
    public RectF f362382n;

    /* renamed from: o, reason: collision with root package name */
    public int f362383o;

    /* renamed from: p, reason: collision with root package name */
    public int f362384p;

    /* renamed from: q, reason: collision with root package name */
    public int f362385q;

    /* renamed from: r, reason: collision with root package name */
    public final float[] f362386r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, Bitmap contentBitmap) {
        super(context);
        o.g(contentBitmap, "contentBitmap");
        int i16 = f362374s;
        this.f362386r = new float[]{0.0f, 0.0f, 0.0f, 0.0f, i16, i16, i16, i16};
        this.f362377f = new Paint();
        this.f362379h = new Path();
        this.f362378g = new Paint();
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        Paint paint = this.f362378g;
        if (paint == null) {
            o.o("mMaskPaint");
            throw null;
        }
        paint.setXfermode(porterDuffXfermode);
        this.f362375d = contentBitmap;
        this.f362383o = (int) (contentBitmap.getWidth() * 1.0f);
        this.f362384p = (int) (contentBitmap.getHeight() * 1.0f);
        this.f362380i = new Rect(0, 0, contentBitmap.getWidth(), contentBitmap.getHeight());
        this.f362381m = new Rect(0, 0, this.f362383o, this.f362384p);
        RectF rectF = new RectF();
        this.f362382n = rectF;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = this.f362383o;
        rectF.bottom = this.f362384p;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(a1.CTRL_INDEX, 0, 0, 0), Color.argb(76, 0, 0, 0), Color.argb(0, 0, 0, 0)});
        this.f362376e = gradientDrawable;
        gradientDrawable.setGradientType(0);
        GradientDrawable gradientDrawable2 = this.f362376e;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setGradientCenter(0.5f, 0.4f);
        }
        GradientDrawable gradientDrawable3 = this.f362376e;
        if (gradientDrawable3 != null) {
            Rect rect = this.f362381m;
            if (rect == null) {
                o.o("mDstRect");
                throw null;
            }
            gradientDrawable3.setBounds(rect);
        }
        String str = String.format("default init: mWidth:%d mHeight:%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f362383o), Integer.valueOf(this.f362384p)}, 2));
        o.f(str, "format(...)");
        m2.j("MicroMsg.TransformSwipeBackToMultiTaskView", str, null);
    }

    @Override // t83.a
    public void a(float f16, float f17, float f18, float f19) {
        RectF rectF = this.f362382n;
        if (rectF != null) {
            rectF.set(f16, f17, f18, f19);
        } else {
            o.o("mMaskRect");
            throw null;
        }
    }

    @Override // t83.a
    public void b(float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29) {
        float[] fArr = this.f362386r;
        fArr[0] = f16;
        fArr[1] = f17;
        fArr[2] = f18;
        fArr[3] = f19;
        fArr[4] = f26;
        fArr[5] = f27;
        fArr[6] = f28;
        fArr[7] = f29;
    }

    @Override // t83.a
    public void c(int i16, int i17) {
        this.f362383o = i16;
        this.f362384p = i17;
    }

    public final Bitmap getContentBitmap() {
        return this.f362375d;
    }

    public final GradientDrawable getGradientDrawable() {
        return this.f362376e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        Path path = this.f362379h;
        if (path == null) {
            o.o("mClipPath");
            throw null;
        }
        path.reset();
        Path path2 = this.f362379h;
        if (path2 == null) {
            o.o("mClipPath");
            throw null;
        }
        RectF rectF = this.f362382n;
        if (rectF == null) {
            o.o("mMaskRect");
            throw null;
        }
        path2.addRoundRect(rectF, this.f362386r, Path.Direction.CW);
        Path path3 = this.f362379h;
        if (path3 == null) {
            o.o("mClipPath");
            throw null;
        }
        canvas.clipPath(path3);
        Bitmap bitmap = this.f362375d;
        if (bitmap != null) {
            Rect rect = this.f362380i;
            if (rect == null) {
                o.o("mDrawRect");
                throw null;
            }
            Rect rect2 = this.f362381m;
            if (rect2 == null) {
                o.o("mDstRect");
                throw null;
            }
            Paint paint = this.f362377f;
            if (paint == null) {
                o.o("mPaint");
                throw null;
            }
            canvas.drawBitmap(bitmap, rect, rect2, paint);
        }
        GradientDrawable gradientDrawable = this.f362376e;
        if (gradientDrawable != null) {
            Rect rect3 = new Rect();
            RectF rectF2 = this.f362382n;
            if (rectF2 == null) {
                o.o("mMaskRect");
                throw null;
            }
            rectF2.round(rect3);
            gradientDrawable.setBounds(rect3);
            gradientDrawable.setAlpha(this.f362385q);
            gradientDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f362383o, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f362384p, 1073741824));
    }

    @Override // t83.a
    public void setDrawRect(Rect srcRect) {
        o.g(srcRect, "srcRect");
        this.f362380i = srcRect;
    }

    @Override // t83.a
    public void setDstRect(Rect dstRect) {
        o.g(dstRect, "dstRect");
        this.f362381m = dstRect;
    }

    @Override // t83.a
    public void setMaskAlpha(int i16) {
        this.f362385q = i16;
    }
}
