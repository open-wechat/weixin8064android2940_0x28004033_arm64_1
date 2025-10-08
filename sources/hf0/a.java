package hf0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import gf0.f;
import java.util.Objects;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes13.dex */
public abstract class a extends f {
    public boolean A;
    public boolean B;
    public final int C;
    public final float[] D;
    public boolean E;
    public boolean F;

    public a(Context context, Matrix matrix, String str, Rect rect, Rect rect2, boolean z16, boolean z17) {
        super(context, matrix, str, rect, rect2);
        this.A = z16;
        this.B = z17;
        this.C = 25;
        this.D = new float[8];
    }

    @Override // gf0.f
    public void A(float f16, float f17, float f18, int i16) {
        int i17;
        int i18;
        float f19 = this.f237922o;
        int i19 = this.f237921n;
        super.A(f16, f17, f18, i16);
        H();
        PointF pointF = this.f237920m;
        float f26 = pointF.x;
        float f27 = pointF.y;
        Rect rect = this.f237919i;
        if (rect == null || o.b(this.f237918h, rect)) {
            return;
        }
        Rect rect2 = new Rect();
        t(rect2, false);
        rect2.set(Math.min(rect2.left, rect2.right), Math.min(rect2.top, rect2.bottom), Math.max(rect2.left, rect2.right), Math.max(rect2.top, rect2.bottom));
        if (rect.contains(rect2)) {
            return;
        }
        float f28 = -f17;
        float f29 = -f16;
        int i26 = rect2.top;
        int i27 = rect.top;
        if (i26 <= i27 || (i17 = rect2.bottom) >= (i18 = rect.bottom)) {
            if (rect2.left > rect.left && rect2.right < rect.right) {
                f29 = 0.0f;
            }
        } else if ((rect2.left <= rect.left || rect2.right >= rect.right) && i26 > i27 && i17 < i18) {
            f28 = 0.0f;
        }
        this.f237920m.offset(f29, f28);
        if (!(0.0f == f19)) {
            this.f237922o = f19;
        }
        this.f237921n = i19;
        H();
        float f36 = this.f237920m.x;
    }

    public float B(float f16) {
        int width = this.f237917g.getWidth();
        int i16 = this.C;
        int i17 = width + (i16 * 2);
        int height = this.f237917g.getHeight() + (i16 * 2);
        float fWidth = this.f237919i.width() / 3.0f;
        return i17 > height ? fWidth / i17 : fWidth / height;
    }

    public final float C() {
        Rect rect = this.f237919i;
        float fMin = (Math.min(rect.width(), rect.height()) * 0.95f) / Math.max(this.f237917g.getWidth(), this.f237917g.getHeight());
        float fWidth = (rect.width() * 1.0f) / this.f237917g.getWidth();
        float fHeight = (rect.height() * 1.0f) / this.f237917g.getHeight();
        if (fWidth < fHeight) {
            fWidth = fHeight;
        }
        return fMin > fWidth ? fWidth : fMin;
    }

    public final void D(float[] points, float f16, float f17) {
        float f18;
        float f19;
        float f26;
        float f27;
        o.g(points, "points");
        PointF pointF = this.f237920m;
        Bitmap bitmap = this.f237917g;
        int width = bitmap != null ? bitmap.getWidth() : 0;
        Bitmap bitmap2 = this.f237917g;
        int height = bitmap2 != null ? bitmap2.getHeight() : 0;
        float f28 = this.C / f16;
        float fG = G();
        float f29 = fG / f16;
        float f36 = 2 * f28;
        float f37 = (height + f36) * f16;
        if ((width + f36) * f16 < fG) {
            float f38 = pointF.x;
            float f39 = f29 / 2.0f;
            f18 = f38 - f39;
            f19 = f38 + f39;
        } else {
            float f46 = pointF.x;
            float f47 = width / 2;
            f18 = (f46 - f47) - f28;
            f19 = f46 + f47 + f28;
        }
        if (f37 < fG) {
            float f48 = pointF.y;
            float f49 = f29 / 2.0f;
            f26 = f48 - f49;
            f27 = f48 + f49;
        } else {
            float f56 = pointF.y;
            float f57 = height / 2;
            float f58 = f56 - f57;
            float f59 = f56 + f57 + f28;
            f26 = f58 - f28;
            f27 = f59;
        }
        H();
        points[0] = f18;
        points[1] = f26;
        points[2] = f19;
        points[3] = f26;
        points[4] = f18;
        points[5] = f27;
        points[6] = f19;
        points[7] = f27;
        Matrix matrix = new Matrix();
        matrix.postRotate(f17, pointF.x, pointF.y);
        matrix.postScale(f16, f16, pointF.x, pointF.y);
        matrix.mapPoints(points);
    }

    public final l E(float[] floatArray) {
        o.g(floatArray, "floatArray");
        float f16 = Float.MAX_VALUE;
        float f17 = Float.MIN_VALUE;
        for (float f18 : floatArray) {
            if (f18 < f16) {
                f16 = f18;
            }
            if (f18 > f17) {
                f17 = f18;
            }
        }
        return new l(Float.valueOf(f16), Float.valueOf(f17));
    }

    public final int G() {
        return Math.min(nk.b(a3.f181960a).x / 3, this.f237919i.width() / 3);
    }

    public abstract String H();

    public boolean J() {
        return true;
    }

