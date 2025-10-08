package jq0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class b extends s {

    /* renamed from: b, reason: collision with root package name */
    public final int f282024b;

    /* renamed from: c, reason: collision with root package name */
    public final int f282025c;

    /* renamed from: d, reason: collision with root package name */
    public float f282026d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f282027e;

    /* renamed from: f, reason: collision with root package name */
    public final RectF f282028f;

    /* renamed from: g, reason: collision with root package name */
    public float f282029g;

    /* renamed from: h, reason: collision with root package name */
    public float f282030h;

    /* renamed from: i, reason: collision with root package name */
    public a f282031i;

    /* renamed from: j, reason: collision with root package name */
    public final Paint f282032j;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f282033k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f282034l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, r action) throws Resources.NotFoundException {
        super(action);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(action, "action");
        this.f282024b = js4.m.a(context).getDimensionPixelOffset(R.dimen.f36518cz);
        this.f282025c = js4.m.a(context).getDimensionPixelOffset(R.dimen.f36518cz);
        int dimensionPixelSize = js4.m.a(context).getDimensionPixelSize(R.dimen.f36459bj);
        int color = js4.m.a(context).getColor(R.color.f36264ad5, null);
        this.f282026d = 0.5625f;
        this.f282027e = new RectF();
        this.f282028f = new RectF();
        this.f282031i = a.f282022e;
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL);
        this.f282032j = paint;
        Paint paint2 = new Paint();
        paint2.setColor(js4.m.a(context).getColor(R.color.afm, null));
        paint2.setStyle(Paint.Style.FILL);
        this.f282033k = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(js4.m.a(context).getColor(R.color.ac8, null));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeCap(Paint.Cap.BUTT);
        paint3.setStrokeWidth(dimensionPixelSize);
        this.f282034l = paint3;
    }

    @Override // jq0.s
    public void a() {
    }

    @Override // jq0.s
    public void b(Canvas canvas, int i16, int i17) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        if (this.f282031i == a.f282022e) {
            return;
        }
        RectF rectF = this.f282028f;
        float f16 = rectF.left;
        float f17 = this.f282030h + 0.0f;
        Paint paint = this.f282032j;
        canvas.drawRect(0.0f, 0.0f, f16, f17, paint);
        canvas.drawRect(rectF.left, 0.0f, rectF.right, rectF.top, paint);
        canvas.drawRect(rectF.left, rectF.bottom, rectF.right, this.f282030h + 0.0f, paint);
        canvas.drawRect(rectF.right, 0.0f, this.f282029g + 0.0f, this.f282030h + 0.0f, paint);
        float f18 = this.f282029g;
        RectF rectF2 = this.f282027e;
        float f19 = rectF2.top;
        Paint paint2 = this.f282033k;
        canvas.drawRect(0.0f, 0.0f, f18, f19, paint2);
        canvas.drawRect(0.0f, rectF2.top, rectF2.left, rectF2.bottom, paint2);
        canvas.drawRect(0.0f, rectF2.bottom, this.f282029g, this.f282030h, paint2);
        canvas.drawRect(rectF2.right, rectF2.top, this.f282029g, rectF2.bottom, paint2);
        canvas.drawRect(rectF2, this.f282034l);
    }

    @Override // jq0.s
    public void c(boolean z16, int i16, int i17, int i18, int i19) {
        this.f282029g = i18 - i16;
        this.f282030h = i19 - i17;
    }
}
