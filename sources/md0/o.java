package md0;

import com.tencent.mm.flutter.ui.FlutterViewEngine;
import io.flutter.Log;
import io.flutter.embedding.android.FlutterView;

/* loaded from: classes12.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterViewEngine f303913d;

    public o(FlutterViewEngine flutterViewEngine) {
        this.f303913d = flutterViewEngine;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterViewEngine flutterViewEngine = this.f303913d;
        Log.i(flutterViewEngine.D, "do switchToSurfaceView onNextFrameDisplayed");
        flutterViewEngine.f64149x = false;
        FlutterView flutterView = flutterViewEngine.f64140o;
        if (flutterView != null) {
            flutterView.switchSurface(true);
        }
        FlutterViewEngine.a(flutterViewEngine, f.f303898f);
        if (flutterViewEngine.C == 0) {
            flutterViewEngine.C = System.currentTimeMillis();
            Log.i(flutterViewEngine.D, "mark snapshotRenderMills:" + flutterViewEngine.C);
        }
    }
}
