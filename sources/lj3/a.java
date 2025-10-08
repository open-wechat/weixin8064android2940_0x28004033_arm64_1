package lj3;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import kotlin.jvm.internal.o;
import wq4.ne0;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a */
    public final Matrix f298357a;

    /* renamed from: b */
    public long f298358b;

    /* renamed from: c */
    public ne0 f298359c;

    /* renamed from: d */
    public long f298360d;

    public a(Matrix matrix) {
        o.g(matrix, "matrix");
        this.f298357a = matrix;
    }

    public long a(long j16) {
        while (true) {
            long j17 = this.f298358b;
            if (j17 > j16) {
                long j18 = j17 - j16;
                this.f298358b = j18;
                return j18;
            }
            this.f298358b = j17 + e();
        }
    }

    public abstract void b();

    public abstract void c(Canvas canvas, Paint paint);

    public abstract void d();

    public abstract long e();

    public void f(long j16) {
        this.f298360d = j16;
    }

    public final boolean g() {
        ne0 ne0Var = this.f298359c;
        if (ne0Var == null) {
            return true;
        }
        long j16 = this.f298360d;
        return j16 >= ne0Var.f405607d && j16 <= ne0Var.f405608e;
    }
}
