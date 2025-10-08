package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.R;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes3.dex */
public class AppIconView extends AppCompatImageView {

    /* renamed from: m, reason: collision with root package name */
    public static final PorterDuffXfermode f91977m = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f91978f;

    /* renamed from: g, reason: collision with root package name */
    public RectF f91979g;

    /* renamed from: h, reason: collision with root package name */
    public Rect f91980h;

    /* renamed from: i, reason: collision with root package name */
    public Bitmap f91981i;

    public AppIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        if (this.f91980h == null) {
            this.f91980h = new Rect(0, 0, getWidth(), getHeight());
        }
        if (this.f91979g == null) {
            this.f91979g = new RectF(this.f91980h);
        }
        if (this.f91978f != null && this.f91981i != null) {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            Bitmap bitmap = this.f91981i;
            Rect rect = this.f91980h;
            canvas.drawBitmap(bitmap, rect, rect, paint);
            paint.setXfermode(f91977m);
            canvas.drawBitmap(this.f91978f, (Rect) null, this.f91980h, paint);
            canvas.restoreToCount(iSaveLayer);
            paint.setXfermode(null);
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        paint.setColor(getResources().getColor(R.color.f35521e3));
        canvas.drawRoundRect(this.f91979g, 32.0f, 32.0f, paint);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        this.f91979g = new RectF(0.0f, 0.0f, i16, i17);
        this.f91980h = new Rect(0, 0, i16, i17);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/ui/AppIconView", "makeSrc", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/downloader_app/ui/AppIconView", "makeSrc", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(getResources().getColor(R.color.f35520e2));
        canvas.drawRoundRect(this.f91979g, 32.0f, 32.0f, paint);
        this.f91981i = bitmapCreateBitmap;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f91978f = bitmap;
        super.setImageBitmap(bitmap);
    }
}
