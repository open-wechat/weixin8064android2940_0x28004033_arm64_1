package ad5;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.TextureView;
import com.tencent.scanlib.ui.ScanView;
import com.tencent.stubs.logger.Log;
import xc5.j;
import xc5.k;

/* loaded from: classes13.dex */
public class a extends k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f2559a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanView f2560b;

    public a(ScanView scanView, j jVar) {
        this.f2560b = scanView;
        this.f2559a = jVar;
    }

    @Override // xc5.k, xc5.n
    public void b(boolean z16) {
        j jVar = this.f2559a;
        if (jVar != null) {
            jVar.b(z16);
        }
    }

    @Override // xc5.k, xc5.n
    public void c(long j16) {
        j jVar = this.f2559a;
        if (jVar != null) {
            jVar.c(j16);
        }
    }

    @Override // xc5.j
    public void d() {
        float f16;
        float f17;
        int i16;
        if (((xc5.c) this.f2560b.f201916e).f422472b && ((xc5.c) this.f2560b.f201916e).f422473c) {
            ScanView scanView = this.f2560b;
            if (scanView.f201917f != null) {
                TextureView textureView = scanView.f201915d;
                Point point = ((xc5.c) scanView.f201916e).f422474d;
                Point point2 = new Point(this.f2560b.f201915d.getWidth(), this.f2560b.f201915d.getHeight());
                scanView.getClass();
                Log.i("ScanView", "from " + point + " to " + point2);
                Matrix matrix = new Matrix();
                scanView.f201915d.getTransform(matrix);
                matrix.reset();
                Log.i("ScanView", "before matrix " + matrix);
                if (!point.equals(point2)) {
                    xc5.c cVar = (xc5.c) scanView.f201916e;
                    int i17 = cVar.f422479i;
                    Point point3 = cVar.f422476f;
                    int i18 = point3.x;
                    int i19 = point2.x;
                    int i26 = (i18 - i19) / 2;
                    int i27 = point3.y;
                    int i28 = point2.y;
                    int i29 = (i27 - i28) / 2;
                    if (i17 % 180 != 0) {
                        f16 = (i19 * 1.0f) / point.y;
                        f17 = (i28 * 1.0f) / point.x;
                        i16 = (i27 - i19) / 2;
                        i29 = (i18 - i28) / 2;
                    } else {
                        f16 = (i19 * 1.0f) / point.x;
                        f17 = (i28 * 1.0f) / point.y;
                        i16 = i26;
                    }
                    float fMax = Math.max(f16, f17);
                    Log.i("ScanView", "scaleX %f, scaleY %f, scale %f, dx %d, dy %d", Float.valueOf(f16), Float.valueOf(f17), Float.valueOf(fMax), Integer.valueOf(i16), Integer.valueOf(i29));
                    matrix.preScale(1.0f / f16, 1.0f / f17);
                    matrix.postScale(fMax, fMax);
                    matrix.postTranslate(-i16, -i29);
                    Log.i("ScanView", "after matrix " + matrix);
                }
                textureView.setTransform(matrix);
                j jVar = this.f2559a;
                if (jVar != null) {
                    jVar.d();
                }
            }
        }
    }

    @Override // xc5.k, xc5.n
    public void e() {
        j jVar = this.f2559a;
        if (jVar != null) {
            jVar.e();
        }
    }
}
