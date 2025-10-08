package sr0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposePathEffect;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class i extends n {

    /* renamed from: d, reason: collision with root package name */
    public final RectF f358078d;

    /* renamed from: e, reason: collision with root package name */
    public final Path f358079e;

    /* renamed from: f, reason: collision with root package name */
    public final int f358080f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f358081g;

    /* renamed from: h, reason: collision with root package name */
    public final RectF f358082h;

    /* renamed from: i, reason: collision with root package name */
    public final int f358083i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f358084j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f358085k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f358086l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f358087m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f358088n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        oh5.g gVarA = oh5.h.a(new f(context));
        oh5.g gVarA2 = oh5.h.a(new g(context));
        oh5.g gVarA3 = oh5.h.a(new h(context));
        oh5.g gVarA4 = oh5.h.a(new e(context));
        this.f358078d = new RectF();
        this.f358079e = new Path();
        this.f358080f = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 8);
        this.f358081g = oh5.h.a(new a(context));
        int i16 = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 20);
        this.f358082h = new RectF(mq0.b.b(0, 0, i16, i16));
        this.f358083i = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 4);
        this.f358084j = oh5.h.a(new c(context));
        this.f358085k = oh5.h.a(new d(this));
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{((Number) ((oh5.n) gVarA).getValue()).floatValue(), ((Number) ((oh5.n) gVarA2).getValue()).floatValue()}, 0.0f);
        CornerPathEffect cornerPathEffect = new CornerPathEffect(a());
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(((Number) ((oh5.n) gVarA4).getValue()).intValue());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(((Number) ((oh5.n) gVarA3).getValue()).floatValue());
        paint.setPathEffect(new ComposePathEffect(dashPathEffect, cornerPathEffect));
        this.f358086l = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
        paint2.setAlpha(7);
        paint2.setStyle(Paint.Style.FILL);
        this.f358087m = paint2;
        this.f358088n = oh5.h.a(b.f358028d);
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        Rect rect = context.f358286e;
        float f16 = rect.bottom + this.f358126b;
        RectF rectF = this.f358078d;
        rectF.set(rect.left, f16, rect.right + 9999, this.f358125a + f16);
        y2 y2Var = y2.f358277d;
        mq0.h hVar = context.f358284c;
        hVar.getClass();
        ConcurrentHashMap concurrentHashMap = hVar.f306223e;
        RectF rectF2 = (RectF) concurrentHashMap.get(y2Var);
        if (rectF2 != null) {
            rectF2.set(rectF);
        } else {
            concurrentHashMap.put(y2Var, rectF);
        }
        Path path = this.f358079e;
        path.reset();
        path.addRect(rectF, Path.Direction.CW);
        canvas.drawRect(rectF, this.f358087m);
        canvas.drawPath(path, this.f358086l);
        RectF rectF3 = this.f358082h;
        int iCenterX = context.f358285d.centerX();
        int i16 = rect.left;
        if (iCenterX < i16) {
            iCenterX = i16;
        }
        rectF3.offsetTo(iCenterX + this.f358080f, rectF.centerY() - (rectF3.height() / 2));
        canvas.drawBitmap((Bitmap) ((oh5.n) this.f358081g).getValue(), (Rect) null, rectF3, (Paint) null);
        canvas.drawText((String) ((oh5.n) this.f358084j).getValue(), rectF3.right + this.f358083i, rectF3.centerY() - ((Rect) ((oh5.n) this.f358085k).getValue()).exactCenterY(), (TextPaint) ((oh5.n) this.f358088n).getValue());
    }
}
