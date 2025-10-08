package fv4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public abstract class b extends Drawable {

    /* renamed from: a */
    public final int f233854a;

    /* renamed from: b */
    public final Rect f233855b = new Rect();

    /* renamed from: c */
    public boolean f233856c = false;

    /* renamed from: d */
    public final Paint f233857d = new Paint();

    /* renamed from: e */
    public ColorFilter f233858e;

    /* renamed from: f */
    public WeakReference f233859f;

    /* renamed from: g */
    public final int f233860g;

    /* renamed from: h */
    public final int f233861h;

    public b(int i16, int i17, float f16, int i18) {
        this.f233854a = 0;
        this.f233860g = 0;
        this.f233861h = 0;
        this.f233860g = i16;
        this.f233861h = i17;
        setLevel(10000);
        this.f233854a = i18;
    }

    public void a(Canvas canvas) {
        if (gv4.b.f256424d) {
            int iHeight = this.f233855b.height() / 3;
            canvas.save();
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(-12303292);
            paint.setAlpha(127);
            float f16 = iHeight;
            paint.setTextSize(f16);
            paint.setStrokeWidth(1.0f);
            canvas.translate(r0.width() - paint.measureText("SVG"), (r0.height() * 2) / 3);
            canvas.drawText("SVG", 0.0f, f16, paint);
            canvas.restore();
        }
    }

    public synchronized View b() {
        WeakReference weakReference = this.f233859f;
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f233861h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f233860g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        View viewB = b();
        if (viewB != null && viewB.getAlpha() < 1.0f) {
            return -3;
        }
        Paint paint = this.f233857d;
        return (paint == null || paint.getAlpha() >= 255) ? 0 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f233856c = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i16) {
        View viewB = a.b(this);
        synchronized (this) {
            this.f233859f = new WeakReference(viewB);
        }
        if (viewB != null) {
            ColorFilter colorFilter = this.f233858e;
            if (colorFilter != null) {
                setColorFilter(colorFilter);
            }
            a.h(viewB, this.f233857d);
        }
        return super.onLevelChange(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        Paint paint = this.f233857d;
        paint.setAlpha(i16);
        View viewB = b();
        if (viewB != null) {
            try {
                viewB.setLayerPaint(paint);
            } catch (NoSuchMethodError e16) {
                gv4.d.c("MicroMsg.SVGDrawable", e16, "samsung", new Object[0]);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.f233857d;
        paint.setColorFilter(colorFilter);
        View viewB = b();
        if (viewB == null) {
            if (viewB == null) {
                this.f233858e = colorFilter;
            }
        } else {
            try {
                viewB.setLayerPaint(paint);
            } catch (NoSuchMethodError e16) {
                gv4.d.c("MicroMsg.SVGDrawable", e16, "samsung", new Object[0]);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z16, boolean z17) {
        View viewB = a.b(this);
        synchronized (this) {
            this.f233859f = new WeakReference(viewB);
        }
        if (viewB != null) {
            ColorFilter colorFilter = this.f233858e;
            if (colorFilter != null) {
                setColorFilter(colorFilter);
            }
            a.h(viewB, this.f233857d);
        }
        return super.setVisible(z16, z17);
    }
}
