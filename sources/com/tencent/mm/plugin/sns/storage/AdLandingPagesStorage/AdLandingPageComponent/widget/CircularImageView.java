package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import pq3.v2;

/* loaded from: classes3.dex */
public class CircularImageView extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public boolean f156151d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f156152e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f156153f;

    /* renamed from: g, reason: collision with root package name */
    public int f156154g;

    /* renamed from: h, reason: collision with root package name */
    public int f156155h;

    /* renamed from: i, reason: collision with root package name */
    public int f156156i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f156157m;

    /* renamed from: n, reason: collision with root package name */
    public float f156158n;

    /* renamed from: o, reason: collision with root package name */
    public float f156159o;

    /* renamed from: p, reason: collision with root package name */
    public float f156160p;

    /* renamed from: q, reason: collision with root package name */
    public int f156161q;

    /* renamed from: r, reason: collision with root package name */
    public BitmapShader f156162r;

    /* renamed from: s, reason: collision with root package name */
    public Bitmap f156163s;

    /* renamed from: t, reason: collision with root package name */
    public Paint f156164t;

    /* renamed from: u, reason: collision with root package name */
    public Paint f156165u;

    /* renamed from: v, reason: collision with root package name */
    public Paint f156166v;

    /* renamed from: w, reason: collision with root package name */
    public ColorFilter f156167w;

    public CircularImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Bitmap a(Drawable drawable) {
        SnsMethodCalculate.markStartTimeMs("drawableToBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        if (drawable == null) {
            SnsMethodCalculate.markEndTimeMs("drawableToBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            SnsMethodCalculate.markEndTimeMs("drawableToBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            return bitmap;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            SnsMethodCalculate.markEndTimeMs("drawableToBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            return null;
        }
        try {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(intrinsicHeight));
            arrayList.add(Integer.valueOf(intrinsicWidth));
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/widget/CircularImageView", "drawableToBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/widget/CircularImageView", "drawableToBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            SnsMethodCalculate.markEndTimeMs("drawableToBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError unused) {
            SnsMethodCalculate.markEndTimeMs("drawableToBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            return null;
        }
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("updateBitmapShader", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        if (this.f156163s == null) {
            SnsMethodCalculate.markEndTimeMs("updateBitmapShader", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            return;
        }
        Bitmap bitmap = this.f156163s;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f156162r = new BitmapShader(bitmap, tileMode, tileMode);
        if (this.f156155h != this.f156163s.getWidth() || this.f156155h != this.f156163s.getHeight()) {
            Matrix matrix = new Matrix();
            float width = this.f156155h / this.f156163s.getWidth();
            matrix.setScale(width, width);
            this.f156162r.setLocalMatrix(matrix);
        }
        SnsMethodCalculate.markEndTimeMs("updateBitmapShader", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        if (!isClickable()) {
            this.f156153f = false;
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            return zOnTouchEvent;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f156153f = true;
        } else if (action == 1 || action == 3 || action == 4 || action == 8) {
            this.f156153f = false;
        }
        invalidate();
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchTouchEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public boolean isSelected() {
        SnsMethodCalculate.markStartTimeMs("isSelected", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        boolean z16 = this.f156153f;
        SnsMethodCalculate.markEndTimeMs("isSelected", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        return z16;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int i16;
        int i17;
        int i18;
        SnsMethodCalculate.markStartTimeMs("onDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        Bitmap bitmap = this.f156163s;
        if (bitmap == null) {
            SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            return;
        }
        if (bitmap.getHeight() == 0 || this.f156163s.getWidth() == 0) {
            SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            return;
        }
        int i19 = this.f156155h;
        int width = getWidth() < getHeight() ? getWidth() : getHeight();
        this.f156155h = width;
        if (i19 != width) {
            b();
        }
        this.f156164t.setShader(this.f156162r);
        int i26 = this.f156155h;
        int i27 = i26 / 2;
        if (this.f156152e && this.f156153f) {
            i17 = this.f156156i;
            i18 = (i26 - (i17 * 2)) / 2;
            this.f156164t.setColorFilter(this.f156167w);
            float f16 = i18 + i17;
            canvas.drawCircle(f16, f16, (((this.f156155h - r4) / 2) + i17) - 4.0f, this.f156166v);
        } else {
            if (!this.f156151d) {
                this.f156164t.setColorFilter(null);
                i16 = 0;
                float f17 = i27 + i16;
                canvas.drawCircle(f17, f17, (this.f156155h - (i16 * 2)) / 2, this.f156164t);
                SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
            }
            i17 = this.f156154g;
            i18 = (i26 - (i17 * 2)) / 2;
            this.f156164t.setColorFilter(null);
            float f18 = (i17 / 2) + 0;
            int i28 = this.f156155h;
            canvas.drawArc(new RectF(f18, f18, i28 - r4, i28 - r4), 360.0f, 360.0f, false, this.f156165u);
        }
        int i29 = i17;
        i27 = i18;
        i16 = i29;
        float f172 = i27 + i16;
        canvas.drawCircle(f172, f172, (this.f156155h - (i16 * 2)) / 2, this.f156164t);
        SnsMethodCalculate.markEndTimeMs("onDraw", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        SnsMethodCalculate.markStartTimeMs("measureWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            size = this.f156155h;
        }
        SnsMethodCalculate.markEndTimeMs("measureWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        SnsMethodCalculate.markStartTimeMs("measureHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        int mode2 = View.MeasureSpec.getMode(i17);
        int size2 = View.MeasureSpec.getSize(i17);
        if (mode2 != 1073741824 && mode2 != Integer.MIN_VALUE) {
            size2 = this.f156155h;
        }
        SnsMethodCalculate.markEndTimeMs("measureHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        setMeasuredDimension(size, size2 + 2);
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    public void setBorderColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        Paint paint = this.f156165u;
        if (paint != null) {
            paint.setColor(i16);
        }
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setBorderColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    public void setBorderWidth(int i16) {
        SnsMethodCalculate.markStartTimeMs("setBorderWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        this.f156154g = i16;
        Paint paint = this.f156165u;
        if (paint != null) {
            paint.setStrokeWidth(i16);
        }
        requestLayout();
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setBorderWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    public void setIconModeEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIconModeEnabled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        SnsMethodCalculate.markEndTimeMs("setIconModeEnabled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("setImageBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        super.setImageBitmap(bitmap);
        this.f156163s = bitmap;
        if (this.f156155h > 0) {
            b();
        }
        SnsMethodCalculate.markEndTimeMs("setImageBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        SnsMethodCalculate.markStartTimeMs("setImageDrawable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        super.setImageDrawable(drawable);
        this.f156163s = a(getDrawable());
        if (this.f156155h > 0) {
            b();
        }
        SnsMethodCalculate.markEndTimeMs("setImageDrawable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i16) {
        SnsMethodCalculate.markStartTimeMs("setImageResource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        super.setImageResource(i16);
        this.f156163s = a(getDrawable());
        if (this.f156155h > 0) {
            b();
        }
        SnsMethodCalculate.markEndTimeMs("setImageResource", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        SnsMethodCalculate.markStartTimeMs("setImageURI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        super.setImageURI(uri);
        this.f156163s = a(getDrawable());
        if (this.f156155h > 0) {
            b();
        }
        SnsMethodCalculate.markEndTimeMs("setImageURI", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    public void setSelectorColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSelectorColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        this.f156167w = new PorterDuffColorFilter(i16, PorterDuff.Mode.SRC_ATOP);
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setSelectorColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    public void setSelectorStrokeColor(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSelectorStrokeColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        Paint paint = this.f156166v;
        if (paint != null) {
            paint.setColor(i16);
        }
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setSelectorStrokeColor", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    public void setSelectorStrokeWidth(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSelectorStrokeWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        this.f156156i = i16;
        requestLayout();
        invalidate();
        SnsMethodCalculate.markEndTimeMs("setSelectorStrokeWidth", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    public void setShadowEnabled(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setShadowEnabled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        this.f156157m = z16;
        SnsMethodCalculate.markStartTimeMs("updateShadow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        float f16 = this.f156157m ? this.f156158n : 0.0f;
        this.f156165u.setShadowLayer(f16, this.f156159o, this.f156160p, this.f156161q);
        this.f156166v.setShadowLayer(f16, this.f156159o, this.f156160p, this.f156161q);
        SnsMethodCalculate.markEndTimeMs("updateShadow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        SnsMethodCalculate.markEndTimeMs("setShadowEnabled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }

    public CircularImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
        Paint paint = new Paint();
        this.f156164t = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f156165u = paint2;
        paint2.setAntiAlias(true);
        this.f156165u.setStyle(Paint.Style.STROKE);
        Paint paint3 = new Paint();
        this.f156166v = paint3;
        paint3.setAntiAlias(true);
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.f330090a, i16, 0);
        this.f156151d = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f156152e = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.f156157m = typedArrayObtainStyledAttributes.getBoolean(7, false);
        if (this.f156151d) {
            setBorderWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f)));
            setBorderColor(typedArrayObtainStyledAttributes.getColor(1, -1));
        }
        if (this.f156152e) {
            int i17 = (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f);
            setSelectorColor(typedArrayObtainStyledAttributes.getColor(4, 0));
            setSelectorStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, i17));
            setSelectorStrokeColor(typedArrayObtainStyledAttributes.getColor(5, -16776961));
        }
        if (this.f156157m) {
            this.f156158n = typedArrayObtainStyledAttributes.getFloat(11, 4.0f);
            this.f156159o = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            this.f156160p = typedArrayObtainStyledAttributes.getFloat(10, 2.0f);
            this.f156161q = typedArrayObtainStyledAttributes.getColor(8, -16777216);
            setShadowEnabled(true);
        }
        typedArrayObtainStyledAttributes.recycle();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.CircularImageView");
    }
}
