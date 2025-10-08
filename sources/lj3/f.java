package lj3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import ph5.n0;
import wq4.i34;

/* loaded from: classes10.dex */
public final class f extends h {
    public long A;

    /* renamed from: z, reason: collision with root package name */
    public final long f298375z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(List lyricsBitmaps, Matrix matrix, long j16) {
        super(lyricsBitmaps, matrix);
        o.g(lyricsBitmaps, "lyricsBitmaps");
        o.g(matrix, "matrix");
        this.f298375z = j16;
    }

    @Override // lj3.h, lj3.a
    public void c(Canvas canvas, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        canvas.save();
        g gVar = (g) n0.Y(this.f298378e, this.f298379f);
        Bitmap bitmap = gVar != null ? gVar.f298377b : null;
        if (bitmap != null) {
            k();
            i();
            paint.setAlpha(this.f298382i);
            canvas.concat(this.f298357a);
            h(canvas);
            canvas.drawBitmap(bitmap, 0.0f, this.f298393t, paint);
            paint.setAlpha(255);
        }
        canvas.restore();
    }

    @Override // lj3.a
    public void f(long j16) {
        this.A = j16;
        while (true) {
            long j17 = this.A;
            long j18 = this.f298375z;
            long j19 = this.f298387n;
            List list = this.f298378e;
            if (j17 <= (j18 > 0 ? j18 : ((g) n0.g0(list)).f298376a.f401312e + j19)) {
                this.f298360d = j16;
                return;
            }
            long j26 = this.A;
            if (j18 <= 0) {
                j18 = ((g) n0.g0(list)).f298376a.f401312e + j19;
            }
            this.A = j26 - j18;
        }
    }

    @Override // lj3.h
    public void h(Canvas canvas) {
        int i16;
        o.g(canvas, "canvas");
        List list = this.f298378e;
        if (!list.isEmpty()) {
            long j16 = this.f298381h;
            RectF[] rectFArr = this.f298396w;
            if (j16 == 0 || this.A - j16 > this.f298385l) {
                this.f298381h = this.A;
                int length = rectFArr.length;
                float f16 = 0.0f;
                int i17 = 0;
                int i18 = 0;
                while (i17 < length) {
                    RectF rectF = rectFArr[i17];
                    int i19 = i18 + 1;
                    float fHeight = rectF.height();
                    int i26 = this.f298391r;
                    float f17 = i26;
                    float f18 = this.f298390q;
                    float[] fArr = this.f298397x;
                    if (fHeight <= f17) {
                        i16 = i18;
                        fArr[i16] = (float) (f18 * Math.random());
                    } else {
                        i16 = i18;
                        if (fHeight >= fArr[i16]) {
                            fArr[i16] = i26;
                        }
                    }
                    float fMin = fHeight <= fArr[i16] ? Math.min(fHeight + this.f298394u, f18) : Math.max(fHeight - this.f298395v, i26);
                    float f19 = this.f298392s;
                    float f26 = 2;
                    float f27 = fMin / f26;
                    rectF.set(f16 + f19, (f18 / f26) - f27, f16 + f19 + this.f298389p, (f18 / f26) + f27);
                    f16 = rectF.right;
                    i17++;
                    i18 = i19;
                }
            }
            j(((g) list.get(0)).f298376a.f401312e);
            Paint paint = this.f298398y;
            paint.setAlpha(this.f298383j);
            for (RectF rectF2 : rectFArr) {
                canvas.drawRect(rectF2, paint);
            }
        }
    }

    @Override // lj3.h
    public void i() {
        i34 i34Var;
        int i16 = this.f298379f;
        List list = this.f298378e;
        if (i16 < list.size()) {
            long j16 = ((g) list.get(this.f298379f)).f298376a.f401312e;
            g gVar = (g) n0.Y(list, this.f298379f + 1);
            long j17 = (gVar == null || (i34Var = gVar.f298376a) == null) ? ((g) list.get(this.f298379f)).f298376a.f401312e + this.f298387n : i34Var.f401312e;
            long j18 = this.A;
            long j19 = j18 - j16;
            long j26 = this.f298386m;
            if (0 <= j19 && j19 <= j26) {
                this.f298382i = (int) ((255 * (j18 - j16)) / j26);
                return;
            }
            long j27 = j17 - j18;
            if (0 <= j27 && j27 <= j26) {
                this.f298382i = (int) (255 * ((j17 - j18) / j26));
            } else if (j18 - j16 <= j26 || j17 - j18 <= j26) {
                this.f298382i = 0;
            } else {
                this.f298382i = 255;
            }
        }
    }

    @Override // lj3.h
    public void j(long j16) {
        if (this.f298383j < 255) {
            long j17 = this.f298360d - j16;
            boolean z16 = false;
            long j18 = this.f298386m;
            if (0 <= j17 && j17 <= j18) {
                z16 = true;
            }
            if (z16) {
                this.f298383j = (int) ((255 * (this.A - j16)) / j18);
            } else if (this.A - j16 > j18) {
                this.f298383j = 255;
            }
        }
    }

    @Override // lj3.h
    public void k() {
        int iNextIndex;
        List list = this.f298378e;
        if (list.isEmpty()) {
            return;
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else {
                if (this.A >= ((g) listIterator.previous()).f298376a.f401312e) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        this.f298379f = Math.max(0, iNextIndex);
    }
}
