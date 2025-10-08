package bd0;

import android.media.ImageReader;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import kotlinx.coroutines.t2;

/* loaded from: classes12.dex */
public final class a0 implements ImageReader.OnImageAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f14205d;

    public a0(c0 c0Var) {
        this.f14205d = c0Var;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) throws Throwable {
        FlutterRenderer renderer;
        Log.i("MicroMsg.FlutterOffscreenSurface", "on image available");
        c0 c0Var = this.f14205d;
        c0Var.f14230b.setOnImageAvailableListener(null, null);
        if (c0Var.f14231c) {
            return;
        }
        FlutterEngine flutterEngine = c0Var.f14232d;
        if (flutterEngine != null && (renderer = flutterEngine.getRenderer()) != null) {
            renderer.pauseRenderingToSurface(c0Var.f14230b.getSurface());
        }
        ((t2) c0Var.f14233e).T(oh5.f0.f319900a);
        di5.a aVar = c0Var.f14234f;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
