package sr0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class y implements tr0.c {

    /* renamed from: a, reason: collision with root package name */
    public di5.a f358254a;

    /* renamed from: b, reason: collision with root package name */
    public final float f358255b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f358256c;

    public y(Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        float dimensionPixelSize = js4.m.a(context).getDimensionPixelSize(R.dimen.f37378al5);
        this.f358255b = js4.m.a(context).getDimensionPixelSize(R.dimen.f37377al4);
        int color = js4.m.a(context).getColor(R.color.ac8, null);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dimensionPixelSize);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f358256c = paint;
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        di5.a aVar = this.f358254a;
        if ((aVar == null || ((Boolean) aVar.invoke()).booleanValue()) ? false : true) {
            return;
        }
        mq0.h hVar = context.f358284c;
        mq0.f fVar = hVar.f306222d;
        x3.d dVar = fVar.f306211r;
        float f16 = (float) (dVar.f419668a + hVar.f306224f);
        int i16 = dVar.f419669b;
        int i17 = fVar.f306213t + i16;
        float f17 = this.f358255b;
        canvas.drawLine(f16, i16 - f17, f16, i17 + f17, this.f358256c);
    }
}
