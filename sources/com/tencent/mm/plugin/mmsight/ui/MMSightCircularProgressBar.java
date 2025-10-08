package com.tencent.mm.plugin.mmsight.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class MMSightCircularProgressBar extends View {
    public boolean A;
    public boolean B;
    public boolean C;

    /* renamed from: d, reason: collision with root package name */
    public int f140370d;

    /* renamed from: e, reason: collision with root package name */
    public final int f140371e;

    /* renamed from: f, reason: collision with root package name */
    public final int f140372f;

    /* renamed from: g, reason: collision with root package name */
    public RectF f140373g;

    /* renamed from: h, reason: collision with root package name */
    public Paint f140374h;

    /* renamed from: i, reason: collision with root package name */
    public Paint f140375i;

    /* renamed from: m, reason: collision with root package name */
    public Paint f140376m;

    /* renamed from: n, reason: collision with root package name */
    public float f140377n;

    /* renamed from: o, reason: collision with root package name */
    public float f140378o;

    /* renamed from: p, reason: collision with root package name */
    public int f140379p;

    /* renamed from: q, reason: collision with root package name */
    public float f140380q;

    /* renamed from: r, reason: collision with root package name */
    public int f140381r;

    /* renamed from: s, reason: collision with root package name */
    public int f140382s;

    /* renamed from: t, reason: collision with root package name */
    public int f140383t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f140384u;

    /* renamed from: v, reason: collision with root package name */
    public final Context f140385v;

    /* renamed from: w, reason: collision with root package name */
    public e2 f140386w;

    /* renamed from: x, reason: collision with root package name */
    public x f140387x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f140388y;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f140389z;

    public MMSightCircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f140370d = Color.parseColor("#1AAD19");
        this.f140371e = Color.parseColor("#FFFFFF");
        this.f140372f = Color.parseColor("#FA5151");
        this.f140377n = 0.0f;
        this.f140378o = 0.0f;
        this.f140379p = ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS;
        this.f140380q = 0.0f;
        this.f140381r = 0;
        this.f140382s = 0;
        this.f140383t = 0;
        this.f140384u = false;
        this.f140388y = new ArrayList();
        this.f140389z = new ArrayList();
        this.A = false;
        this.B = false;
        this.C = false;
        this.f140385v = context;
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCircularProgressBar", "reset", null);
        this.f140387x = null;
        this.f140381r = 0;
        this.f140382s = 100;
        this.f140383t = 0;
        this.f140384u = false;
        this.f140388y.clear();
        this.f140380q = 0.0f;
        e2 e2Var = this.f140386w;
        if (e2Var != null) {
            e2Var.f140522g = false;
            e2Var.f140519d = 0L;
            this.f140386w = null;
        }
        invalidate();
    }

    public int getDrawWidth() {
        return (int) this.f140373g.width();
    }

    public ArrayList<Float> getSubProgress() {
        return this.f140388y;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        float f16 = this.f140378o;
        canvas.translate(f16, f16);
        RectF rectF = this.f140373g;
        canvas.rotate(180.0f, rectF.right / 2.0f, rectF.bottom / 2.0f);
        if (this.A) {
            float f17 = 0.0f;
            int i16 = 0;
            while (true) {
                ArrayList arrayList = this.f140388y;
                if (i16 >= arrayList.size()) {
                    break;
                }
                if (this.B && i16 == arrayList.size() - 1) {
                    canvas.drawArc(this.f140373g, ((f17 / this.f140382s) * 360.0f) + 90.0f, ((((Float) arrayList.get(i16)).floatValue() - f17) / this.f140382s) * 360.0f, false, this.f140376m);
                } else {
                    canvas.drawArc(this.f140373g, ((f17 / this.f140382s) * 360.0f) + 90.0f, ((((Float) arrayList.get(i16)).floatValue() - f17) / this.f140382s) * 360.0f, false, this.f140374h);
                }
                float fFloatValue = ((Float) arrayList.get(i16)).floatValue();
                RectF rectF2 = this.f140373g;
                float f18 = this.f140382s;
                canvas.drawArc(rectF2, (((fFloatValue - 0.85f) / f18) * 360.0f) + 90.0f, (0.85f / f18) * 360.0f, false, this.f140375i);
                i16++;
                f17 = fFloatValue;
            }
            int i17 = this.f140382s;
            if (i17 > 0) {
                float f19 = i17;
                canvas.drawArc(this.f140373g, ((f17 / f19) * 360.0f) + 90.0f, ((this.f140380q - f17) / f19) * 360.0f, false, this.f140374h);
            }
        } else {
            canvas.drawArc(this.f140373g, 90.0f, (this.f140380q / this.f140382s) * 360.0f, false, this.f140374h);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.C) {
            return;
        }
        this.C = true;
        float width = getWidth();
        float dimensionPixelSize = this.f140385v.getResources().getDimensionPixelSize(R.dimen.f37381a61);
        this.f140377n = dimensionPixelSize;
        this.f140378o = dimensionPixelSize / 2.0f;
        float f16 = this.f140378o;
        float f17 = width - f16;
        this.f140373g = new RectF(f16, f16, f17, f17);
        Paint paint = new Paint();
        this.f140374h = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f140374h.setStrokeWidth(this.f140377n);
        this.f140374h.setColor(this.f140370d);
        this.f140374h.setAlpha(this.f140379p);
        this.f140374h.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f140375i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f140375i.setStrokeWidth(this.f140377n);
        this.f140375i.setColor(this.f140371e);
        this.f140375i.setAlpha(this.f140379p);
        this.f140375i.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f140376m = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.f140376m.setStrokeWidth(this.f140377n);
        this.f140376m.setColor(this.f140372f);
        this.f140376m.setAntiAlias(true);
    }

    public void setCircularColor(int i16) {
        this.f140370d = i16;
        this.f140379p = 255;
        Paint paint = this.f140374h;
        if (paint == null || i16 == 0) {
            return;
        }
        paint.setColor(i16);
    }

    public void setDuration(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCircularProgressBar", "setDuration: %s", Integer.valueOf(i16));
        this.f140383t = i16;
    }

    public void setEnableSubProgress(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCircularProgressBar", "setEnableSubProgress: %s", Boolean.valueOf(z16));
        this.A = z16;
    }

    public void setInitProgress(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCircularProgressBar", "setInitProgress: %s, isStart: %s", Integer.valueOf(i16), Boolean.valueOf(this.f140384u));
        if (this.f140384u) {
            return;
        }
        this.f140381r = i16;
    }

    public void setMaxProgress(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCircularProgressBar", "setMaxProgress: %s", Integer.valueOf(i16));
        this.f140382s = i16;
    }

    public void setProgressCallback(x xVar) {
        this.f140387x = xVar;
    }

    public MMSightCircularProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140370d = Color.parseColor("#1AAD19");
        this.f140371e = Color.parseColor("#FFFFFF");
        this.f140372f = Color.parseColor("#FA5151");
        this.f140377n = 0.0f;
        this.f140378o = 0.0f;
        this.f140379p = ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS;
        this.f140380q = 0.0f;
        this.f140381r = 0;
        this.f140382s = 0;
        this.f140383t = 0;
        this.f140384u = false;
        this.f140388y = new ArrayList();
        this.f140389z = new ArrayList();
        this.A = false;
        this.B = false;
        this.C = false;
        this.f140385v = context;
    }
}
