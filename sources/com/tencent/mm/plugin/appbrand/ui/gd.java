package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public class gd extends Drawable {

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f84516j = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Paint f84517a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f84518b;

    /* renamed from: c, reason: collision with root package name */
    public final int f84519c;

    /* renamed from: d, reason: collision with root package name */
    public final int f84520d;

    /* renamed from: e, reason: collision with root package name */
    public final int f84521e;

    /* renamed from: f, reason: collision with root package name */
    public final int f84522f;

    /* renamed from: g, reason: collision with root package name */
    public final int f84523g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f84524h;

    /* renamed from: i, reason: collision with root package name */
    public RectF f84525i;

    public gd(int i16, int[] iArr, int i17, int i18, int i19, int i26, int i27, ed edVar) {
        this.f84520d = i16;
        this.f84524h = iArr;
        this.f84521e = i17;
        this.f84519c = i19;
        this.f84522f = i26;
        this.f84523g = i27;
        Paint paint = new Paint();
        this.f84517a = paint;
        paint.setColor(0);
        paint.setAntiAlias(true);
        paint.setShadowLayer(i19, i26, i27, i18);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        Paint paint2 = new Paint();
        this.f84518b = paint2;
        paint2.setAntiAlias(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f84518b;
        int[] iArr = this.f84524h;
        if (iArr != null) {
            if (iArr.length == 1) {
                paint.setColor(iArr[0]);
            } else {
                RectF rectF = this.f84525i;
                float f16 = rectF.left;
                float fHeight = rectF.height() / 2.0f;
                RectF rectF2 = this.f84525i;
                paint.setShader(new LinearGradient(f16, fHeight, rectF2.right, rectF2.height() / 2.0f, this.f84524h, (float[]) null, Shader.TileMode.CLAMP));
            }
        }
        int i16 = this.f84520d;
        Paint paint2 = this.f84517a;
        if (i16 != 1) {
            canvas.drawCircle(this.f84525i.centerX(), this.f84525i.centerY(), Math.min(this.f84525i.width(), this.f84525i.height()) / 2.0f, paint2);
            canvas.drawCircle(this.f84525i.centerX(), this.f84525i.centerY(), Math.min(this.f84525i.width(), this.f84525i.height()) / 2.0f, paint);
        } else {
            RectF rectF3 = this.f84525i;
            int i17 = this.f84521e;
            canvas.drawRoundRect(rectF3, i17, i17, paint2);
            canvas.drawRoundRect(this.f84525i, i17, i17, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f84517a.setAlpha(i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i16, int i17, int i18, int i19) {
        super.setBounds(i16, i17, i18, i19);
        int i26 = this.f84519c;
        int i27 = this.f84522f;
        int i28 = this.f84523g;
        this.f84525i = new RectF((i16 + i26) - i27, (i17 + i26) - i28, (i18 - i26) - i27, (i19 - i26) - i28);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f84517a.setColorFilter(colorFilter);
    }
}