    @Override // gf0.f
    public void g(float f16, float f17, float f18, int i16) {
        this.f237917g = r();
        this.f237927t = C();
        Rect rect = this.f237919i;
        this.f237928u = (rect.width() * 0.1f) / this.f237917g.getWidth();
        this.f237921n = i16;
        this.f237923p = f18;
        float fB = B(this.f237922o);
        this.f237922o = fB;
        if (fB < this.f237928u) {
            this.f237928u = fB;
        }
        m2.j(H(), "commit bitmapSize:[" + this.f237917g.getWidth() + ',' + this.f237917g.getHeight() + "], xy:[" + f16 + ',' + f17 + "], MaxInteract:" + rect + ", mScale:" + this.f237922o + ", MAX_SCALE:" + this.f237927t + ", MIN_SCALE:" + this.f237928u + ", mInitScale=" + this.f237923p, null);
        x(f16, f17);
        this.E = false;
    }

    @Override // gf0.f
    public void h(float f16, float f17, int i16, float f18, int i17) {
        this.f237917g = r();
        this.f237927t = C();
        Rect rect = this.f237919i;
        this.f237928u = (rect.width() * 0.1f) / this.f237917g.getWidth();
        this.f237923p = 1.0f;
        this.f237921n = i16;
        this.f237922o = f18;
        float fB = B(f18);
        if (fB < this.f237928u) {
            this.f237928u = fB;
        }
        if (f18 < this.f237928u) {
            this.f237928u = f18;
        }
        m2.j(H(), "commit bitmapSize:[" + this.f237917g.getWidth() + ',' + this.f237917g.getHeight() + "], xy:[" + f16 + ',' + f17 + "], MaxInteract:" + rect + ", mScale:" + f18 + ", MAX_SCALE:" + this.f237927t + ", MIN_SCALE:" + this.f237928u + ", safeInitCommitScale=" + fB + ", mInitScale=" + this.f237923p, null);
        x(f16, f17);
        this.E = false;
    }

    @Override // gf0.f
    public void i(Canvas canvas) {
        o.g(canvas, "canvas");
        if (J()) {
            H();
            this.f237917g.hashCode();
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            float f16 = this.f237927t;
            float f17 = this.f237922o;
            if (f16 < f17) {
                this.f237922o = f16;
            } else {
                float f18 = this.f237928u;
                if (f18 > f17) {
                    this.f237922o = f18;
                }
            }
            canvas.save();
            PointF pointF = this.f237920m;
            canvas.translate(pointF.x, pointF.y);
            canvas.rotate(this.f237921n);
            float f19 = this.f237922o;
            canvas.scale(f19, f19);
            canvas.setDensity(this.f237917g.getDensity());
            canvas.clipRect(((-this.f237917g.getWidth()) / 2) + 0.0f, ((-this.f237917g.getHeight()) / 2) + 0.0f, (this.f237917g.getWidth() / 2) - 0.0f, (this.f237917g.getHeight() / 2) - 0.0f);
            canvas.drawBitmap(this.f237917g, (-r0.getWidth()) / 2, (-this.f237917g.getHeight()) / 2, (Paint) null);
            canvas.restore();
            canvas.setDrawFilter(null);
        }
        if (this.F) {
            this.F = false;
        }
    }

    @Override // gf0.f
    public Bitmap j(Bitmap bitmap) {
        o.g(bitmap, "bitmap");
        return bitmap;
    }

    @Override // gf0.f
    public boolean k() {
        return this.B;
    }

    @Override // gf0.f
    public boolean l() {
        return this.A;
    }

    @Override // gf0.f
    public float m() {
        return 0.0f;
    }

    @Override // gf0.f
    public int o() {
        Bitmap bitmap = this.f237917g;
        return Math.max(bitmap != null ? bitmap.getHeight() : 0, G());
    }

    @Override // gf0.f
    public int p() {
        Bitmap bitmap = this.f237917g;
        return Math.max(bitmap != null ? bitmap.getWidth() : 0, G());
    }

    @Override // gf0.f
    public void t(Rect rect, boolean z16) {
        if (z16) {
            float f16 = this.f237922o;
            float f17 = this.f237921n;
            float[] fArr = this.D;
            D(fArr, f16, f17);
            if (rect != null) {
                if (fArr.length == 8) {
                    l lVarE = E(new float[]{fArr[0], fArr[2], fArr[4], fArr[6]});
                    l lVarE2 = E(new float[]{fArr[1], fArr[3], fArr[5], fArr[7]});
                    rect.left = (int) ((Number) lVarE.f319907d).floatValue();
                    rect.top = (int) ((Number) lVarE2.f319907d).floatValue();
                    rect.right = (int) ((Number) lVarE.f319908e).floatValue();
                    rect.bottom = (int) ((Number) lVarE2.f319908e).floatValue();
                    return;
                }
                return;
            }
            return;
        }
        float f18 = this.f237922o;
        float f19 = this.f237921n;
        if (rect != null) {
            PointF pointF = this.f237920m;
            Bitmap bitmap = this.f237917g;
            int width = bitmap != null ? bitmap.getWidth() : 0;
            Bitmap bitmap2 = this.f237917g;
            int height = bitmap2 != null ? bitmap2.getHeight() : 0;
            float f26 = pointF.x;
            float f27 = width / 2;
            float f28 = pointF.y;
            float f29 = height / 2;
            RectF rectF = new RectF(f26 - f27, f28 - f29, f26 + f27, f28 + f29);
            Matrix matrix = new Matrix();
            matrix.postRotate(f19, pointF.x, pointF.y);
            matrix.postScale(f18, f18, pointF.x, pointF.y);
            matrix.mapRect(rectF);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
        H();
        Objects.toString(rect);
    }
}
