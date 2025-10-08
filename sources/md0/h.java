package md0;

import com.tencent.mm.flutter.ui.FlutterViewEngine;
import io.flutter.Log;

/* loaded from: classes12.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FlutterViewEngine f303901d;

    public h(FlutterViewEngine flutterViewEngine) {
        this.f303901d = flutterViewEngine;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = f.f303896d;
        FlutterViewEngine flutterViewEngine = this.f303901d;
        FlutterViewEngine.a(flutterViewEngine, fVar);
        if (flutterViewEngine.C == 0) {
            flutterViewEngine.C = System.currentTimeMillis();
            Log.i(flutterViewEngine.D, "mark snapshotRenderMills:" + flutterViewEngine.C);
        }
    }
}
