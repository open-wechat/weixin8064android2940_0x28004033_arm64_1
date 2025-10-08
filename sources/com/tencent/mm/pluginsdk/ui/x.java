package com.tencent.mm.pluginsdk.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes9.dex */
public class x extends v {

    /* renamed from: v */
    public static zq4.f f181623v;

    /* renamed from: s */
    public float f181624s;

    /* renamed from: t */
    public Bitmap f181625t;

    /* renamed from: u */
    public final Paint f181626u;

    public x(String str, float f16) {
        super(u.c(), str);
        this.f181624s = 0.5f;
        this.f181625t = null;
        this.f181626u = new Paint();
        this.f181624s = f16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.v, com.tencent.mm.pluginsdk.ui.t1, rt.e0
    public void U(String str) {
        super.U(str);
    }

    public final void b(Canvas canvas, Bitmap bitmap) {
        Rect rect;
        Rect bounds = getBounds();
        if (this.f180887n > 1.0f || this.f180881e) {
            int height = (bitmap.getHeight() / 15) / 2;
            int width = (bitmap.getWidth() / 15) / 2;
            rect = new Rect(width, height, bitmap.getWidth() - width, bitmap.getHeight() - height);
        } else {
            rect = null;
        }
        canvas.drawBitmap(bitmap, rect, bounds, this.f180880d);
    }

    @Override // com.tencent.mm.pluginsdk.ui.t1, android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) throws IOException {
        if (f181623v == null) {
            f181623v = zq4.e.a();
        }
        String str = this.f180886m + "-" + this.f181624s;
        Bitmap bitmapDa = ((x03.m0) f181623v).da(str);
        if (bitmapDa == null || bitmapDa.isRecycled()) {
            boolean z16 = this.f180882f;
            p1 p1Var = this.f180885i;
            Bitmap bitmapE9 = z16 ? p1Var.e9(this.f180886m, canvas.getWidth(), canvas.getHeight(), 1) : p1Var.loadBitmap(this.f180886m);
            boolean zA = p1Var instanceof q1 ? ((q1) p1Var).a(this.f180886m) : true;
            if (bitmapE9 == null || bitmapE9.isRecycled()) {
                if (this.f181625t == null) {
                    try {
                        InputStream inputStreamOpen = com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets().open("avatar/default_nor_avatar.png", 3);
                        try {
                            this.f181625t = com.tencent.mm.sdk.platformtools.x.o0(com.tencent.mm.sdk.platformtools.j.c(inputStreamOpen, is4.a.g(null)), true, this.f181624s * r1.getWidth());
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                        } finally {
                        }
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AvatarRoundDrawable", e16, "", new Object[0]);
                    }
                }
                Bitmap bitmap = this.f181625t;
                if (bitmap != null && !bitmap.isRecycled()) {
                    b(canvas, bitmap);
                }
            } else {
                if (zA) {
                    bitmapE9 = com.tencent.mm.sdk.platformtools.x.o0(bitmapE9, false, this.f181624s * bitmapE9.getWidth());
                }
                ((x03.m0) f181623v).fa(str, bitmapE9);
                b(canvas, bitmapE9);
            }
        } else {
            b(canvas, bitmapDa);
        }
        if (this.f181564r) {
            Paint paint = this.f181626u;
            paint.setColor(-16777216);
            paint.setAlpha(76);
            paint.setAntiAlias(true);
            RectF rectF = new RectF(getBounds());
            canvas.drawRoundRect(rectF, this.f181624s * rectF.width(), this.f181624s * rectF.height(), paint);
        }
    }
}
