package com.tencent.mm.plugin.game.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.mm.plugin.game.a2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes3.dex */
public class CircleImageView extends ImageView {

    /* renamed from: x, reason: collision with root package name */
    public static final ImageView.ScaleType f133484x = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: y, reason: collision with root package name */
    public static final Bitmap.Config f133485y = Bitmap.Config.ARGB_8888;

    /* renamed from: d, reason: collision with root package name */
    public final RectF f133486d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f133487e;

    /* renamed from: f, reason: collision with root package name */
    public final Matrix f133488f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f133489g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f133490h;

    /* renamed from: i, reason: collision with root package name */
    public int f133491i;

    /* renamed from: m, reason: collision with root package name */
    public int f133492m;

    /* renamed from: n, reason: collision with root package name */
    public Bitmap f133493n;

    /* renamed from: o, reason: collision with root package name */
    public BitmapShader f133494o;

    /* renamed from: p, reason: collision with root package name */
    public int f133495p;

    /* renamed from: q, reason: collision with root package name */
    public int f133496q;

    /* renamed from: r, reason: collision with root package name */
    public float f133497r;

    /* renamed from: s, reason: collision with root package name */
    public float f133498s;

    /* renamed from: t, reason: collision with root package name */
    public ColorFilter f133499t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f133500u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f133501v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f133502w;

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final Bitmap a(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            boolean z16 = drawable instanceof ColorDrawable;
            Bitmap.Config config = f133485y;
            if (z16) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(2);
                arrayList.add(2);
                Object obj = new Object();
                Collections.reverse(arrayList);
                a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/game/widget/CircleImageView", "getBitmapFromDrawable", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/game/widget/CircleImageView", "getBitmapFromDrawable", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            } else {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(config);
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(Integer.valueOf(intrinsicHeight));
                arrayList2.add(Integer.valueOf(intrinsicWidth));
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/game/widget/CircleImageView", "getBitmapFromDrawable", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/plugin/game/widget/CircleImageView", "getBitmapFromDrawable", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = bitmapCreateBitmap2;
            }
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    public final void b() {
        float fWidth;
        float fHeight;
        if (!this.f133500u) {
            this.f133501v = true;
            return;
        }
        if (this.f133493n == null) {
            return;
        }
        Bitmap bitmap = this.f133493n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f133494o = new BitmapShader(bitmap, tileMode, tileMode);
        Paint paint = this.f133489g;
        paint.setAntiAlias(true);
        paint.setShader(this.f133494o);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.f133490h;
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f133491i);
        paint2.setStrokeWidth(this.f133492m);
        this.f133496q = this.f133493n.getHeight();
        this.f133495p = this.f133493n.getWidth();
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f133487e;
        float fWidth2 = 0.0f;
        rectF.set(0.0f, 0.0f, width, height);
        this.f133498s = Math.min((rectF.height() - this.f133492m) / 2.0f, (rectF.width() - this.f133492m) / 2.0f);
        RectF rectF2 = this.f133486d;
        rectF2.set(rectF);
        if (!this.f133502w) {
            int i16 = this.f133492m;
            rectF2.inset(i16, i16);
        }
        this.f133497r = Math.min(rectF2.height() / 2.0f, rectF2.width() / 2.0f);
        Matrix matrix = this.f133488f;
        matrix.set(null);
        if (this.f133495p * rectF2.height() > rectF2.width() * this.f133496q) {
            fWidth = rectF2.height() / this.f133496q;
            fHeight = 0.0f;
            fWidth2 = (rectF2.width() - (this.f133495p * fWidth)) * 0.5f;
        } else {
            fWidth = rectF2.width() / this.f133495p;
            fHeight = (rectF2.height() - (this.f133496q * fWidth)) * 0.5f;
        }
        matrix.setScale(fWidth, fWidth);
        matrix.postTranslate(((int) (fWidth2 + 0.5f)) + rectF2.left, ((int) (fHeight + 0.5f)) + rectF2.top);
        this.f133494o.setLocalMatrix(matrix);
        invalidate();
    }

    public int getBorderColor() {
        return this.f133491i;
    }

    public int getBorderWidth() {
        return this.f133492m;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f133484x;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getDrawable() == null) {
            return;
        }
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f133497r, this.f133489g);
        if (this.f133492m != 0) {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f133498s, this.f133490h);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        b();
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z16) {
        if (z16) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(int i16) {
        if (i16 == this.f133491i) {
            return;
        }
        this.f133491i = i16;
        this.f133490h.setColor(i16);
        invalidate();
    }

    public void setBorderColorResource(int i16) {
        setBorderColor(getContext().getResources().getColor(i16));
    }

    public void setBorderOverlay(boolean z16) {
        if (z16 == this.f133502w) {
            return;
        }
        this.f133502w = z16;
        b();
    }

    public void setBorderWidth(int i16) {
        if (i16 == this.f133492m) {
            return;
        }
        this.f133492m = i16;
        b();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.f133499t) {
            return;
        }
        this.f133499t = colorFilter;
        this.f133489g.setColorFilter(colorFilter);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.f133493n = bitmap;
        b();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.f133493n = a(drawable);
        b();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i16) {
        super.setImageResource(i16);
        this.f133493n = a(getDrawable());
        b();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        this.f133493n = a(getDrawable());
        b();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != f133484x) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f133486d = new RectF();
        this.f133487e = new RectF();
        this.f133488f = new Matrix();
        this.f133489g = new Paint();
        this.f133490h = new Paint();
        this.f133491i = -16777216;
        this.f133492m = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a2.f130286a, i16, 0);
        this.f133492m = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f133491i = typedArrayObtainStyledAttributes.getColor(0, -16777216);
        this.f133502w = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        super.setScaleType(f133484x);
        this.f133500u = true;
        if (this.f133501v) {
            b();
            this.f133501v = false;
        }
    }
}
