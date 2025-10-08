package com.tencent.mm.plugin.webview.ui.tools.bag;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class WebViewBagBgView extends View {

    /* renamed from: d, reason: collision with root package name */
    public int f173926d;

    /* renamed from: e, reason: collision with root package name */
    public int f173927e;

    /* renamed from: f, reason: collision with root package name */
    public float f173928f;

    /* renamed from: g, reason: collision with root package name */
    public int f173929g;

    /* renamed from: h, reason: collision with root package name */
    public int f173930h;

    /* renamed from: i, reason: collision with root package name */
    public long f173931i;

    /* renamed from: m, reason: collision with root package name */
    public float f173932m;

    /* renamed from: n, reason: collision with root package name */
    public float f173933n;

    /* renamed from: o, reason: collision with root package name */
    public int f173934o;

    /* renamed from: p, reason: collision with root package name */
    public int f173935p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f173936q;

    /* renamed from: r, reason: collision with root package name */
    public Paint f173937r;

    /* renamed from: s, reason: collision with root package name */
    public RectF f173938s;

    public WebViewBagBgView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f173926d = -7829368;
        this.f173927e = -65536;
        this.f173928f = 0.0f;
        Paint paint = new Paint();
        this.f173937r = paint;
        paint.setAntiAlias(true);
        this.f173935p = -1;
    }

    public final void a(long j16) {
        int i16 = this.f173935p;
        if (i16 < 0) {
            m2.j("MicroMsg.WebViewBagBgView", "doUpdateAngryInfo not measured, mDiameter:%d", Integer.valueOf(i16));
            return;
        }
        float f16 = (i16 * 2) / (this.f173930h / this.f173929g);
        this.f173928f = f16;
        if (j16 - this.f173931i <= 0) {
            this.f173932m = i16;
        } else {
            float f17 = i16 - ((((int) ((j16 - r4) / r3)) + 1) * f16);
            this.f173932m = f17;
            int i17 = this.f173934o;
            if (f17 < (-i17)) {
                f17 = -i17;
            }
            this.f173932m = f17;
        }
        float f18 = this.f173932m;
        float f19 = i16 - f18;
        int i18 = this.f173934o;
        this.f173933n = f19 < ((float) i18) ? i16 : i18 + f18;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f16 = this.f173933n;
        float f17 = this.f173932m;
        if (f16 == f17) {
            this.f173932m = f17 - 0.001f;
        }
        this.f173937r.setShader(new LinearGradient(0.0f, this.f173932m, 0.0f, this.f173933n, new int[]{this.f173926d, this.f173927e}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawOval(this.f173938s, this.f173937r);
        if (!this.f173936q || this.f173933n <= 0.0f) {
            return;
        }
        float f18 = this.f173932m - this.f173928f;
        this.f173932m = f18;
        int i16 = this.f173934o;
        if (f18 < (-i16)) {
            f18 = -i16;
        }
        this.f173932m = f18;
        int i17 = this.f173935p;
        this.f173933n = ((float) i17) - f18 < ((float) i16) ? i17 : f18 + i16;
        postInvalidateDelayed(this.f173929g);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f173935p = View.MeasureSpec.getSize(i16);
        int i18 = this.f173935p;
        this.f173938s = new RectF(0.0f, 0.0f, i18, i18);
        this.f173934o = this.f173935p / 2;
        a(System.currentTimeMillis());
    }

    public void setAngryColor(int i16) {
        this.f173927e = i16;
    }

    public void setStartColor(int i16) {
        this.f173926d = i16;
    }
}
