package com.tencent.mm.plugin.location.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import b13.l;
import b13.m;
import b13.n;
import b13.o;
import c13.h;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;

/* loaded from: classes13.dex */
public class PoiPoint extends View {
    public final RectF A;
    public o B;
    public n C;

    /* renamed from: d, reason: collision with root package name */
    public Context f135959d;

    /* renamed from: e, reason: collision with root package name */
    public final h f135960e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f135961f;

    /* renamed from: g, reason: collision with root package name */
    public int f135962g;

    /* renamed from: h, reason: collision with root package name */
    public Paint f135963h;

    /* renamed from: i, reason: collision with root package name */
    public int f135964i;

    /* renamed from: m, reason: collision with root package name */
    public Paint f135965m;

    /* renamed from: n, reason: collision with root package name */
    public int f135966n;

    /* renamed from: o, reason: collision with root package name */
    public Paint f135967o;

    /* renamed from: p, reason: collision with root package name */
    public int f135968p;

    /* renamed from: q, reason: collision with root package name */
    public ValueAnimator f135969q;

    /* renamed from: r, reason: collision with root package name */
    public ValueAnimator f135970r;

    /* renamed from: s, reason: collision with root package name */
    public ValueAnimator f135971s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f135972t;

    /* renamed from: u, reason: collision with root package name */
    public double f135973u;

    /* renamed from: v, reason: collision with root package name */
    public double f135974v;

    /* renamed from: w, reason: collision with root package name */
    public int f135975w;

    /* renamed from: x, reason: collision with root package name */
    public int f135976x;

    /* renamed from: y, reason: collision with root package name */
    public float f135977y;

    /* renamed from: z, reason: collision with root package name */
    public int f135978z;

    public PoiPoint(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135972t = false;
        this.A = new RectF();
        this.B = o.SIT;
        a(context);
    }

    public final void a(Context context) {
        setLayerType(1, null);
        this.f135959d = context;
        Paint paint = new Paint(1);
        this.f135961f = paint;
        paint.setColor(-1);
        this.f135962g = lk.a(context, 12);
        Paint paint2 = new Paint(1);
        this.f135963h = paint2;
        paint2.setColor(context.getResources().getColor(R.color.aaq));
        int iA = lk.a(context, 8);
        int iA2 = lk.a(context, 16);
        this.f135964i = iA;
        Paint paint3 = new Paint(1);
        this.f135965m = paint3;
        paint3.setColor(-1);
        int iA3 = lk.a(context, 7);
        this.f135966n = 0;
        Paint paint4 = new Paint(1);
        this.f135967o = paint4;
        paint4.setColor(context.getResources().getColor(R.color.aaq));
        this.f135967o.setStrokeWidth(lk.a(context, 4));
        int iA4 = lk.a(context, 20);
        l lVar = new l(this);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iA, iA2);
        this.f135969q = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.f135969q.addUpdateListener(lVar);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, iA3);
        this.f135970r = valueAnimatorOfInt2;
        valueAnimatorOfInt2.setDuration(300L);
        this.f135970r.addUpdateListener(lVar);
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(0, iA4);
        this.f135971s = valueAnimatorOfInt3;
        valueAnimatorOfInt3.setDuration(300L);
        this.f135971s.addUpdateListener(lVar);
        this.f135971s.setStartDelay(100L);
        this.f135975w = lk.a(context, 1);
        this.f135976x = lk.a(context, 4);
        this.f135977y = lk.f(context) * 2.5f;
    }

    public void b(double d16, double d17, boolean z16) {
        if (this.f135972t) {
            return;
        }
        this.f135972t = true;
        this.f135973u = d16;
        this.f135974v = d17;
        this.f135960e.addPinView(this, d16, d17);
        this.f135960e.setMarkerClickListener(this, new m(this));
        if (z16) {
            c();
        }
    }

    public void c() {
        if (o.SIT == this.B) {
            this.B = o.STAND;
            this.f135969q.start();
            this.f135970r.start();
            this.f135971s.start();
        }
    }

    public double getLat() {
        return this.f135973u;
    }

    public double getLng() {
        return this.f135974v;
    }

    public int getPosition() {
        return this.f135978z;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        float height = (getHeight() - (getWidth() / 2)) - this.f135968p;
        if (o.SIT == this.B && 0.0f == this.f135969q.getAnimatedFraction()) {
            m2.j("MicroMsg.PoiPoint", "draw shade.", null);
            this.f135961f.setShadowLayer(lk.a(this.f135959d, 1), 0.0f, this.f135975w, this.f135959d.getResources().getColor(R.color.BW_0_Alpha_0_1));
        }
        float f16 = width;
        canvas.drawCircle(f16, height, this.f135962g, this.f135961f);
        canvas.drawCircle(f16, height, this.f135964i, this.f135963h);
        canvas.drawCircle(f16, height, this.f135966n, this.f135965m);
        RectF rectF = this.A;
        int i16 = this.f135976x;
        int i17 = this.f135964i;
        rectF.set(f16 - (i16 / 2.0f), (i17 + height) - this.f135977y, f16 + (i16 / 2.0f), height + i17 + this.f135968p);
        float f17 = this.f135977y;
        canvas.drawRoundRect(rectF, f17, f17, this.f135967o);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        setMeasuredDimension(lk.a(this.f135959d, 32), lk.a(this.f135959d, 52));
    }

    public void setOnPointClick(n nVar) {
        this.C = nVar;
    }

    public void setPosition(int i16) {
        this.f135978z = i16;
    }

    public PoiPoint(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f135972t = false;
        this.A = new RectF();
        this.B = o.SIT;
        a(context);
    }

    public PoiPoint(Context context, h hVar) {
        super(context);
        this.f135972t = false;
        this.A = new RectF();
        this.B = o.SIT;
        this.f135960e = hVar;
        a(context);
    }
}
