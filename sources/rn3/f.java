package rn3;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.KeyEvent;
import kotlin.jvm.internal.o;
import tw4.f0;

/* loaded from: classes14.dex */
public final class f extends b {

    /* renamed from: c, reason: collision with root package name */
    public final Context f347582c;

    /* renamed from: d, reason: collision with root package name */
    public final int f347583d;

    /* renamed from: e, reason: collision with root package name */
    public final Matrix f347584e;

    /* renamed from: f, reason: collision with root package name */
    public final PointF f347585f;

    /* renamed from: g, reason: collision with root package name */
    public final PointF f347586g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f347587h;

    public f(Context context, int i16) {
        o.g(context, "context");
        this.f347582c = context;
        this.f347583d = i16;
        this.f347584e = new Matrix();
        this.f347585f = new PointF();
        this.f347586g = new PointF();
    }

    @Override // rn3.e
    public void a(c animationInfo) {
        o.g(animationInfo, "animationInfo");
        if (!this.f347587h && (this.f347572a instanceof f0)) {
            d dVar = animationInfo.f347579f;
            PointF pointF = dVar.f347580a;
            d dVar2 = animationInfo.f347578e;
            pointF.set(dVar2.f347580a);
            dVar.f347581b.set(dVar2.f347581b);
            KeyEvent.Callback callback = this.f347572a;
            o.e(callback, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            PointF imageViewMatrixScale = ((f0) callback).getImageViewMatrixScale();
            if (imageViewMatrixScale != null) {
                dVar2.f347580a.set(imageViewMatrixScale);
            }
            KeyEvent.Callback callback2 = this.f347572a;
            o.e(callback2, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            PointF imageViewMatrixTranslation = ((f0) callback2).getImageViewMatrixTranslation();
            if (imageViewMatrixTranslation != null) {
                dVar2.f347581b.set(imageViewMatrixTranslation);
            }
            this.f347573b = animationInfo;
            this.f347587h = true;
            PointF pointF2 = dVar2.f347580a;
            PointF pointF3 = dVar2.f347581b;
            PointF pointF4 = dVar.f347580a;
            PointF pointF5 = dVar.f347581b;
        }
    }

    @Override // rn3.e
    public void b(float f16) {
        f(f16);
    }

    @Override // rn3.e
    public void c(float f16) {
        f(f16);
    }

    @Override // rn3.e
    public boolean d() {
        if (this.f347583d == 1) {
            return !(this.f347582c.getResources().getConfiguration().orientation == 2);
        }
        return false;
    }

    @Override // rn3.b, rn3.e
    public void e(c animationInfo) {
        o.g(animationInfo, "animationInfo");
        super.e(animationInfo);
        this.f347587h = false;
    }

    public final void f(float f16) {
        c cVar = this.f347573b;
        if (cVar == null) {
            return;
        }
        PointF pointF = this.f347585f;
        o.d(cVar);
        PointF pointF2 = cVar.f347578e.f347580a;
        c cVar2 = this.f347573b;
        o.d(cVar2);
        PointF pointF3 = cVar2.f347579f.f347580a;
        float f17 = pointF2.x;
        float f18 = pointF2.y;
        float f19 = pointF3.x;
        float f26 = pointF3.y;
        if (!(f17 == f19)) {
            f17 += (f19 - f17) * f16;
        }
        if (!(f18 == f19)) {
            f18 += (f26 - f18) * f16;
        }
        pointF.x = f17;
        pointF.y = f18;
        PointF pointF4 = this.f347586g;
        c cVar3 = this.f347573b;
        o.d(cVar3);
        PointF pointF5 = cVar3.f347578e.f347581b;
        c cVar4 = this.f347573b;
        o.d(cVar4);
        PointF pointF6 = cVar4.f347579f.f347581b;
        float f27 = pointF5.x;
        float f28 = pointF5.y;
        float f29 = pointF6.x;
        float f36 = pointF6.y;
        if (!(f27 == f29)) {
            f27 += (f29 - f27) * f16;
        }
        if (!(f28 == f36)) {
            f28 += f16 * (f36 - f28);
        }
        pointF4.x = f27;
        pointF4.y = f28;
        Matrix matrix = this.f347584e;
        matrix.reset();
        matrix.setScale(pointF.x, pointF.y);
        matrix.postTranslate(pointF4.x, pointF4.y);
        KeyEvent.Callback callback = this.f347572a;
        o.e(callback, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
        ((f0) callback).setImageViewMatrix(matrix);
    }
}
