package sr0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes12.dex */
public final class u1 implements tr0.c {

    /* renamed from: a, reason: collision with root package name */
    public MJID f358215a;

    /* renamed from: b, reason: collision with root package name */
    public final float f358216b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f358217c;

    /* renamed from: d, reason: collision with root package name */
    public final float f358218d;

    /* renamed from: e, reason: collision with root package name */
    public final float f358219e;

    /* renamed from: f, reason: collision with root package name */
    public final float f358220f;

    /* renamed from: g, reason: collision with root package name */
    public final int f358221g;

    /* renamed from: h, reason: collision with root package name */
    public final int f358222h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f358223i;

    /* renamed from: j, reason: collision with root package name */
    public final Paint f358224j;

    public u1(Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        this.f358216b = 0.1f;
        this.f358217c = new LinkedHashSet();
        float dimensionPixelSize = js4.m.a(context).getDimensionPixelSize(R.dimen.al7);
        this.f358218d = js4.m.a(context).getDimensionPixelSize(R.dimen.alg) / 2;
        float dimensionPixelSize2 = js4.m.a(context).getDimensionPixelSize(R.dimen.al8);
        this.f358219e = dimensionPixelSize2;
        this.f358220f = js4.m.a(context).getDimensionPixelSize(R.dimen.f37376al3);
        int color = js4.m.a(context).getColor(R.color.afp, null);
        this.f358221g = color;
        this.f358222h = js4.m.a(context).getColor(R.color.afo, null);
        int color2 = js4.m.a(context).getColor(R.color.afq, null);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dimensionPixelSize);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f358223i = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(color2);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dimensionPixelSize2);
        paint2.setStrokeCap(Paint.Cap.BUTT);
        this.f358224j = paint2;
    }

    @Override // tr0.c
    public void c(Canvas canvas, z2 context) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(context, "context");
        MJID mjid = this.f358215a;
        if (mjid == null) {
            return;
        }
        pq0.r rVarK = context.f358283b.K(mjid);
        pq0.f fVar = rVarK instanceof pq0.f ? (pq0.f) rVarK : null;
        if (fVar == null) {
            return;
        }
        mq0.h hVar = context.f358284c;
        boolean z16 = false;
        Rect rectB = hVar.b(mjid, false);
        Set set = this.f358217c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            float fPixelOffsetForTime = (float) hVar.f306222d.f306212s.pixelOffsetForTime((MJTime) it.next());
            Paint paint = this.f358223i;
            paint.setColor(this.f358221g);
            float f16 = hVar.f306222d.f306211r.f419669b;
            float f17 = this.f358220f;
            canvas.drawPoint(fPixelOffsetForTime, f16 - f17, paint);
            paint.setColor(this.f358222h);
            lq0.a aVar = fVar.f329814j;
            lq0.a aVar2 = lq0.a.f299241e;
            float f18 = this.f358216b;
            if (aVar == aVar2 && Math.abs(rectB.left - fPixelOffsetForTime) < f18) {
                canvas.drawPoint(fPixelOffsetForTime, hVar.f306222d.f306211r.f419669b - f17, paint);
            } else if (fVar.f329814j == lq0.a.f299242f && Math.abs(rectB.right - fPixelOffsetForTime) < f18) {
                canvas.drawPoint(fPixelOffsetForTime, hVar.f306222d.f306211r.f419669b - f17, paint);
            }
        }
        if (fVar.f329813i && fVar.f329815k == lq0.d.f299253f) {
            int iOrdinal = fVar.f329814j.ordinal();
            Paint paint2 = this.f358224j;
            float f19 = this.f358219e;
            if (iOrdinal == 1) {
                MJTime mJTimeH = fVar.h();
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it5 = set.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        } else if (((MJTime) it5.next()).equalsTo(mJTimeH)) {
                            z16 = true;
                            break;
                        }
                    }
                }
                if (z16) {
                    return;
                }
                int iOrdinal2 = fVar.f329817m.ordinal();
                float f26 = this.f358218d;
                if (iOrdinal2 == 1) {
                    float f27 = (rectB.left - f26) - (f19 / 2);
                    canvas.drawLine(f27, rectB.top, f27, rectB.bottom, paint2);
                    return;
                } else {
                    if (iOrdinal2 != 2) {
                        return;
                    }
                    float f28 = rectB.left + f26 + (f19 / 2);
                    canvas.drawLine(f28, rectB.top, f28, rectB.bottom, paint2);
                    return;
                }
            }
            if (iOrdinal != 2) {
                return;
            }
            MJTime endTime = fVar.i().getEndTime();
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it6 = set.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    } else if (((MJTime) it6.next()).equalsTo(endTime)) {
                        z16 = true;
                        break;
                    }
                }
            }
            if (z16) {
                return;
            }
            int iOrdinal3 = fVar.f329817m.ordinal();
            if (iOrdinal3 == 1) {
                float f29 = (f19 / 2) + rectB.right;
                canvas.drawLine(f29, rectB.top, f29, rectB.bottom, paint2);
            } else {
                if (iOrdinal3 != 2) {
                    return;
                }
                float f36 = rectB.right - (f19 / 2);
                canvas.drawLine(f36, rectB.top, f36, rectB.bottom, paint2);
            }
        }
    }
}
