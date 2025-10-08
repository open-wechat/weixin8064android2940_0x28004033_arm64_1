package w83;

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
public final class e extends View {

    /* renamed from: u, reason: collision with root package name */
    public static final int f389837u = lk.a(a3.f181960a, 8);

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f389838d;

    /* renamed from: e, reason: collision with root package name */
    public GradientDrawable f389839e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f389840f;

    /* renamed from: g, reason: collision with root package name */
    public Paint f389841g;

    /* renamed from: h, reason: collision with root package name */
    public Path f389842h;

    /* renamed from: i, reason: collision with root package name */
    public Rect f389843i;

    /* renamed from: m, reason: collision with root package name */
    public Rect f389844m;

    /* renamed from: n, reason: collision with root package name */
    public RectF f389845n;

    /* renamed from: o, reason: collision with root package name */
    public int f389846o;

    /* renamed from: p, reason: collision with root package name */
    public int f389847p;

    /* renamed from: q, reason: collision with root package name */
    public int f389848q;

    /* renamed from: r, reason: collision with root package name */
    public float f389849r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f389850s;

    /* renamed from: t, reason: collision with root package name */
    public final float[] f389851t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, Bitmap contentBitmap) {
        super(context);
        o.g(contentBitmap, "contentBitmap");
        this.f389850s = true;
        int i16 = f389837u;
        this.f389851t = new float[]{0.0f, 0.0f, 0.0f, 0.0f, i16, i16, i16, i16};
        this.f389840f = new Paint();
        this.f389842h = new Path();
        this.f389841g = new Paint();
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        Paint paint = this.f389841g;
        if (paint == null) {
            o.o("mMaskPaint");
            throw null;
        }
        paint.setXfermode(porterDuffXfermode);
        this.f389838d = contentBitmap;
        this.f389846o = (int) (contentBitmap.getWidth() * 1.0f);
        this.f389847p = (int) (contentBitmap.getHeight() * 1.0f);
        this.f389843i = new Rect(0, 0, contentBitmap.getWidth(), contentBitmap.getHeight());
        this.f389844m = new Rect(0, 0, this.f389846o, this.f389847p);
        RectF rectF = new RectF();
        this.f389845n = rectF;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = this.f389846o;
        rectF.bottom = this.f389847p;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(a1.CTRL_INDEX, 0, 0, 0), Color.argb(76, 0, 0, 0), Color.argb(0, 0, 0, 0)});
        this.f389839e = gradientDrawable;
        gradientDrawable.setGradientType(0);
        GradientDrawable gradientDrawable2 = this.f389839e;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setGradientCenter(0.5f, 0.4f);
        }
        GradientDrawable gradientDrawable3 = this.f389839e;
        if (gradientDrawable3 != null) {
            Rect rect = this.f389844m;
            if (rect == null) {
                o.o("mDstRect");
                throw null;
            }
            gradientDrawable3.setBounds(rect);
        }
        String str = String.format("default init: mWidth:%d mHeight:%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f389846o), Integer.valueOf(this.f389847p)}, 2));
        o.f(str, "format(...)");
        m2.j("MicroMsg.TransformSwipeBackToMultiTaskView", str, null);
    }

    public final void a(float f16, float f17, float f18, float f19) {
        RectF rectF = this.f389845n;
        if (rectF != null) {
            rectF.set(f16, f17, f18, f19);
        } else {
            o.o("mMaskRect");
            throw null;
        }
    }

    public final void b(float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29) {
        float[] fArr = this.f389851t;
        fArr[0] = f16;
        fArr[1] = f17;
        fArr[2] = f18;
        fArr[3] = f19;
        fArr[4] = f26;
        fArr[5] = f27;
        fArr[6] = f28;
        fArr[7] = f29;
    }

    public final Bitmap getContentBitmap() {
        return this.f389838d;
    }

    public final GradientDrawable getGradientDrawable() {
        return this.f389839e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        GradientDrawable gradientDrawable;
        o.g(canvas, "canvas");
        Path path = this.f389842h;
        if (path == null) {
            o.o("mClipPath");
            throw null;
        }
        path.reset();
        Path path2 = this.f389842h;
        if (path2 == null) {
            o.o("mClipPath");
            throw null;
        }
        RectF rectF = this.f389845n;
        if (rectF == null) {
            o.o("mMaskRect");
            throw null;
        }
        path2.addRoundRect(rectF, this.f389851t, Path.Direction.CW);
        Path path3 = this.f389842h;
        if (path3 == null) {
            o.o("mClipPath");
            throw null;
        }
        canvas.clipPath(path3);
        Bitmap bitmap = this.f389838d;
        if (bitmap != null) {
            int iSave = canvas.save();
            float f16 = this.f389849r;
            RectF rectF2 = this.f389845n;
            if (rectF2 == null) {
                o.o("mMaskRect");
                throw null;
            }
            float fCenterX = rectF2.centerX();
            RectF rectF3 = this.f389845n;
            if (rectF3 == null) {
                o.o("mMaskRect");
                throw null;
            }
            canvas.rotate(f16, fCenterX, rectF3.centerY());
            Rect rect = this.f389843i;
            if (rect == null) {
                o.o("mDrawRect");
                throw null;
            }
            Rect rect2 = this.f389844m;
            if (rect2 == null) {
                o.o("mDstRect");
                throw null;
            }
            Paint paint = this.f389840f;
            if (paint == null) {
                o.o("mPaint");
                throw null;
            }
            canvas.drawBitmap(bitmap, rect, rect2, paint);
            if (this.f389850s && (gradientDrawable = this.f389839e) != null) {
                gradientDrawable.setAlpha(this.f389848q);
                gradientDrawable.draw(canvas);
            }
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f389846o, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f389847p, 1073741824));
    }

    public final void setGradientOrientation(GradientDrawable.Orientation orientation) {
        o.g(orientation, "orientation");
        GradientDrawable gradientDrawable = this.f389839e;
        if (gradientDrawable == null) {
            return;
        }
        gradientDrawable.setOrientation(orientation);
    }

    public final void setMaskAlpha(int i16) {
        this.f389848q = i16;
    }

    public final void setRotate(float f16) {
        this.f389849r = f16;
    }
}
