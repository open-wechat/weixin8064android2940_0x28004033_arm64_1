package com.tencent.mm.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class TabIconView extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f185507d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f185508e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f185509f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f185510g;

    /* renamed from: h, reason: collision with root package name */
    public Rect f185511h;

    /* renamed from: i, reason: collision with root package name */
    public Rect f185512i;

    /* renamed from: m, reason: collision with root package name */
    public Paint f185513m;

    /* renamed from: n, reason: collision with root package name */
    public Paint f185514n;

    /* renamed from: o, reason: collision with root package name */
    public int f185515o;

    /* renamed from: p, reason: collision with root package name */
    public float f185516p;

    /* renamed from: q, reason: collision with root package name */
    public final Context f185517q;

    public TabIconView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185515o = 0;
        this.f185516p = 1.1666666f;
        this.f185517q = context;
    }

    public void a(int i16, int i17, int i18, boolean z16) {
        if (z16) {
            this.f185516p *= 1.2f;
        }
        this.f185507d = com.tencent.mm.sdk.platformtools.x.Y(i16, this.f185516p);
        this.f185508e = com.tencent.mm.sdk.platformtools.x.Y(i18, this.f185516p);
        this.f185509f = com.tencent.mm.sdk.platformtools.x.Y(i17, this.f185516p);
        if (this.f185507d != null) {
            this.f185510g = new Rect(0, 0, this.f185507d.getWidth(), this.f185507d.getHeight());
        }
        if (this.f185508e != null) {
            this.f185511h = new Rect(0, 0, this.f185508e.getWidth(), this.f185508e.getHeight());
        }
        if (this.f185509f != null) {
            this.f185512i = new Rect(0, 0, this.f185509f.getWidth(), this.f185509f.getHeight());
        }
        this.f185513m = new Paint(1);
        Paint paint = new Paint(1);
        this.f185514n = paint;
        Context context = this.f185517q;
        paint.setColorFilter(new PorterDuffColorFilter(context.getResources().getColor(R.color.FG_0), PorterDuff.Mode.SRC_ATOP));
        this.f185513m.setColorFilter(new PorterDuffColorFilter(context.getResources().getColor(R.color.aaq), PorterDuff.Mode.SRC_ATOP));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.f185513m;
        if (paint == null) {
            return;
        }
        int i16 = this.f185515o;
        if (i16 < 128) {
            this.f185514n.setAlpha(255 - i16);
            canvas.drawBitmap(this.f185508e, (Rect) null, this.f185511h, this.f185514n);
            this.f185513m.setAlpha(this.f185515o);
            canvas.drawBitmap(this.f185509f, (Rect) null, this.f185512i, this.f185513m);
            return;
        }
        paint.setAlpha(255 - i16);
        canvas.drawBitmap(this.f185509f, (Rect) null, this.f185512i, this.f185513m);
        this.f185513m.setAlpha(this.f185515o);
        canvas.drawBitmap(this.f185507d, (Rect) null, this.f185510g, this.f185513m);
    }

    public void setFocusAlpha(int i16) {
        this.f185515o = i16;
        invalidate();
    }

    public TabIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185515o = 0;
        this.f185516p = 1.1666666f;
        this.f185517q = context;
    }
}
