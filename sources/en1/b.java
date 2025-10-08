package en1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.ImageReader;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f222184a;

    /* renamed from: b, reason: collision with root package name */
    public final int f222185b;

    /* renamed from: c, reason: collision with root package name */
    public ImageReader f222186c;

    /* renamed from: d, reason: collision with root package name */
    public Surface f222187d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f222188e;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f222190g;

    /* renamed from: f, reason: collision with root package name */
    public final Object f222189f = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final Paint f222191h = new Paint();

    public b(int i16, int i17) {
        this.f222184a = i16;
        this.f222185b = i17;
    }

    public final void a() {
        Bitmap bitmap;
        synchronized (this.f222189f) {
            Surface surface = this.f222188e;
            if (surface != null && (bitmap = this.f222190g) != null) {
                try {
                    if (surface.isValid() && this.f222186c != null) {
                        Canvas canvasLockCanvas = surface.lockCanvas(null);
                        o.f(canvasLockCanvas, "lockCanvas(...)");
                        canvasLockCanvas.drawColor(-16777216);
                        canvasLockCanvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f222191h);
                        surface.unlockCanvasAndPost(canvasLockCanvas);
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.ScreenCastImageReader", "error happened " + e16.fillInStackTrace(), null);
                }
            }
        }
    }
}
