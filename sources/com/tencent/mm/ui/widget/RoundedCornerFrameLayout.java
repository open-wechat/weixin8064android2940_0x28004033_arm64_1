package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import y45.n2;

@Deprecated
/* loaded from: classes12.dex */
public class RoundedCornerFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public n2 f198022d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f198023e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f198024f;

    public RoundedCornerFrameLayout(Context context) {
        super(context);
        a(context, null, 0, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16, int i17) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.H, i16, i17);
        float dimension = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        float dimension5 = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        if (dimension == 0.0f) {
            this.f198022d = new n2(this, dimension2, dimension3, dimension4, dimension5);
        } else {
            this.f198022d = new n2(this, dimension, dimension, dimension, dimension);
        }
        Paint paint = new Paint(1);
        this.f198023e = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        setWillNotDraw(false);
    }

    public void b(float f16, float f17, float f18, float f19) {
        n2 n2Var = this.f198022d;
        n2Var.f429889a = f16;
        n2Var.f429890b = f17;
        n2Var.f429891c = f18;
        n2Var.f429892d = f19;
        if (this.f198024f != null) {
            this.f198024f = null;
            postInvalidate();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (canvas.getWidth() <= 0 || canvas.getHeight() <= 0) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), null, 31);
        super.draw(canvas);
        n2 n2Var = this.f198022d;
        if (n2Var.f429889a > 0.0f || n2Var.f429890b > 0.0f || n2Var.f429891c > 0.0f || n2Var.f429892d > 0.0f) {
            if (this.f198024f == null) {
                int width = canvas.getWidth();
                int height = canvas.getHeight();
                Bitmap.Config config = Bitmap.Config.ALPHA_8;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Integer.valueOf(height));
                arrayList.add(Integer.valueOf(width));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/widget/RoundedCornerFrameLayout", "createCornerBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/widget/RoundedCornerFrameLayout", "createCornerBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                Path path = new Path();
                RectF rectF = new RectF(0.0f, 0.0f, width, height);
                n2 n2Var2 = this.f198022d;
                float f16 = n2Var2.f429889a;
                float f17 = n2Var2.f429890b;
                float f18 = n2Var2.f429892d;
                float f19 = n2Var2.f429891c;
                path.addRoundRect(rectF, new float[]{f16, f16, f17, f17, f18, f18, f19, f19}, Path.Direction.CCW);
                path.setFillType(Path.FillType.WINDING);
                canvas2.drawPath(path, new Paint(1));
                this.f198024f = bitmapCreateBitmap;
            }
            canvas.drawBitmap(this.f198024f, 0.0f, 0.0f, this.f198023e);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        this.f198024f = null;
    }

    public void setRadius(float f16) {
        b(f16, f16, f16, f16);
    }

    public RoundedCornerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0, 0);
    }

    public RoundedCornerFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context, attributeSet, i16, 0);
    }

    public RoundedCornerFrameLayout(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        a(context, attributeSet, i16, 0);
    }
}
