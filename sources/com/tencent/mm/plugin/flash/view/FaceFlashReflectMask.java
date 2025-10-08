package com.tencent.mm.plugin.flash.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.flash.FaceFlashPreviewLayout;
import com.tencent.mm.plugin.flash.g;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.ytagreflectlivecheck.ui.YTReflectLayout;
import is4.a;
import iw1.d0;
import iw1.e0;
import oy1.e;

/* loaded from: classes13.dex */
public class FaceFlashReflectMask extends YTReflectLayout {

    /* renamed from: q, reason: collision with root package name */
    public static float f129059q = 0.386f;

    /* renamed from: r, reason: collision with root package name */
    public static final int f129060r = a.h(a3.f181960a, R.dimen.f36462bl);

    /* renamed from: d, reason: collision with root package name */
    public final Paint f129061d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f129062e;

    /* renamed from: f, reason: collision with root package name */
    public ColorMatrixColorFilter f129063f;

    /* renamed from: g, reason: collision with root package name */
    public final PorterDuffXfermode f129064g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f129065h;

    /* renamed from: i, reason: collision with root package name */
    public float f129066i;

    /* renamed from: m, reason: collision with root package name */
    public oq2.a f129067m;

    /* renamed from: n, reason: collision with root package name */
    public float f129068n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f129069o;

    /* renamed from: p, reason: collision with root package name */
    public float f129070p;

    public FaceFlashReflectMask(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f129065h = new Rect();
        this.f129066i = 0.0f;
        this.f129068n = 0.0f;
        this.f129070p = 0.0f;
        setLayerType(1, null);
        float fMa = ((e) ((e0) n0.c(e0.class))).ma(d0.clicfg_face_flash_preview_ratio, 0.386f);
        if (fMa > 0.1d) {
            f129059q = fMa;
            m2.j("MicroMsg.FaceReflectMask", "FACE_FLASH_CIRCLE_RADIUS set value:%f", Float.valueOf(fMa));
        }
        Paint paint = new Paint(1);
        this.f129061d = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f129062e = paint2;
        paint2.setColor(a.d(getContext(), R.color.a9e));
        Paint paint3 = new Paint(1);
        this.f129069o = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(f129060r);
        paint3.setColor(a.d(getContext(), R.color.BW_100_Alpha_0_8));
        setWillNotDraw(false);
        this.f129064g = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    }

    public float getCircleMarginY() {
        return this.f129070p;
    }

    public float getCircleY() {
        return this.f129066i;
    }

    @Override // com.tencent.youtu.ytagreflectlivecheck.ui.YTReflectLayout, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        float fMin = Math.min(getWidth(), getHeight()) * f129059q;
        float width = (float) (getWidth() * 0.5d);
        float f16 = this.f129070p;
        if (f16 != 0.0f) {
            this.f129066i = f16 + fMin;
        } else {
            this.f129066i = a.h(getContext(), R.dimen.f37213wr) + fMin;
        }
        Rect rect = this.f129065h;
        rect.left = 0;
        rect.right = getWidth();
        rect.top = 0;
        rect.bottom = getHeight();
        Paint paint = this.f129061d;
        paint.setColor(-1);
        ColorMatrixColorFilter colorMatrixColorFilter = this.f129063f;
        if (colorMatrixColorFilter != null) {
            paint.setColorFilter(colorMatrixColorFilter);
        }
        canvas.drawARGB(255, 0, 0, 0);
        canvas.drawRect(rect, paint);
        setAlpha(0.998f);
        Paint paint2 = this.f129062e;
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setXfermode(this.f129064g);
        canvas.drawCircle(width, this.f129066i, fMin, paint2);
        float f17 = this.f129068n * 360.0f;
        int i16 = f129060r;
        float f18 = this.f129066i;
        canvas.drawArc((width - fMin) + (i16 >> 1), (i16 >> 1) + (f18 - fMin), (width + fMin) - (i16 >> 1), (f18 + fMin) - (i16 >> 1), -90.0f, f17, false, this.f129069o);
        canvas.restore();
        oq2.a aVar = this.f129067m;
        if (aVar != null) {
            g gVar = (g) aVar;
            gVar.getClass();
            int i17 = FaceFlashPreviewLayout.P;
            gVar.f129022a.d();
            this.f129067m = null;
        }
    }

    public void setCallback(oq2.a aVar) {
        this.f129067m = aVar;
    }

    public void setCircleMarginY(float f16) {
        this.f129070p = f16;
    }

    @Override // com.tencent.youtu.ytagreflectlivecheck.ui.YTReflectLayout
    public void setColorMatrixColorFilter(ColorMatrixColorFilter colorMatrixColorFilter) {
        m2.j("MicroMsg.FaceReflectMask", "setColorMatrixColorFilter", null);
        this.f129063f = colorMatrixColorFilter;
        postInvalidate();
    }

    public void setProgress(float f16) {
        if (f16 <= 0.0f) {
            this.f129068n = 0.0f;
        } else if (f16 <= 1.0f) {
            this.f129068n = f16;
        } else if (f16 > 1.05d) {
            return;
        } else {
            this.f129068n = 1.0f;
        }
        postInvalidate();
    }
}
