package a2;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* loaded from: classes12.dex */
public final class g implements n0 {

    /* renamed from: a */
    public final Paint f713a = new Paint(7);

    /* renamed from: b */
    public int f714b = 3;

    /* renamed from: c */
    public Shader f715c;

    /* renamed from: d */
    public z f716d;

    public int a() {
        Paint paint = this.f713a;
        kotlin.jvm.internal.o.g(paint, "<this>");
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i16 = strokeCap == null ? -1 : h.f718a[strokeCap.ordinal()];
        if (i16 != 1) {
            if (i16 == 2) {
                return 1;
            }
            if (i16 == 3) {
                return 2;
            }
        }
        return 0;
    }

    public int b() {
        Paint paint = this.f713a;
        kotlin.jvm.internal.o.g(paint, "<this>");
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i16 = strokeJoin == null ? -1 : h.f719b[strokeJoin.ordinal()];
        if (i16 != 1) {
            if (i16 == 2) {
                return 2;
            }
            if (i16 == 3) {
                return 1;
            }
        }
        return 0;
    }

    public void c(float f16) {
        Paint paint = this.f713a;
        kotlin.jvm.internal.o.g(paint, "<this>");
        paint.setAlpha((int) Math.rint(f16 * 255.0f));
    }

    public void d(int i16) {
        this.f714b = i16;
        Paint setNativeBlendMode = this.f713a;
        kotlin.jvm.internal.o.g(setNativeBlendMode, "$this$setNativeBlendMode");
        if (Build.VERSION.SDK_INT >= 29) {
            j1.f734a.a(setNativeBlendMode, i16);
        } else {
            setNativeBlendMode.setXfermode(new PorterDuffXfermode(a.b(i16)));
        }
    }

    public void e(long j16) {
        Paint setNativeColor = this.f713a;
        kotlin.jvm.internal.o.g(setNativeColor, "$this$setNativeColor");
        setNativeColor.setColor(a0.h(j16));
    }

    public void f(z zVar) {
        this.f716d = zVar;
        Paint paint = this.f713a;
        kotlin.jvm.internal.o.g(paint, "<this>");
        paint.setColorFilter(zVar != null ? zVar.f782a : null);
    }

    public void g(int i16) {
        Paint setNativeFilterQuality = this.f713a;
        kotlin.jvm.internal.o.g(setNativeFilterQuality, "$this$setNativeFilterQuality");
        setNativeFilterQuality.setFilterBitmap(!(i16 == 0));
    }

    public void h(Shader shader) {
        this.f715c = shader;
        Paint paint = this.f713a;
        kotlin.jvm.internal.o.g(paint, "<this>");
        paint.setShader(shader);
    }

    public void i(int i16) {
        Paint.Cap cap;
        Paint setNativeStrokeCap = this.f713a;
        kotlin.jvm.internal.o.g(setNativeStrokeCap, "$this$setNativeStrokeCap");
        if (i16 == 2) {
            cap = Paint.Cap.SQUARE;
        } else {
            if (i16 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i16 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
            }
        }
        setNativeStrokeCap.setStrokeCap(cap);
    }

    public void j(int i16) {
        Paint.Join join;
        Paint setNativeStrokeJoin = this.f713a;
        kotlin.jvm.internal.o.g(setNativeStrokeJoin, "$this$setNativeStrokeJoin");
        if (i16 == 0) {
            join = Paint.Join.MITER;
        } else {
            if (i16 == 2) {
                join = Paint.Join.BEVEL;
            } else {
                join = i16 == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
            }
        }
        setNativeStrokeJoin.setStrokeJoin(join);
    }

    public void k(float f16) {
        Paint paint = this.f713a;
        kotlin.jvm.internal.o.g(paint, "<this>");
        paint.setStrokeWidth(f16);
    }

    public void l(int i16) {
        Paint setNativeStyle = this.f713a;
        kotlin.jvm.internal.o.g(setNativeStyle, "$this$setNativeStyle");
        setNativeStyle.setStyle(i16 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
