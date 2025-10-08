package ba;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class c extends Drawable {

    /* renamed from: m, reason: collision with root package name */
    public final h f13670m;

    /* renamed from: v, reason: collision with root package name */
    public PorterDuffColorFilter f13679v;

    /* renamed from: a, reason: collision with root package name */
    public final Paint f13658a = new Paint();

    /* renamed from: b, reason: collision with root package name */
    public final Matrix[] f13659b = new Matrix[4];

    /* renamed from: c, reason: collision with root package name */
    public final Matrix[] f13660c = new Matrix[4];

    /* renamed from: d, reason: collision with root package name */
    public final g[] f13661d = new g[4];

    /* renamed from: e, reason: collision with root package name */
    public final Matrix f13662e = new Matrix();

    /* renamed from: f, reason: collision with root package name */
    public final Path f13663f = new Path();

    /* renamed from: g, reason: collision with root package name */
    public final PointF f13664g = new PointF();

    /* renamed from: h, reason: collision with root package name */
    public final g f13665h = new g();

    /* renamed from: i, reason: collision with root package name */
    public final Region f13666i = new Region();

    /* renamed from: j, reason: collision with root package name */
    public final Region f13667j = new Region();

    /* renamed from: k, reason: collision with root package name */
    public final float[] f13668k = new float[2];

    /* renamed from: l, reason: collision with root package name */
    public final float[] f13669l = new float[2];

    /* renamed from: n, reason: collision with root package name */
    public boolean f13671n = false;

    /* renamed from: o, reason: collision with root package name */
    public float f13672o = 1.0f;

    /* renamed from: p, reason: collision with root package name */
    public int f13673p = -16777216;

    /* renamed from: q, reason: collision with root package name */
    public final int f13674q = 5;

    /* renamed from: r, reason: collision with root package name */
    public final int f13675r = 10;

    /* renamed from: s, reason: collision with root package name */
    public int f13676s = 255;

    /* renamed from: t, reason: collision with root package name */
    public final float f13677t = 1.0f;

    /* renamed from: u, reason: collision with root package name */
    public Paint.Style f13678u = Paint.Style.FILL_AND_STROKE;

    /* renamed from: w, reason: collision with root package name */
    public PorterDuff.Mode f13680w = PorterDuff.Mode.SRC_IN;

    /* renamed from: x, reason: collision with root package name */
    public ColorStateList f13681x = null;

    public c(h hVar) {
        this.f13670m = null;
        this.f13670m = hVar;
        for (int i16 = 0; i16 < 4; i16++) {
            this.f13659b[i16] = new Matrix();
            this.f13660c[i16] = new Matrix();
            this.f13661d[i16] = new g();
        }
    }

    public final float a(int i16, int i17, int i18) {
        int i19 = (i16 + 1) % 4;
        PointF pointF = this.f13664g;
        b(i16, i17, i18, pointF);
        float f16 = pointF.x;
        float f17 = pointF.y;
        b(i19, i17, i18, pointF);
        return (float) Math.atan2(pointF.y - f17, pointF.x - f16);
    }

    public final void b(int i16, int i17, int i18, PointF pointF) {
        if (i16 == 1) {
            pointF.set(i17, 0.0f);
            return;
        }
        if (i16 == 2) {
            pointF.set(i17, i18);
        } else if (i16 != 3) {
            pointF.set(0.0f, 0.0f);
        } else {
            pointF.set(0.0f, i18);
        }
    }

    public final void c(int i16, int i17, Path path) {
        int i18;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        g[] gVarArr;
        Path path2;
        Path path3;
        h hVar;
        path.rewind();
        h hVar2 = this.f13670m;
        if (hVar2 == null) {
            path2 = path;
        } else {
            int i19 = 0;
            while (true) {
                matrixArr = this.f13660c;
                fArr = this.f13668k;
                matrixArr2 = this.f13659b;
                gVarArr = this.f13661d;
                if (i19 >= 4) {
                    break;
                }
                PointF pointF = this.f13664g;
                b(i19, i16, i17, pointF);
                int i26 = ((i19 - 1) + 4) % 4;
                b(i26, i16, i17, pointF);
                float f16 = pointF.x;
                float f17 = pointF.y;
                int i27 = i19 + 1;
                b(i27 % 4, i16, i17, pointF);
                float f18 = pointF.x;
                float f19 = pointF.y;
                b(i19, i16, i17, pointF);
                h hVar3 = hVar2;
                float f26 = pointF.x;
                float f27 = pointF.y;
                Math.atan2(f17 - f27, f16 - f26);
                Math.atan2(f19 - f27, f18 - f26);
                g gVar = gVarArr[i19];
                float fA = a(i26, i16, i17) + 1.5707964f;
                matrixArr2[i19].reset();
                matrixArr2[i19].setTranslate(pointF.x, pointF.y);
                matrixArr2[i19].preRotate((float) Math.toDegrees(fA));
                g gVar2 = gVarArr[i19];
                fArr[0] = gVar2.f13694c;
                fArr[1] = gVar2.f13695d;
                matrixArr2[i19].mapPoints(fArr);
                float fA2 = a(i19, i16, i17);
                matrixArr[i19].reset();
                matrixArr[i19].setTranslate(fArr[0], fArr[1]);
                matrixArr[i19].preRotate((float) Math.toDegrees(fA2));
                i19 = i27;
                hVar2 = hVar3;
            }
            h hVar4 = hVar2;
            int i28 = 0;
            for (i18 = 4; i28 < i18; i18 = 4) {
                g gVar3 = gVarArr[i28];
                fArr[0] = gVar3.f13692a;
                fArr[1] = gVar3.f13693b;
                matrixArr2[i28].mapPoints(fArr);
                if (i28 == 0) {
                    float f28 = fArr[0];
                    float f29 = fArr[1];
                    path3 = path;
                    path3.moveTo(f28, f29);
                } else {
                    path3 = path;
                    path3.lineTo(fArr[0], fArr[1]);
                }
                g gVar4 = gVarArr[i28];
                Matrix matrix = matrixArr2[i28];
                ArrayList arrayList = (ArrayList) gVar4.f13696e;
                int size = arrayList.size();
                for (int i29 = 0; i29 < size; i29++) {
                    ((f) arrayList.get(i29)).a(matrix, path3);
                }
                int i36 = i28 + 1;
                int i37 = i36 % 4;
                g gVar5 = gVarArr[i28];
                fArr[0] = gVar5.f13694c;
                fArr[1] = gVar5.f13695d;
                matrixArr2[i28].mapPoints(fArr);
                g gVar6 = gVarArr[i37];
                float f36 = gVar6.f13692a;
                float[] fArr2 = this.f13669l;
                fArr2[0] = f36;
                fArr2[1] = gVar6.f13693b;
                matrixArr2[i37].mapPoints(fArr2);
                float fHypot = (float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1]);
                g gVar7 = this.f13665h;
                gVar7.f13692a = 0.0f;
                gVar7.f13693b = 0.0f;
                gVar7.f13694c = 0.0f;
                gVar7.f13695d = 0.0f;
                ((ArrayList) gVar7.f13696e).clear();
                b bVar = h.f13697b;
                if (i28 == 1 || i28 == 2 || i28 == 3) {
                    hVar = hVar4;
                } else {
                    hVar = hVar4;
                    bVar = hVar.f13698a;
                }
                bVar.a(fHypot, this.f13672o, gVar7);
                Matrix matrix2 = matrixArr[i28];
                ArrayList arrayList2 = (ArrayList) gVar7.f13696e;
                int size2 = arrayList2.size();
                for (int i38 = 0; i38 < size2; i38++) {
                    ((f) arrayList2.get(i38)).a(matrix2, path3);
                }
                i28 = i36;
                hVar4 = hVar;
            }
            path2 = path;
            path.close();
        }
        float f37 = this.f13677t;
        if (f37 == 1.0f) {
            return;
        }
        Matrix matrix3 = this.f13662e;
        matrix3.reset();
        matrix3.setScale(f37, f37, i16 / 2, i17 / 2);
        path2.transform(matrix3);
    }

    public final void d() {
        ColorStateList colorStateList = this.f13681x;
        if (colorStateList == null || this.f13680w == null) {
            this.f13679v = null;
        } else {
            this.f13679v = new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), this.f13680w);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f13658a;
        paint.setColorFilter(this.f13679v);
        int alpha = paint.getAlpha();
        int i16 = this.f13676s;
        paint.setAlpha(((i16 + (i16 >>> 7)) * alpha) >>> 8);
        paint.setStrokeWidth(0.0f);
        paint.setStyle(this.f13678u);
        int i17 = this.f13674q;
        if (i17 > 0 && this.f13671n) {
            paint.setShadowLayer(this.f13675r, 0.0f, i17, this.f13673p);
        }
        if (this.f13670m != null) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            Path path = this.f13663f;
            c(width, height, path);
            canvas.drawPath(path, paint);
        } else {
            canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), paint);
        }
        paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f13666i;
        region.set(bounds);
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        Path path = this.f13663f;
        c(iWidth, iHeight, path);
        Region region2 = this.f13667j;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
        this.f13676s = i16;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13658a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i16) {
        setTintList(ColorStateList.valueOf(i16));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f13681x = colorStateList;
        d();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f13680w = mode;
        d();
        invalidateSelf();
    }
}
