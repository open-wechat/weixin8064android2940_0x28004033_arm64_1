package com.tencent.mm.plugin.location.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import b13.c1;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class VolumeMeter extends ImageView implements Runnable {
    public final float A;
    public final Runnable B;

    /* renamed from: d, reason: collision with root package name */
    public boolean f136003d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f136004e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f136005f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f136006g;

    /* renamed from: h, reason: collision with root package name */
    public View f136007h;

    /* renamed from: i, reason: collision with root package name */
    public int f136008i;

    /* renamed from: m, reason: collision with root package name */
    public int f136009m;

    /* renamed from: n, reason: collision with root package name */
    public q3 f136010n;

    /* renamed from: o, reason: collision with root package name */
    public float f136011o;

    /* renamed from: p, reason: collision with root package name */
    public float f136012p;

    /* renamed from: q, reason: collision with root package name */
    public float f136013q;

    /* renamed from: r, reason: collision with root package name */
    public final int f136014r;

    /* renamed from: s, reason: collision with root package name */
    public final int f136015s;

    /* renamed from: t, reason: collision with root package name */
    public final float f136016t;

    /* renamed from: u, reason: collision with root package name */
    public final float f136017u;

    /* renamed from: v, reason: collision with root package name */
    public final int f136018v;

    /* renamed from: w, reason: collision with root package name */
    public float f136019w;

    /* renamed from: x, reason: collision with root package name */
    public float f136020x;

    /* renamed from: y, reason: collision with root package name */
    public float f136021y;

    /* renamed from: z, reason: collision with root package name */
    public final float f136022z;

    public VolumeMeter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f136003d = false;
        this.f136004e = false;
        this.f136008i = -1;
        this.f136009m = -1;
        this.f136010n = null;
        this.f136014r = -6751336;
        this.f136015s = 70;
        this.f136016t = 0.5f;
        this.f136017u = 0.001f;
        this.f136018v = 20;
        this.f136021y = 0.0f;
        this.f136022z = 40.0f;
        this.A = 30.0f;
        this.B = new c1(this);
        this.f136006g = context;
        this.f136005f = new Paint();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getWidth();
        getHeight();
        View view = this.f136007h;
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            if (iArr[0] != 0 && iArr[1] != 0) {
                int width = this.f136007h.getWidth();
                int height = this.f136007h.getHeight();
                if (width != 0 && height != 0) {
                    int i16 = width / 2;
                    this.f136008i = iArr[0] + i16;
                    this.f136009m = iArr[1] + (height / 2);
                    float f16 = i16;
                    this.f136020x = f16;
                    this.f136019w = f16 * 2.0f;
                }
            }
        }
        if (this.f136008i < 0 || this.f136009m < 0) {
            return;
        }
        this.f136005f.setColor(this.f136014r);
        this.f136005f.setAlpha(this.f136015s);
        float fD = j.d(this.f136006g, this.f136021y);
        float f17 = this.f136019w;
        if (fD > f17) {
            fD = f17;
        }
        float f18 = this.f136020x;
        if (fD < f18) {
            fD = f18;
        }
        canvas.drawCircle(this.f136008i, this.f136009m, fD, this.f136005f);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f136003d) {
            float f16 = this.f136013q;
            float f17 = this.f136012p;
            float f18 = this.f136011o;
            float f19 = this.f136017u;
            float f26 = this.f136016t;
            if (f17 > f18) {
                float f27 = (f17 - f18) / this.A;
                if (f27 > f26) {
                    f19 = f26;
                } else if (f27 >= f19) {
                    f19 = f27;
                }
                f16 += f19;
            } else if (f17 <= f18) {
                float f28 = (f18 - f17) / this.f136022z;
                if (f28 > f26) {
                    f19 = f26;
                } else if (f28 >= f19) {
                    f19 = f28;
                }
                f16 -= f19;
            }
            this.f136013q = f16;
            this.f136021y = ((float) ((Math.sqrt(f16) * 260.0d) - (this.f136013q * 130.0f))) / 1.5f;
            postInvalidate();
            this.f136010n.postDelayed(this, this.f136018v);
        }
    }

    public void setArchView(View view) {
        this.f136007h = view;
    }

    public void setVolume(float f16) {
        this.f136011o = this.f136012p;
        this.f136012p = f16;
    }

    public VolumeMeter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f136003d = false;
        this.f136004e = false;
        this.f136008i = -1;
        this.f136009m = -1;
        this.f136010n = null;
        this.f136014r = -6751336;
        this.f136015s = 70;
        this.f136016t = 0.5f;
        this.f136017u = 0.001f;
        this.f136018v = 20;
        this.f136021y = 0.0f;
        this.f136022z = 40.0f;
        this.A = 30.0f;
        this.B = new c1(this);
        this.f136006g = context;
        this.f136005f = new Paint();
    }
}
