package lj3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;
import wq4.i34;

/* loaded from: classes10.dex */
public class h extends a {

    /* renamed from: e, reason: collision with root package name */
    public final List f298378e;

    /* renamed from: f, reason: collision with root package name */
    public int f298379f;

    /* renamed from: g, reason: collision with root package name */
    public long f298380g;

    /* renamed from: h, reason: collision with root package name */
    public long f298381h;

    /* renamed from: i, reason: collision with root package name */
    public int f298382i;

    /* renamed from: j, reason: collision with root package name */
    public int f298383j;

    /* renamed from: k, reason: collision with root package name */
    public final long f298384k;

    /* renamed from: l, reason: collision with root package name */
    public final long f298385l;

    /* renamed from: m, reason: collision with root package name */
    public final long f298386m;

    /* renamed from: n, reason: collision with root package name */
    public final long f298387n;

    /* renamed from: o, reason: collision with root package name */
    public final int f298388o;

    /* renamed from: p, reason: collision with root package name */
    public final float f298389p;

    /* renamed from: q, reason: collision with root package name */
    public final float f298390q;

    /* renamed from: r, reason: collision with root package name */
    public final int f298391r;

    /* renamed from: s, reason: collision with root package name */
    public final float f298392s;

    /* renamed from: t, reason: collision with root package name */
    public final float f298393t;

    /* renamed from: u, reason: collision with root package name */
    public final float f298394u;

    /* renamed from: v, reason: collision with root package name */
    public final int f298395v;

    /* renamed from: w, reason: collision with root package name */
    public final RectF[] f298396w;

    /* renamed from: x, reason: collision with root package name */
    public final float[] f298397x;

    /* renamed from: y, reason: collision with root package name */
    public final Paint f298398y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(List lyricsBitmaps, Matrix matrix) {
        super(matrix);
        o.g(lyricsBitmaps, "lyricsBitmaps");
        o.g(matrix, "matrix");
        this.f298378e = lyricsBitmaps;
        this.f298384k = 16L;
        this.f298385l = 50L;
        this.f298386m = 200L;
        this.f298387n = 3000L;
        this.f298388o = 11;
        int iA = lk.a(a3.f181960a, 1);
        float f16 = iA;
        float f17 = 1.5f * f16;
        this.f298389p = f17;
        this.f298390q = 9.0f * f16;
        this.f298391r = iA;
        this.f298392s = f17;
        this.f298393t = 12.0f * f16;
        this.f298394u = f16 * 2.0f;
        this.f298395v = iA;
        RectF[] rectFArr = new RectF[11];
        for (int i16 = 0; i16 < 11; i16++) {
            rectFArr[i16] = new RectF();
        }
        this.f298396w = rectFArr;
        this.f298397x = new float[this.f298388o];
        this.f298398y = new Paint();
    }

    @Override // lj3.a
    public void b() {
    }

    @Override // lj3.a
    public void c(Canvas canvas, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        canvas.save();
        Bitmap bitmap = ((g) this.f298378e.get(this.f298379f)).f298377b;
        if (bitmap != null) {
            this.f298380g += this.f298358b;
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
    public void d() {
        this.f298398y.setColor(Color.parseColor("#CCFFFFFF"));
    }

    @Override // lj3.a
    public long e() {
        return this.f298384k;
    }

    public void h(Canvas canvas) {
        int i16;
        o.g(canvas, "canvas");
        List list = this.f298378e;
        if (list.isEmpty()) {
            return;
        }
        long j16 = this.f298381h;
        RectF[] rectFArr = this.f298396w;
        if (j16 == 0 || this.f298380g - j16 > this.f298385l) {
            this.f298381h = this.f298380g;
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

    public void i() {
        i34 i34Var;
        int i16 = this.f298379f;
        List list = this.f298378e;
        if (i16 < list.size()) {
            long j16 = ((g) list.get(this.f298379f)).f298376a.f401312e;
            g gVar = (g) n0.Y(list, this.f298379f + 1);
            long j17 = (gVar == null || (i34Var = gVar.f298376a) == null) ? ((g) list.get(this.f298379f)).f298376a.f401312e + this.f298387n : i34Var.f401312e;
            long j18 = this.f298380g;
            long j19 = j18 - j16;
            long j26 = this.f298386m;
            if (0 <= j19 && j19 <= j26) {
                this.f298382i = (int) ((255 * (j18 - j16)) / j26);
                return;
            }
            long j27 = j17 - j18;
            if (0 <= j27 && j27 <= j26) {
                this.f298382i = (int) (255 * ((j17 - j18) / j26));
            } else {
                if (j18 - j16 <= j26 || j17 - j18 <= j26) {
                    return;
                }
                this.f298382i = 255;
            }
        }
    }

    public void j(long j16) {
        if (this.f298383j < 255) {
            long j17 = this.f298380g;
            long j18 = j17 - j16;
            boolean z16 = false;
            long j19 = this.f298386m;
            if (0 <= j18 && j18 <= j19) {
                z16 = true;
            }
            if (z16) {
                this.f298383j = (int) ((255 * (j17 - j16)) / j19);
            } else if (j17 - j16 > j19) {
                this.f298383j = 255;
            }
        }
    }

    public void k() {
        i34 i34Var;
        int i16 = this.f298379f + 1;
        List list = this.f298378e;
        g gVar = (g) n0.Y(list, i16);
        if (this.f298380g >= ((gVar == null || (i34Var = gVar.f298376a) == null) ? ((g) list.get(this.f298379f)).f298376a.f401312e + this.f298387n : i34Var.f401312e)) {
            int i17 = this.f298379f + 1;
            this.f298379f = i17;
            if (i17 >= list.size()) {
                this.f298379f = 0;
                this.f298380g = 0L;
                this.f298381h = 0L;
            }
        }
    }
}
