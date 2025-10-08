package com.tencent.mm.plugin.facedetect.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import pz1.t;

/* loaded from: classes3.dex */
public class FaceNumberItemView extends View {

    /* renamed from: d, reason: collision with root package name */
    public e4 f94599d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f94600e;

    /* renamed from: f, reason: collision with root package name */
    public RectF f94601f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f94602g;

    /* renamed from: h, reason: collision with root package name */
    public int f94603h;

    /* renamed from: i, reason: collision with root package name */
    public int f94604i;

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f94605m;

    public FaceNumberItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float width;
        int height;
        int height2;
        float height3;
        super.onDraw(canvas);
        int i16 = this.f94603h;
        if (i16 == 17) {
            width = (getWidth() - this.f94602g.getWidth()) >> 1;
            height = getHeight();
            height2 = this.f94602g.getHeight();
        } else {
            if (i16 == 3) {
                height3 = (getHeight() - this.f94602g.getHeight()) >> 1;
                width = 0.0f;
                canvas.drawBitmap(this.f94602g, width, height3, (Paint) null);
                this.f94601f.set(width, 0.0f, ((this.f94602g.getWidth() * this.f94604i) / 30.0f) + width, getHeight());
                canvas.drawRect(this.f94601f, this.f94600e);
            }
            if (i16 == 5) {
                width = getWidth() - this.f94602g.getWidth();
                height = getHeight();
                height2 = this.f94602g.getHeight();
            } else {
                m2.e("MicroMsg.FaceNumberItemView", "hy: not support gravity! treat as center", null);
                width = (getWidth() - this.f94602g.getWidth()) >> 1;
                height = getHeight();
                height2 = this.f94602g.getHeight();
            }
        }
        height3 = (height - height2) >> 1;
        canvas.drawBitmap(this.f94602g, width, height3, (Paint) null);
        this.f94601f.set(width, 0.0f, ((this.f94602g.getWidth() * this.f94604i) / 30.0f) + width, getHeight());
        canvas.drawRect(this.f94601f, this.f94600e);
    }

    public void setGravity(int i16) {
        m2.j("MicroMsg.FaceNumberItemView", "hy: setting gravity", null);
        this.f94603h = i16;
    }

    public void setImageResource(int i16) {
        Resources resources = getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/views/FaceNumberItemView", "setImageResource", "(I)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/facedetect/views/FaceNumberItemView", "setImageResource", "(I)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        if (i16 != R.drawable.c28) {
            this.f94602g = Bitmap.createScaledBitmap(bitmapDecodeResource, is4.a.b(getContext(), 48), bitmapDecodeResource.getHeight(), false);
            return;
        }
        int dimensionPixelSize = (getResources().getDimensionPixelSize(R.dimen.f37221wz) - is4.a.b(getContext(), 8)) / 2;
        int width = bitmapDecodeResource.getWidth() + (dimensionPixelSize * 2);
        int height = bitmapDecodeResource.getHeight() + 0;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(config);
        arrayList2.add(Integer.valueOf(height));
        arrayList2.add(Integer.valueOf(width));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/facedetect/views/FaceNumberItemView", "pad", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
        a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/facedetect/views/FaceNumberItemView", "pad", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 255, 255, 255);
        canvas.drawBitmap(bitmapDecodeResource, dimensionPixelSize, 0, (Paint) null);
        this.f94602g = bitmapCreateBitmap;
    }

    public FaceNumberItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f94599d = null;
        this.f94600e = null;
        this.f94601f = null;
        this.f94602g = null;
        this.f94603h = 17;
        this.f94604i = 0;
        this.f94605m = new t(this);
        setLayerType(1, null);
        Paint paint = new Paint();
        this.f94600e = paint;
        paint.setColor(context.getResources().getColor(R.color.f35776lk));
        this.f94600e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        this.f94601f = new RectF();
    }
}
