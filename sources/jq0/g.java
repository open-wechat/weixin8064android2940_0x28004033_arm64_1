package jq0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import ao0.h0;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class g extends s {

    /* renamed from: b, reason: collision with root package name */
    public final PointF f282041b;

    /* renamed from: c, reason: collision with root package name */
    public final PointF f282042c;

    /* renamed from: d, reason: collision with root package name */
    public Float f282043d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f282044e;

    /* renamed from: f, reason: collision with root package name */
    public final int f282045f;

    /* renamed from: g, reason: collision with root package name */
    public final int f282046g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f282047h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f282048i;

    /* renamed from: j, reason: collision with root package name */
    public final int f282049j;

    /* renamed from: k, reason: collision with root package name */
    public long f282050k;

    /* renamed from: l, reason: collision with root package name */
    public final PointF f282051l;

    /* renamed from: m, reason: collision with root package name */
    public final ao0.s f282052m;

    /* renamed from: n, reason: collision with root package name */
    public final ao0.s f282053n;

    /* renamed from: o, reason: collision with root package name */
    public final h0 f282054o;

    /* renamed from: p, reason: collision with root package name */
    public c f282055p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, r drawerAction) throws Resources.NotFoundException {
        super(drawerAction);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(drawerAction, "drawerAction");
        this.f282041b = new PointF();
        this.f282042c = new PointF(1.0f, 1.0f);
        int color = js4.m.a(context).getColor(R.color.f36233pp, null);
        this.f282045f = color;
        this.f282046g = js4.m.a(context).getColor(R.color.ac8, null);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(js4.m.a(context).getColor(R.color.f35342m, null));
        paint.setStrokeWidth(js4.m.a(context).getDimension(R.dimen.f36457bh));
        this.f282047h = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(color);
        paint2.setStrokeWidth(js4.m.a(context).getDimension(R.dimen.f36457bh));
        this.f282048i = paint2;
        this.f282049j = js4.m.a(context).getDimensionPixelSize(R.dimen.f36535df);
        this.f282051l = new PointF();
        this.f282052m = new ao0.s(30.0f, 0.0f);
        this.f282053n = new ao0.s(30.0f, 0.0f);
        this.f282054o = new h0(0.1f, 1.0f, 1.0f);
        this.f282055p = c.f282036e;
    }

    public static final void d(g gVar) {
        gVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - gVar.f282050k >= 200) {
            gVar.f282050k = jCurrentTimeMillis;
            ((l) gVar.f282088a).f282070a.f282072a.performHapticFeedback(0, 2);
        }
    }

    @Override // jq0.s
    public void a() {
        this.f282054o.d();
        this.f282053n.d();
        this.f282052m.d();
        ((l) this.f282088a).a();
    }

    @Override // jq0.s
    public void b(Canvas canvas, int i16, int i17) {
        int i18;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Float f16 = this.f282043d;
        if (!this.f282044e || f16 == null) {
            return;
        }
        float f17 = i16;
        float f18 = i17;
        boolean z16 = f16.floatValue() > f17 / f18;
        float fFloatValue = z16 ? f17 : f16.floatValue() * f18;
        float fFloatValue2 = z16 ? f17 / f16.floatValue() : f18;
        float f19 = 2;
        float f26 = f17 / f19;
        float f27 = f18 / f19;
        PointF pointF = this.f282041b;
        float f28 = pointF.x * f17;
        float f29 = pointF.y * f18;
        int iOrdinal = this.f282055p.ordinal();
        Paint paint = this.f282048i;
        if (iOrdinal == 0) {
            paint.setColor(this.f282046g);
        } else if (iOrdinal == 1) {
            paint.setColor(this.f282045f);
        }
        PointF pointF2 = this.f282042c;
        float f36 = pointF2.x;
        float f37 = pointF2.y;
        canvas.drawRect(f28 - ((fFloatValue * f36) / f19), f29 - ((fFloatValue2 * f37) / f19), f28 + ((fFloatValue * f36) / f19), ((fFloatValue2 * f37) / f19) + f29, paint);
        boolean z17 = this.f282052m.f8227e;
        ao0.s sVar = this.f282053n;
        if (z17 || sVar.f8227e) {
            Paint paint2 = this.f282047h;
            int i19 = this.f282049j;
            if (z17) {
                i18 = i19;
                canvas.drawLine(f26, 0.0f, f26, 0.0f + i19, paint2);
                canvas.drawLine(f26, f18 - i18, f26, f18, paint2);
            } else {
                i18 = i19;
            }
            if (sVar.f8227e) {
                canvas.drawLine(0.0f, f27, i18 + 0.0f, f27, paint2);
                canvas.drawLine(f17 - i18, f27, f17, f27, paint2);
            }
        }
    }

    public final void e(PointF position) {
        kotlin.jvm.internal.o.g(position, "position");
        this.f282041b.set(position.x, position.y);
        ((l) this.f282088a).a();
    }

    public final void f(PointF scale) {
        kotlin.jvm.internal.o.g(scale, "scale");
        this.f282042c.set(scale.x, scale.y);
        ((l) this.f282088a).a();
    }
}
