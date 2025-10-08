package a2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes12.dex */
public final class b implements u {

    /* renamed from: a */
    public Canvas f684a = c.f688a;

    /* renamed from: b */
    public final Rect f685b = new Rect();

    /* renamed from: c */
    public final Rect f686c = new Rect();

    @Override // a2.u
    public void b() {
        this.f684a.restore();
    }

    @Override // a2.u
    public void c() {
        this.f684a.save();
    }

    @Override // a2.u
    public void d(long j16, long j17, n0 paint) {
        kotlin.jvm.internal.o.g(paint, "paint");
        this.f684a.drawLine(z1.e.c(j16), z1.e.d(j16), z1.e.c(j17), z1.e.d(j17), ((g) paint).f713a);
    }

    @Override // a2.u
    public void e(float f16, float f17, float f18, float f19, float f26, float f27, n0 paint) {
        kotlin.jvm.internal.o.g(paint, "paint");
        this.f684a.drawRoundRect(f16, f17, f18, f19, f26, f27, ((g) paint).f713a);
    }

    @Override // a2.u
    public void f(float f16, float f17, float f18, float f19, int i16) {
        this.f684a.clipRect(f16, f17, f18, f19, i16 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // a2.u
    public void g(float f16, float f17) {
        this.f684a.translate(f16, f17);
    }

    @Override // a2.u
    public void h(z1.g rect, int i16) {
        kotlin.jvm.internal.o.g(rect, "rect");
        f(rect.f441013a, rect.f441014b, rect.f441015c, rect.f441016d, i16);
    }

    @Override // a2.u
    public void i(g0 image, long j16, long j17, long j18, long j19, n0 paint) {
        kotlin.jvm.internal.o.g(image, "image");
        kotlin.jvm.internal.o.g(paint, "paint");
        Canvas canvas = this.f684a;
        Bitmap bitmapA = e.a(image);
        int i16 = i3.m.f266506c;
        int i17 = (int) (j16 >> 32);
        Rect rect = this.f685b;
        rect.left = i17;
        rect.top = i3.m.b(j16);
        rect.right = i17 + ((int) (j17 >> 32));
        rect.bottom = i3.m.b(j16) + i3.q.b(j17);
        int i18 = (int) (j18 >> 32);
        Rect rect2 = this.f686c;
        rect2.left = i18;
        rect2.top = i3.m.b(j18);
        rect2.right = i18 + ((int) (j19 >> 32));
        rect2.bottom = i3.m.b(j18) + i3.q.b(j19);
        canvas.drawBitmap(bitmapA, rect, rect2, ((g) paint).f713a);
    }

    @Override // a2.u
    public void j(g0 image, long j16, n0 paint) {
        kotlin.jvm.internal.o.g(image, "image");
        kotlin.jvm.internal.o.g(paint, "paint");
        this.f684a.drawBitmap(e.a(image), z1.e.c(j16), z1.e.d(j16), ((g) paint).f713a);
    }

    @Override // a2.u
    public void k(z1.g bounds, n0 paint) {
        kotlin.jvm.internal.o.g(bounds, "bounds");
        kotlin.jvm.internal.o.g(paint, "paint");
        this.f684a.saveLayer(bounds.f441013a, bounds.f441014b, bounds.f441015c, bounds.f441016d, ((g) paint).f713a, 31);
    }

    @Override // a2.u
    public void l() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        w.f748a.a(this.f684a, false);
    }

    @Override // a2.u
    public void m(z1.g rect, n0 paint) {
        kotlin.jvm.internal.o.g(rect, "rect");
        kotlin.jvm.internal.o.g(paint, "paint");
        r(rect.f441013a, rect.f441014b, rect.f441015c, rect.f441016d, paint);
    }

    @Override // a2.u
    public void n(p0 path, n0 paint) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(paint, "paint");
        Canvas canvas = this.f684a;
        if (!(path instanceof i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((i) path).f721a, ((g) paint).f713a);
    }

    @Override // a2.u
    public void o(p0 path, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        Canvas canvas = this.f684a;
        if (!(path instanceof i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((i) path).f721a, i16 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // a2.u
    public void p(long j16, float f16, n0 paint) {
        kotlin.jvm.internal.o.g(paint, "paint");
        this.f684a.drawCircle(z1.e.c(j16), z1.e.d(j16), f16, ((g) paint).f713a);
    }

    @Override // a2.u
    public void q(float f16, float f17) {
        this.f684a.scale(f16, f17);
    }

    @Override // a2.u
    public void r(float f16, float f17, float f18, float f19, n0 paint) {
        kotlin.jvm.internal.o.g(paint, "paint");
        this.f684a.drawRect(f16, f17, f18, f19, ((g) paint).f713a);
    }

    @Override // a2.u
    public void s() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        w.f748a.a(this.f684a, true);
    }

    @Override // a2.u
    public void t(float f16, float f17, float f18, float f19, float f26, float f27, boolean z16, n0 paint) {
        kotlin.jvm.internal.o.g(paint, "paint");
        this.f684a.drawArc(f16, f17, f18, f19, f26, f27, z16, ((g) paint).f713a);
    }

    @Override // a2.u
    public void u(float f16) {
        this.f684a.rotate(f16);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0091  */
    @Override // a2.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(float[] r24) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.b.v(float[]):void");
    }
}
