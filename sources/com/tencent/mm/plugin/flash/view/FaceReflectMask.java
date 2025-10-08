package com.tencent.mm.plugin.flash.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.plugin.flash.action.FaceFlashActionPreviewLayout;
import com.tencent.mm.plugin.flash.action.t;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.ytagreflectlivecheck.ui.YTReflectLayout;
import is4.a;
import oq2.d;

/* loaded from: classes13.dex */
public class FaceReflectMask extends YTReflectLayout {

    /* renamed from: q, reason: collision with root package name */
    public static final int f129079q = a.h(a3.f181960a, R.dimen.f36462bl);

    /* renamed from: d, reason: collision with root package name */
    public final Paint f129080d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f129081e;

    /* renamed from: f, reason: collision with root package name */
    public ColorMatrixColorFilter f129082f;

    /* renamed from: g, reason: collision with root package name */
    public final PorterDuffXfermode f129083g;

    /* renamed from: h, reason: collision with root package name */
    public final Rect f129084h;

    /* renamed from: i, reason: collision with root package name */
    public float f129085i;

    /* renamed from: m, reason: collision with root package name */
    public d f129086m;

    /* renamed from: n, reason: collision with root package name */
    public float f129087n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f129088o;

    /* renamed from: p, reason: collision with root package name */
    public float f129089p;

    public FaceReflectMask(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f129084h = new Rect();
        this.f129085i = 0.0f;
        this.f129087n = 0.0f;
        this.f129089p = 0.0f;
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.f129080d = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f129081e = paint2;
        paint2.setColor(a.d(getContext(), R.color.a9e));
        Paint paint3 = new Paint(1);
        this.f129088o = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(f129079q);
        paint3.setColor(a.d(getContext(), R.color.BW_100_Alpha_0_8));
        setWillNotDraw(false);
        this.f129083g = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    }

    public float getCircleMarginY() {
        return this.f129089p;
    }

    public float getCircleY() {
        return this.f129085i;
    }

    @Override // com.tencent.youtu.ytagreflectlivecheck.ui.YTReflectLayout, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        float fMin = Math.min(getWidth(), getHeight()) * 0.27f;
        float width = (float) (getWidth() * 0.5d);
        float f16 = this.f129089p;
        if (f16 != 0.0f) {
            this.f129085i = f16 + fMin;
        } else {
            this.f129085i = a.h(getContext(), R.dimen.f37213wr) + fMin;
        }
        Rect rect = this.f129084h;
        rect.left = 0;
        rect.right = getWidth();
        rect.top = 0;
        rect.bottom = getHeight();
        Paint paint = this.f129080d;
        paint.setColor(-1);
        ColorMatrixColorFilter colorMatrixColorFilter = this.f129082f;
        if (colorMatrixColorFilter != null) {
            paint.setColorFilter(colorMatrixColorFilter);
        }
        canvas.drawARGB(255, 0, 0, 0);
        canvas.drawRect(rect, paint);
        setAlpha(0.998f);
        Paint paint2 = this.f129081e;
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setXfermode(this.f129083g);
        canvas.drawCircle(width, this.f129085i, fMin, paint2);
        float f17 = this.f129087n * 360.0f;
        int i16 = f129079q;
        float f18 = this.f129085i;
        canvas.drawArc((width - fMin) + (i16 >> 1), (i16 >> 1) + (f18 - fMin), (width + fMin) - (i16 >> 1), (f18 + fMin) - (i16 >> 1), -90.0f, f17, false, this.f129088o);
        canvas.restore();
        d dVar = this.f129086m;
        if (dVar != null) {
            t tVar = (t) dVar;
            tVar.getClass();
            int i17 = FaceFlashActionPreviewLayout.f128867y0;
            tVar.f128984a.e();
            this.f129086m = null;
        }
    }

    public void setCallback(d dVar) {
        this.f129086m = dVar;
    }

    public void setCircleMarginY(float f16) {
        this.f129089p = f16;
    }

    @Override // com.tencent.youtu.ytagreflectlivecheck.ui.YTReflectLayout
    public void setColorMatrixColorFilter(ColorMatrixColorFilter colorMatrixColorFilter) {
        m2.j("MicroMsg.FaceReflectMask", "setColorMatrixColorFilter", null);
        this.f129082f = colorMatrixColorFilter;
        postInvalidate();
    }

    public void setProgress(float f16) {
        if (f16 <= 0.0f) {
            this.f129087n = 0.0f;
        } else if (f16 <= 1.0f) {
            this.f129087n = f16;
        } else if (f16 > 1.05d) {
            return;
        } else {
            this.f129087n = 1.0f;
        }
        postInvalidate();
    }
}
