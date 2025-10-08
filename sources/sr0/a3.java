package sr0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class a3 implements tr0.c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f358010a;

    /* renamed from: b, reason: collision with root package name */
    public final RectF f358011b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f358012c;

    /* renamed from: d, reason: collision with root package name */
    public final RectF f358013d;

    /* renamed from: e, reason: collision with root package name */
    public final float f358014e;

    /* renamed from: f, reason: collision with root package name */
    public final float f358015f;

    /* renamed from: g, reason: collision with root package name */
    public final float f358016g;

    /* renamed from: h, reason: collision with root package name */
    public final float f358017h;

    /* renamed from: i, reason: collision with root package name */
    public final float f358018i;

    /* renamed from: j, reason: collision with root package name */
    public final float f358019j;

    /* renamed from: k, reason: collision with root package name */
    public final int f358020k;

    /* renamed from: l, reason: collision with root package name */
    public final int f358021l;

    /* renamed from: m, reason: collision with root package name */
    public final VectorDrawable f358022m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f358023n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f358024o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f358025p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f358026q;

    /* renamed from: r, reason: collision with root package name */
    public di5.l f358027r;

    public a3(Context context, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        this.f358010a = z16;
        this.f358011b = new RectF();
        this.f358012c = new RectF();
        this.f358013d = new RectF();
        this.f358014e = js4.m.a(context).getDimensionPixelSize(R.dimen.ajn);
        this.f358015f = js4.m.a(context).getDimensionPixelSize(R.dimen.ajl);
        this.f358016g = js4.m.a(context).getDimensionPixelSize(R.dimen.ajm);
        this.f358017h = js4.m.a(context).getDimensionPixelSize(R.dimen.ajk);
        float dimensionPixelSize = js4.m.a(context).getDimensionPixelSize(R.dimen.al_);
        this.f358018i = js4.m.a(context).getDimensionPixelSize(R.dimen.al9);
        float dimensionPixelSize2 = js4.m.a(context).getDimensionPixelSize(R.dimen.ak_);
        float dimensionPixelSize3 = js4.m.a(context).getDimensionPixelSize(R.dimen.ak9);
        float dimensionPixelSize4 = js4.m.a(context).getDimensionPixelSize(R.dimen.ak8);
        this.f358019j = dimensionPixelSize4;
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{dimensionPixelSize2, dimensionPixelSize3}, 0.0f);
        int color = js4.m.a(context).getColor(R.color.ac8, null);
        int color2 = js4.m.a(context).getColor(R.color.f36236a22, null);
        this.f358020k = color2;
        this.f358021l = js4.m.a(context).getColor(R.color.f36233pp, null);
        int color3 = js4.m.a(context).getColor(R.color.acs, null);
        int color4 = js4.m.a(context).getColor(R.color.acp, null);
        int color5 = js4.m.a(context).getColor(R.color.f36233pp, null);
        Drawable drawable = js4.m.a(context).getDrawable(R.drawable.icon_mc_transition_change, null);
        this.f358022m = drawable instanceof VectorDrawable ? (VectorDrawable) drawable : null;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(dimensionPixelSize);
        paint.setColor(color3);
        this.f358023n = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(color);
        paint2.setShadowLayer(6.0f, 0.0f, 0.0f, color4);
        this.f358024o = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(color2);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeCap(Paint.Cap.BUTT);
        paint3.setStrokeWidth(dimensionPixelSize4);
        paint3.setPathEffect(dashPathEffect);
        this.f358025p = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(color5);
        paint4.setShadowLayer(6.0f, 0.0f, 0.0f, color4);
        this.f358026q = paint4;
    }

    public final void a(Canvas canvas, Paint paint) {
        RectF rectF = this.f358012c;
        float f16 = this.f358017h;
        canvas.drawRoundRect(rectF, f16, f16, paint);
        float f17 = this.f358014e;
        float f18 = this.f358016g;
        float f19 = 2;
        float f26 = (f17 - f18) / f19;
        float f27 = (this.f358015f - f18) / f19;
        VectorDrawable vectorDrawable = this.f358022m;
        if (vectorDrawable != null) {
            vectorDrawable.setBounds((int) (rectF.left + f26), (int) (rectF.top + f27), (int) (rectF.right - f26), (int) (rectF.bottom - f27));
        }
        if (vectorDrawable != null) {
            vectorDrawable.draw(canvas);
        }
    }

    public final void b(Canvas canvas, int i16) {
        RectF rectF = this.f358013d;
        float f16 = rectF.left;
        RectF rectF2 = this.f358012c;
        if (f16 >= rectF2.left || rectF.right <= rectF2.right) {
            return;
        }
        float fCenterY = rectF.centerY();
        Paint paint = this.f358025p;
        paint.setColor(i16);
        float f17 = rectF.left;
        float f18 = rectF2.left;
        float f19 = 2;
        float f26 = this.f358019j;
        canvas.drawLine(f17, fCenterY, f18 - (f26 / f19), fCenterY, paint);
        canvas.drawLine(rectF.right, fCenterY, rectF2.right + (f26 / f19), fCenterY, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    @Override // tr0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.graphics.Canvas r18, sr0.z2 r19) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sr0.a3.c(android.graphics.Canvas, sr0.z2):void");
    }
}
