package x41;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* loaded from: classes8.dex */
public class f implements Interpolator {

    /* renamed from: a */
    public final PointF f419970a;

    /* renamed from: b */
    public final PointF f419971b;

    /* renamed from: c */
    public final PointF f419972c;

    /* renamed from: d */
    public final PointF f419973d;

    /* renamed from: e */
    public final PointF f419974e;

    public f(g gVar, float f16, float f17, float f18, float f19) {
        PointF pointF = new PointF(f16, f17);
        PointF pointF2 = new PointF(f18, f19);
        new PointF();
        new PointF();
        this.f419972c = new PointF();
        this.f419973d = new PointF();
        this.f419974e = new PointF();
        float f26 = pointF.x;
        if (f26 < 0.0f || f26 > 1.0f) {
            throw new IllegalArgumentException("startX value must be in the range [0, 1]");
        }
        float f27 = pointF2.x;
        if (f27 < 0.0f || f27 > 1.0f) {
            throw new IllegalArgumentException("endX value must be in the range [0, 1]");
        }
        this.f419970a = pointF;
        this.f419971b = pointF2;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3;
        PointF pointF4;
        PointF pointF5;
        int i16 = 1;
        float f17 = f16;
        while (true) {
            pointF = this.f419972c;
            pointF2 = this.f419971b;
            pointF3 = this.f419973d;
            pointF4 = this.f419970a;
            pointF5 = this.f419974e;
            if (i16 >= 14) {
                break;
            }
            float f18 = pointF4.x * 3.0f;
            pointF5.x = f18;
            float f19 = ((pointF2.x - pointF4.x) * 3.0f) - f18;
            pointF3.x = f19;
            float f26 = (1.0f - pointF5.x) - f19;
            pointF.x = f26;
            float f27 = ((pointF5.x + ((pointF3.x + (f26 * f17)) * f17)) * f17) - f16;
            if (Math.abs(f27) < 0.001d) {
                break;
            }
            f17 -= f27 / (pointF5.x + (((pointF3.x * 2.0f) + ((pointF.x * 3.0f) * f17)) * f17));
            i16++;
        }
        float f28 = pointF4.y * 3.0f;
        pointF5.y = f28;
        float f29 = ((pointF2.y - pointF4.y) * 3.0f) - f28;
        pointF3.y = f29;
        float f36 = (1.0f - pointF5.y) - f29;
        pointF.y = f36;
        return f17 * (pointF5.y + ((pointF3.y + (f36 * f17)) * f17));
    }
}
