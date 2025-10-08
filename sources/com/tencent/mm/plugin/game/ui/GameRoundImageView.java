package com.tencent.mm.plugin.game.ui;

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
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class GameRoundImageView extends AppCompatImageView {

    /* renamed from: m, reason: collision with root package name */
    public static final PorterDuffXfermode f132530m = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f132531f;

    /* renamed from: g, reason: collision with root package name */
    public RectF f132532g;

    /* renamed from: h, reason: collision with root package name */
    public Rect f132533h;

    /* renamed from: i, reason: collision with root package name */
    public Bitmap f132534i;

    public GameRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        if (this.f132533h == null) {
            this.f132533h = new Rect(0, 0, getWidth(), getHeight());
        }
        if (this.f132532g == null) {
            this.f132532g = new RectF(this.f132533h);
        }
        if (this.f132531f != null && this.f132534i != null) {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            Bitmap bitmap = this.f132534i;
            Rect rect = this.f132533h;
            canvas.drawBitmap(bitmap, rect, rect, paint);
            paint.setXfermode(f132530m);
            canvas.drawBitmap(this.f132531f, (Rect) null, this.f132533h, paint);
            canvas.restoreToCount(iSaveLayer);
            paint.setXfermode(null);
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        paint.setColor(getResources().getColor(R.color.f36001rv));
        canvas.drawRoundRect(this.f132532g, 18.0f, 18.0f, paint);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        this.f132532g = new RectF(0.0f, 0.0f, i16, i17);
        this.f132533h = new Rect(0, 0, i16, i17);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameRoundImageView", "makeSrc", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/game/ui/GameRoundImageView", "makeSrc", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        canvas.drawRoundRect(this.f132532g, 18.0f, 18.0f, paint);
        this.f132534i = bitmapCreateBitmap;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f132531f = bitmap;
        super.setImageBitmap(bitmap);
    }
}
