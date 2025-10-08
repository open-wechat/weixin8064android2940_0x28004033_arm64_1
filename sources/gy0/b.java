package gy0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.VelocityTracker;
import android.view.animation.Interpolator;
import com.tencent.wcdb.core.Database;

/* loaded from: classes14.dex */
public abstract class b {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public VelocityTracker E;
    public float F;
    public float G;
    public float H;
    public float I;

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f257003a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    public final Paint f257004b = new Paint(1);

    /* renamed from: c, reason: collision with root package name */
    public Rect f257005c;

    /* renamed from: d, reason: collision with root package name */
    public long f257006d;

    /* renamed from: e, reason: collision with root package name */
    public float f257007e;

    /* renamed from: f, reason: collision with root package name */
    public float f257008f;

    /* renamed from: g, reason: collision with root package name */
    public float f257009g;

    /* renamed from: h, reason: collision with root package name */
    public float f257010h;

    /* renamed from: i, reason: collision with root package name */
    public float f257011i;

    /* renamed from: j, reason: collision with root package name */
    public float f257012j;

    /* renamed from: k, reason: collision with root package name */
    public Float f257013k;

    /* renamed from: l, reason: collision with root package name */
    public Float f257014l;

    /* renamed from: m, reason: collision with root package name */
    public Long f257015m;

    /* renamed from: n, reason: collision with root package name */
    public Long f257016n;

    /* renamed from: o, reason: collision with root package name */
    public float f257017o;

    /* renamed from: p, reason: collision with root package name */
    public float f257018p;

    /* renamed from: q, reason: collision with root package name */
    public float f257019q;

    /* renamed from: r, reason: collision with root package name */
    public Float f257020r;

    /* renamed from: s, reason: collision with root package name */
    public Long f257021s;

    /* renamed from: t, reason: collision with root package name */
    public long f257022t;

    /* renamed from: u, reason: collision with root package name */
    public Interpolator f257023u;

    /* renamed from: v, reason: collision with root package name */
    public float f257024v;

    /* renamed from: w, reason: collision with root package name */
    public float f257025w;

    /* renamed from: x, reason: collision with root package name */
    public float f257026x;

    /* renamed from: y, reason: collision with root package name */
    public float f257027y;

    /* renamed from: z, reason: collision with root package name */
    public float f257028z;

    public static long a(float f16, float f17, float f18, Long l16, Float f19, int i16, int i17) {
        if (f18 == 0.0f) {
            if (l16 != null) {
                f17 = f19.floatValue();
            }
            if (f17 > 0.0f) {
                i16 = i17;
            }
            if (f17 == 0.0f) {
                return Database.DictDefaultMatchValue;
            }
            double d16 = (i16 - f16) / f17;
            return d16 > 0.0d ? (long) d16 : Database.DictDefaultMatchValue;
        }
        if (f18 > 0.0f) {
            i16 = i17;
        }
        if (l16 != null && l16.longValue() >= 0) {
            double dLongValue = ((((i16 - f16) - (f17 * l16.longValue())) - (((f18 * 0.5d) * l16.longValue()) * l16.longValue())) + (f19.floatValue() * l16.longValue())) / f19.floatValue();
            return dLongValue > 0.0d ? (long) dLongValue : Database.DictDefaultMatchValue;
        }
        float f26 = 2.0f * f18;
        double dSqrt = Math.sqrt(((i16 * f26) - (f26 * f16)) + (f17 * f17));
        double d17 = f17;
        double d18 = f18;
        double d19 = ((-dSqrt) - d17) / d18;
        if (d19 > 0.0d) {
            return (long) d19;
        }
        double d26 = (dSqrt - d17) / d18;
        return d26 > 0.0d ? (long) d26 : Database.DictDefaultMatchValue;
    }

    public static Long c(Float f16, float f17, float f18) {
        if (f16 != null) {
            if (f18 != 0.0f) {
                long jFloatValue = (long) ((f16.floatValue() - f17) / f18);
                return Long.valueOf(jFloatValue > 0 ? jFloatValue : 0L);
            }
            if (f16.floatValue() < f17) {
                return 0L;
            }
        }
        return null;
    }

    public final float b(long j16, float f16, float f17, float f18, Long l16, Float f19) {
        if (l16 != null && j16 >= l16.longValue()) {
            return f16 + (f17 * l16.longValue()) + (f18 * 0.5f * l16.longValue() * l16.longValue()) + ((j16 - l16.longValue()) * f19.floatValue());
        }
        float f26 = j16;
        return f16 + (f17 * f26) + (f18 * 0.5f * f26 * f26);
    }

    public final void d(Canvas canvas, float f16, float f17, float f18, float f19) {
        canvas.save();
        canvas.clipRect(this.f257005c);
        Matrix matrix = this.f257003a;
        matrix.reset();
        Paint paint = this.f257004b;
        paint.setAlpha(this.A);
        e(canvas, matrix, paint, f16, f17, f18, f19);
        canvas.restore();
    }

    public abstract void e(Canvas canvas, Matrix matrix, Paint paint, float f16, float f17, float f18, float f19);

    public abstract int f();

    public abstract int g();

    public void h(Rect rect) {
        this.f257005c = rect;
        this.f257015m = c(this.f257013k, this.f257009g, this.f257011i);
        this.f257016n = c(this.f257014l, this.f257010h, this.f257012j);
        this.f257021s = c(this.f257020r, this.f257018p, this.f257019q);
        if (this.f257024v == 0.0f) {
            long j16 = this.f257022t;
            this.f257024v = j16 >= 0 ? j16 : 9.223372E18f;
            this.f257024v = Math.min(a(this.f257007e, this.f257009g, this.f257011i, this.f257015m, this.f257013k, rect.left - g(), rect.right), this.f257024v);
            this.f257024v = Math.min(a(this.f257008f, this.f257010h, this.f257012j, this.f257016n, this.f257014l, rect.top - f(), rect.bottom), this.f257024v);
        }
        this.f257004b.setAlpha(this.A);
    }

    public void i() {
        this.f257006d = 0L;
        this.f257008f = 0.0f;
        this.f257007e = 0.0f;
        this.f257010h = 0.0f;
        this.f257009g = 0.0f;
        this.f257012j = 0.0f;
        this.f257011i = 0.0f;
        this.f257014l = null;
        this.f257013k = null;
        this.f257016n = null;
        this.f257015m = null;
        this.f257017o = 0.0f;
        this.f257018p = 0.0f;
        this.f257019q = 0.0f;
        this.f257020r = null;
        this.f257021s = null;
        this.f257022t = 0L;
        this.f257024v = 0.0f;
        this.f257025w = 0.0f;
        this.f257023u = null;
        this.f257027y = 0.0f;
        this.f257026x = 0.0f;
        this.f257028z = 0.0f;
        this.A = 255;
        this.B = false;
        this.C = false;
    }
}
