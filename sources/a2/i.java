package a2;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes12.dex */
public final class i implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final Path f721a;

    /* renamed from: b, reason: collision with root package name */
    public final RectF f722b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f723c;

    /* renamed from: d, reason: collision with root package name */
    public final Matrix f724d;

    public i(Path internalPath) {
        kotlin.jvm.internal.o.g(internalPath, "internalPath");
        this.f721a = internalPath;
        this.f722b = new RectF();
        this.f723c = new float[8];
        this.f724d = new Matrix();
    }

    public void a(z1.i roundRect) {
        kotlin.jvm.internal.o.g(roundRect, "roundRect");
        RectF rectF = this.f722b;
        rectF.set(roundRect.f441017a, roundRect.f441018b, roundRect.f441019c, roundRect.f441020d);
        long j16 = roundRect.f441021e;
        float fB = z1.a.b(j16);
        float[] fArr = this.f723c;
        fArr[0] = fB;
        fArr[1] = z1.a.c(j16);
        long j17 = roundRect.f441022f;
        fArr[2] = z1.a.b(j17);
        fArr[3] = z1.a.c(j17);
        long j18 = roundRect.f441023g;
        fArr[4] = z1.a.b(j18);
        fArr[5] = z1.a.c(j18);
        long j19 = roundRect.f441024h;
        fArr[6] = z1.a.b(j19);
        fArr[7] = z1.a.c(j19);
        this.f721a.addRoundRect(rectF, fArr, Path.Direction.CCW);
    }

    public boolean b(p0 path1, p0 path2, int i16) {
        Path.Op op5;
        kotlin.jvm.internal.o.g(path1, "path1");
        kotlin.jvm.internal.o.g(path2, "path2");
        if (i16 == 0) {
            op5 = Path.Op.DIFFERENCE;
        } else {
            if (i16 == 1) {
                op5 = Path.Op.INTERSECT;
            } else {
                if (i16 == 4) {
                    op5 = Path.Op.REVERSE_DIFFERENCE;
                } else {
                    op5 = i16 == 2 ? Path.Op.UNION : Path.Op.XOR;
                }
            }
        }
        if (!(path1 instanceof i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        i iVar = (i) path1;
        if (path2 instanceof i) {
            return this.f721a.op(iVar.f721a, ((i) path2).f721a, op5);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public void c() {
        this.f721a.reset();
    }
}
