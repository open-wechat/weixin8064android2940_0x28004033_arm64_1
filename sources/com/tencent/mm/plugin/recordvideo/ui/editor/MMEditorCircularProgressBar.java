package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import hj3.l1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class MMEditorCircularProgressBar extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f146775d;

    /* renamed from: e, reason: collision with root package name */
    public final int f146776e;

    /* renamed from: f, reason: collision with root package name */
    public final int f146777f;

    /* renamed from: g, reason: collision with root package name */
    public RectF f146778g;

    /* renamed from: h, reason: collision with root package name */
    public Paint f146779h;

    /* renamed from: i, reason: collision with root package name */
    public Paint f146780i;

    /* renamed from: m, reason: collision with root package name */
    public Paint f146781m;

    /* renamed from: n, reason: collision with root package name */
    public float f146782n;

    /* renamed from: o, reason: collision with root package name */
    public float f146783o;

    /* renamed from: p, reason: collision with root package name */
    public int f146784p;

    /* renamed from: q, reason: collision with root package name */
    public float f146785q;

    /* renamed from: r, reason: collision with root package name */
    public float f146786r;

    /* renamed from: s, reason: collision with root package name */
    public final Context f146787s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f146788t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f146789u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f146790v;

    public MMEditorCircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f146775d = Color.parseColor("#1AAD19");
        this.f146776e = Color.parseColor("#FFFFFF");
        this.f146777f = Color.parseColor("#FA5151");
        this.f146782n = 0.0f;
        this.f146783o = 0.0f;
        this.f146784p = ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS;
        this.f146785q = 0.0f;
        this.f146786r = 0.0f;
        this.f146788t = new ArrayList();
        new ArrayList();
        this.f146789u = false;
        this.f146790v = false;
        this.f146787s = context;
    }

    public int getDrawWidth() {
        return (int) this.f146778g.width();
    }

    public ArrayList<Float> getSubProgress() {
        return this.f146788t;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        float f16 = this.f146783o;
        canvas.translate(f16, f16);
        RectF rectF = this.f146778g;
        canvas.rotate(180.0f, rectF.right / 2.0f, rectF.bottom / 2.0f);
        if (this.f146789u) {
            float f17 = 0.0f;
            int i16 = 0;
            while (true) {
                ArrayList arrayList = this.f146788t;
                if (i16 >= arrayList.size()) {
                    break;
                }
                canvas.drawArc(this.f146778g, ((f17 / this.f146786r) * 360.0f) + 90.0f, ((((Float) arrayList.get(i16)).floatValue() - f17) / this.f146786r) * 360.0f, false, this.f146779h);
                float fFloatValue = ((Float) arrayList.get(i16)).floatValue();
                RectF rectF2 = this.f146778g;
                float f18 = this.f146786r;
                canvas.drawArc(rectF2, (((fFloatValue - 0.85f) / f18) * 360.0f) + 90.0f, (0.85f / f18) * 360.0f, false, this.f146780i);
                i16++;
                f17 = fFloatValue;
            }
            RectF rectF3 = this.f146778g;
            float f19 = this.f146786r;
            canvas.drawArc(rectF3, ((f17 / f19) * 360.0f) + 90.0f, ((this.f146785q - f17) / f19) * 360.0f, false, this.f146779h);
        } else {
            canvas.drawArc(this.f146778g, 90.0f, (this.f146785q / this.f146786r) * 360.0f, false, this.f146779h);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.f146790v) {
            return;
        }
        this.f146790v = true;
        float width = getWidth();
        float dimensionPixelSize = this.f146787s.getResources().getDimensionPixelSize(R.dimen.f37381a61);
        this.f146782n = dimensionPixelSize;
        this.f146783o = dimensionPixelSize / 2.0f;
        float f16 = this.f146783o;
        float f17 = width - f16;
        this.f146778g = new RectF(f16, f16, f17, f17);
        Paint paint = new Paint();
        this.f146779h = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f146779h.setStrokeWidth(this.f146782n);
        this.f146779h.setColor(this.f146775d);
        this.f146779h.setAlpha(this.f146784p);
        this.f146779h.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f146780i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f146780i.setStrokeWidth(this.f146782n);
        this.f146780i.setColor(this.f146776e);
        this.f146780i.setAlpha(this.f146784p);
        this.f146780i.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f146781m = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.f146781m.setStrokeWidth(this.f146782n);
        this.f146781m.setColor(this.f146777f);
        this.f146781m.setAntiAlias(true);
    }

    public void setCircularColor(int i16) {
        this.f146775d = i16;
        this.f146784p = 255;
        Paint paint = this.f146779h;
        if (paint == null || i16 == 0) {
            return;
        }
        paint.setColor(i16);
    }

    public void setCurrentProgress(float f16) {
        this.f146785q = f16;
        invalidate();
    }

    public void setDuration(int i16) {
        m2.j("MicroMsg.MMSightCircularProgressBar", "setDuration: %s", Integer.valueOf(i16));
    }

    public void setEnableSubProgress(boolean z16) {
        m2.j("MicroMsg.MMSightCircularProgressBar", "setEnableSubProgress: %s", Boolean.valueOf(z16));
        this.f146789u = z16;
    }

    public void setInitProgress(int i16) {
        m2.j("MicroMsg.MMSightCircularProgressBar", "setInitProgress: %s, isStart: %s", Integer.valueOf(i16), Boolean.FALSE);
    }

    public void setMaxProgress(float f16) {
        m2.j("MicroMsg.MMSightCircularProgressBar", "setMaxProgress: %s", Float.valueOf(f16));
        this.f146786r = f16;
    }

    public void setProgressCallback(l1 l1Var) {
    }

    public MMEditorCircularProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f146775d = Color.parseColor("#1AAD19");
        this.f146776e = Color.parseColor("#FFFFFF");
        this.f146777f = Color.parseColor("#FA5151");
        this.f146782n = 0.0f;
        this.f146783o = 0.0f;
        this.f146784p = ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS;
        this.f146785q = 0.0f;
        this.f146786r = 0.0f;
        this.f146788t = new ArrayList();
        new ArrayList();
        this.f146789u = false;
        this.f146790v = false;
        this.f146787s = context;
    }
}
