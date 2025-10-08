package com.tencent.mm.ui.tools;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes13.dex */
public class CropImageView extends ImageView {
    public static final /* synthetic */ int F = 0;
    public h2 A;
    public boolean B;
    public final View.OnTouchListener C;
    public boolean D;
    public Drawable E;

    /* renamed from: d, reason: collision with root package name */
    public boolean f196789d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f196790e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f196791f;

    /* renamed from: g, reason: collision with root package name */
    public float f196792g;

    /* renamed from: h, reason: collision with root package name */
    public float f196793h;

    /* renamed from: i, reason: collision with root package name */
    public float f196794i;

    /* renamed from: m, reason: collision with root package name */
    public float f196795m;

    /* renamed from: n, reason: collision with root package name */
    public final PointF f196796n;

    /* renamed from: o, reason: collision with root package name */
    public float f196797o;

    /* renamed from: p, reason: collision with root package name */
    public float f196798p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f196799q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f196800r;

    /* renamed from: s, reason: collision with root package name */
    public float f196801s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f196802t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f196803u;

    /* renamed from: v, reason: collision with root package name */
    public de5.c f196804v;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f196805w;

    /* renamed from: x, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f196806x;

    /* renamed from: y, reason: collision with root package name */
    public long f196807y;

    /* renamed from: z, reason: collision with root package name */
    public int f196808z;

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196789d = true;
        this.f196791f = false;
        this.f196796n = new PointF();
        this.f196797o = 0.0f;
        this.f196798p = 0.0f;
        this.f196799q = false;
        this.f196800r = false;
        this.f196801s = 1.0f;
        this.f196802t = false;
        this.f196803u = false;
        this.f196804v = null;
        this.f196805w = new d2(this);
        this.f196806x = new e2(this);
        this.f196808z = 0;
        this.B = true;
        g2 g2Var = new g2(this);
        this.C = g2Var;
        this.D = false;
        setOnTouchListener(g2Var);
    }

    public void a() {
        float f16 = this.f196801s * 1.0666f;
        this.f196801s = f16;
        if (this.f196789d && 4.0f < f16) {
            this.f196801s = 4.0f;
            return;
        }
        PointF pointF = this.f196796n;
        float f17 = pointF.x;
        float f18 = pointF.y;
        float[] fArr = {f17, f18};
        float[] fArr2 = {f17, f18};
        getImageMatrix().mapPoints(fArr2);
        getImageMatrix().postScale(1.0666f, 1.0666f);
        getImageMatrix().mapPoints(fArr);
        getImageMatrix().postTranslate((fArr2[0] - fArr[0]) / 2.0f, (fArr2[1] - fArr[1]) / 2.0f);
        setImageBitmap(this.f196790e);
        invalidate();
    }

    public void b() {
        float f16 = this.f196801s * 0.9375f;
        this.f196801s = f16;
        if (0.4f > f16) {
            this.f196801s = 0.4f;
            return;
        }
        PointF pointF = this.f196796n;
        float f17 = pointF.x;
        float f18 = pointF.y;
        float[] fArr = {f17, f18};
        float[] fArr2 = {f17, f18};
        getImageMatrix().mapPoints(fArr2);
        getImageMatrix().postScale(0.9375f, 0.9375f);
        getImageMatrix().mapPoints(fArr);
        getImageMatrix().postTranslate((fArr2[0] - fArr[0]) / 2.0f, (fArr2[1] - fArr[1]) / 2.0f);
        setImageBitmap(this.f196790e);
        invalidate();
    }

    public Bitmap getBmp() {
        return this.f196790e;
    }

    public int getGifHeight() {
        Drawable drawable;
        return (!this.D || (drawable = this.E) == null) ? getHeight() : drawable.getIntrinsicHeight();
    }

    public int getGifWidth() {
        Drawable drawable;
        return (!this.D || (drawable = this.E) == null) ? getWidth() : drawable.getIntrinsicWidth();
    }

    public int getRotateCount() {
        return this.f196808z;
    }

    public void setEnableOprate(boolean z16) {
        this.B = z16;
    }

    public void setGifPath(String str) {
        try {
            this.D = true;
            Drawable drawableA = y05.g.a(str, str);
            this.E = drawableA;
            setImageDrawable(drawableA);
        } catch (Exception unused) {
            this.D = false;
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.D = false;
        this.f196790e = bitmap;
        PointF pointF = this.f196796n;
        if (pointF != null && bitmap != null) {
            pointF.set(bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        }
        super.setImageBitmap(bitmap);
    }

    public void setLimitZoomIn(boolean z16) {
        this.f196789d = z16;
    }

    public void setOnShortClick(h2 h2Var) {
        this.A = h2Var;
    }
}
