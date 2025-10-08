package md0;

import android.graphics.SurfaceTexture;
import com.tencent.mm.flutter.ui.FlutterViewEngine;
import io.flutter.Log;

/* loaded from: classes12.dex */
public final class i extends a {

    /* renamed from: d */
    public boolean f303902d;

    /* renamed from: e */
    public boolean f303903e;

    /* renamed from: f */
    public final /* synthetic */ FlutterViewEngine f303904f;

    public i(FlutterViewEngine flutterViewEngine) {
        this.f303904f = flutterViewEngine;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        Log.i(this.f303904f.D, "onSurfaceTextureAvailable:" + surface);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        Log.i(this.f303904f.D, "onSurfaceTextureDestroyed:" + surface);
        return true;
    }

    @Override // md0.a, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        boolean z16 = this.f303902d;
        FlutterViewEngine flutterViewEngine = this.f303904f;
        if (!z16) {
            FlutterViewEngine.a(flutterViewEngine, f.f303897e);
            this.f303902d = true;
        }
        if (!flutterViewEngine.f64151z) {
            flutterViewEngine.f64151z = true;
            Log.i(flutterViewEngine.D, "onSurfaceTextureUpdated first called");
        }
        if (flutterViewEngine.f() && !this.f303903e) {
            Log.i(flutterViewEngine.D, "onSurfaceTextureUpdated, try switchToSurfaceView");
            flutterViewEngine.k();
            this.f303903e = true;
        }
        if (flutterViewEngine.f() || !flutterViewEngine.A) {
            return;
        }
        Log.i(flutterViewEngine.D, "onSurfaceTextureUpdated switchToSurfaceViewWaitTextureViewUpdate");
        flutterViewEngine.k();
    }
}
