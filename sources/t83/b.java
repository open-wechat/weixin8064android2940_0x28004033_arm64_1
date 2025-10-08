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
public final class b extends a {

    /* renamed from: v, reason: collision with root package name */
    public static final int f362358v = lk.a(a3.f181960a, 8);

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f362359d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f362360e;

    /* renamed from: f, reason: collision with root package name */
    public GradientDrawable f362361f;

    /* renamed from: g, reason: collision with root package name */
    public Paint f362362g;

    /* renamed from: h, reason: collision with root package name */
    public Paint f362363h;

    /* renamed from: i, reason: collision with root package name */
    public Path f362364i;

    /* renamed from: m, reason: collision with root package name */
    public Rect f362365m;

    /* renamed from: n, reason: collision with root package name */
    public Rect f362366n;

    /* renamed from: o, reason: collision with root package name */
    public Rect f362367o;

    /* renamed from: p, reason: collision with root package name */
    public Rect f362368p;

    /* renamed from: q, reason: collision with root package name */
    public RectF f362369q;

    /* renamed from: r, reason: collision with root package name */
    public int f362370r;

    /* renamed from: s, reason: collision with root package name */
    public int f362371s;

    /* renamed from: t, reason: collision with root package name */
    public int f362372t;

    /* renamed from: u, reason: collision with root package name */
    public final float[] f362373u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, Bitmap contentBitmap, Bitmap bitmap) {
        super(context);
        o.g(contentBitmap, "contentBitmap");
        int i16 = f362358v;
        this.f362373u = new float[]{0.0f, 0.0f, 0.0f, 0.0f, i16, i16, i16, i16};
        this.f362362g = new Paint();
        this.f362364i = new Path();
        this.f362363h = new Paint();
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        Paint paint = this.f362363h;
        if (paint == null) {
            o.o("mMaskPaint");
            throw null;
        }
        paint.setXfermode(porterDuffXfermode);
        this.f362359d = contentBitmap;
        this.f362360e = bitmap;
        this.f362370r = (int) (contentBitmap.getWidth() * 1.0f);
        this.f362371s = (int) (contentBitmap.getHeight() * 1.0f);
        this.f362365m = new Rect(0, 0, contentBitmap.getWidth(), contentBitmap.getHeight());
        this.f362366n = new Rect(0, 0, bitmap != null ? bitmap.getWidth() : 0, bitmap != null ? bitmap.getHeight() : 0);
        this.f362367o = new Rect(0, 0, this.f362370r, this.f362371s);
        RectF rectF = new RectF();
        this.f362369q = rectF;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = this.f362370r;
        rectF.bottom = this.f362371s;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(a1.CTRL_INDEX, 0, 0, 0), Color.argb(76, 0, 0, 0), Color.argb(0, 0, 0, 0)});
        this.f362361f = gradientDrawable;
        gradientDrawable.setGradientType(0);
        GradientDrawable gradientDrawable2 = this.f362361f;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setGradientCenter(0.5f, 0.4f);
        }
        GradientDrawable gradientDrawable3 = this.f362361f;
        if (gradientDrawable3 != null) {
            Rect rect = this.f362367o;
            if (rect == null) {
                o.o("mDstRect");
                throw null;
            }
            gradientDrawable3.setBounds(rect);
        }
        String str = String.format("default init: mWidth:%d mHeight:%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f362370r), Integer.valueOf(this.f362371s)}, 2));
        o.f(str, "format(...)");
        m2.j("MicroMsg.TransformSwipeBackToMultiTaskView", str, null);
    }

    @Override // t83.a
    public void a(float f16, float f17, float f18, float f19) {
        RectF rectF = this.f362369q;
        if (rectF != null) {
            rectF.set(f16, f17, f18, f19);
        } else {
            o.o("mMaskRect");
            throw null;
        }
    }

    @Override // t83.a
    public void b(float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29) {
        float[] fArr = this.f362373u;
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
        this.f362370r = i16;
        this.f362371s = i17;
    }

    public final Bitmap getContentBitmap() {
        return this.f362359d;
    }

    public final Bitmap getDefaultIcon() {
        return this.f362360e;
    }

    public final GradientDrawable getGradientDrawable() {
        return this.f362361f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        Path path = this.f362364i;
        if (path == null) {
            o.o("mClipPath");
            throw null;
        }
        path.reset();
        Path path2 = this.f362364i;
        if (path2 == null) {
            o.o("mClipPath");
            throw null;
        }
        RectF rectF = this.f362369q;
        if (rectF == null) {
            o.o("mMaskRect");
            throw null;
        }
        path2.addRoundRect(rectF, this.f362373u, Path.Direction.CW);
        Path path3 = this.f362364i;
        if (path3 == null) {
            o.o("mClipPath");
            throw null;
        }
        canvas.clipPath(path3);
        Bitmap bitmap = this.f362359d;
        if (bitmap != null) {
            Rect rect = this.f362365m;
            if (rect == null) {
                o.o("mDrawRect");
                throw null;
            }
            Rect rect2 = this.f362367o;
            if (rect2 == null) {
                o.o("mDstRect");
                throw null;
            }
            Paint paint = this.f362362g;
            if (paint == null) {
                o.o("mPaint");
                throw null;
            }
            canvas.drawBitmap(bitmap, rect, rect2, paint);
        }
        Bitmap bitmap2 = this.f362360e;
        if (bitmap2 != null) {
            Rect rect3 = this.f362366n;
            if (rect3 == null) {
                o.o("mDrawDefaultRect");
                throw null;
            }
            Rect rect4 = this.f362368p;
            if (rect4 == null) {
                o.o("mDstDefaultRect");
                throw null;
            }
            Paint paint2 = this.f362362g;
            if (paint2 == null) {
                o.o("mPaint");
                throw null;
            }
            canvas.drawBitmap(bitmap2, rect3, rect4, paint2);
        }
        GradientDrawable gradientDrawable = this.f362361f;
        if (gradientDrawable != null) {
            gradientDrawable.setAlpha(this.f362372t);
            gradientDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f362370r, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f362371s, 1073741824));
    }

    @Override // t83.a
    public void setDefaultDstRect(Rect dstRect) {
        o.g(dstRect, "dstRect");
        this.f362368p = dstRect;
    }

    @Override // t83.a
    public void setDrawRect(Rect srcRect) {
        o.g(srcRect, "srcRect");
        this.f362365m = srcRect;
    }

    @Override // t83.a
    public void setDstRect(Rect dstRect) {
        o.g(dstRect, "dstRect");
        this.f362367o = dstRect;
    }

    @Override // t83.a
    public void setMaskAlpha(int i16) {
        this.f362372t = i16;
    }
}
