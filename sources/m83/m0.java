package m83;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f303485d;

    public m0(v0 v0Var) {
        this.f303485d = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View backgroundView;
        Canvas canvasLockCanvas;
        if (this.f303485d.F || (backgroundView = this.f303485d.getBackgroundView()) == null) {
            return;
        }
        v0 v0Var = this.f303485d;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        k screenFuncConfig = v0Var.getScreenFuncConfig();
        boolean zContains = screenFuncConfig != null ? screenFuncConfig.f303458c.contains(11) : false;
        synchronized (v0Var) {
            int measuredWidth = backgroundView.getMeasuredWidth() - (backgroundView.getMeasuredWidth() % 4);
            int measuredHeight = backgroundView.getMeasuredHeight() - (backgroundView.getMeasuredHeight() % 4);
            if (measuredWidth > 0 && measuredHeight > 0) {
                if (v0Var.f303528v == null) {
                    v0Var.f303528v = new q83.g(measuredWidth, measuredHeight, new t0(v0Var));
                }
                q83.g gVar = v0Var.f303528v;
                if (gVar != null) {
                    gVar.b(measuredWidth, measuredHeight);
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                Surface surface = v0Var.f303529w;
                if (surface != null && (canvasLockCanvas = surface.lockCanvas(null)) != null) {
                    canvasLockCanvas.drawPaint(new Paint());
                    canvasLockCanvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                    if (!zContains) {
                        backgroundView.draw(canvasLockCanvas);
                    }
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    k1 k1Var = v0Var.f303516g;
                    if (k1Var != null) {
                        k1Var.f303464e = (k1Var.f303464e + jElapsedRealtime3) / 2;
                    }
                    long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                    c cVar = v0Var.f303523q;
                    if (cVar != null) {
                        cVar.a(canvasLockCanvas);
                    }
                    long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime4;
                    k1 k1Var2 = v0Var.f303516g;
                    if (k1Var2 != null) {
                        k1Var2.f303463d = (k1Var2.f303463d + jElapsedRealtime5) / 2;
                    }
                    Surface surface2 = v0Var.f303529w;
                    if (surface2 != null) {
                        surface2.unlockCanvasAndPost(canvasLockCanvas);
                    }
                }
            }
        }
        k1 mScreenReportData = v0Var.getMScreenReportData();
        if (mScreenReportData == null) {
            return;
        }
        k1 mScreenReportData2 = v0Var.getMScreenReportData();
        mScreenReportData.f303462c = ((mScreenReportData2 != null ? mScreenReportData2.f303462c : 0L) + (SystemClock.elapsedRealtime() - jElapsedRealtime)) / 2;
    }
}
