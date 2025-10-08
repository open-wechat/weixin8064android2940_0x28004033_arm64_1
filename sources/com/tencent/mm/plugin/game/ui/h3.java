package com.tencent.mm.plugin.game.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class h3 extends BitmapDrawable implements s20.e {

    /* renamed from: g, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.q3 f132966g = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: h, reason: collision with root package name */
    public static Bitmap f132967h;

    /* renamed from: d, reason: collision with root package name */
    public String f132968d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f132969e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f132970f;

    /* JADX WARN: Illegal instructions before constructor call */
    public h3(String str, g3 g3Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = f132967h;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            arrayList.add(8);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameDrawable", "getDefaultBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/game/ui/GameDrawable", "getDefaultBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            f132967h = bitmapCreateBitmap;
            bitmap = bitmapCreateBitmap;
        } else {
            bitmap = f132967h;
        }
        super(bitmap);
        this.f132970f = new g3(this);
        Paint paint = getPaint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
        a(str);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (this.f132968d != null) {
            if (!(this.f132968d.hashCode() + "").equals(str) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDrawable", "onGerPictureFinish() function has been invoke.", null);
            this.f132969e = bitmap;
            f132966g.post(this.f132970f);
        }
    }

    public void a(String str) {
        if (str == null || str.equals(this.f132968d)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameDrawable", "set a new url for the drawable,url:[%s]", str);
        this.f132968d = str;
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        com.tencent.mm.plugin.game.model.h2 h2Var = new com.tencent.mm.plugin.game.model.h2(this.f132968d);
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = yy0.w0.d(h2Var);
        if (bitmapD != null && !bitmapD.isRecycled()) {
            this.f132969e = bitmapD;
        }
        f132966g.post(this.f132970f);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f132969e;
        if (bitmap == null || bitmap.isRecycled()) {
            super.draw(canvas);
            return;
        }
        Rect bounds = getBounds();
        canvas.drawBitmap(this.f132969e, new Rect(0, 0, this.f132969e.getWidth(), this.f132969e.getHeight()), bounds, getPaint());
    }
}
