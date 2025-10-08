package ke;

import android.view.SurfaceHolder;
import io.flutter.embedding.android.FlutterSurfaceView;

/* loaded from: classes12.dex */
public final class o implements SurfaceHolder.Callback {

    /* renamed from: d */
    public final /* synthetic */ w f288669d;

    /* renamed from: e */
    public final /* synthetic */ FlutterSurfaceView f288670e;

    public o(w wVar, FlutterSurfaceView flutterSurfaceView) {
        this.f288669d = wVar;
        this.f288670e = flutterSurfaceView;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        w wVar = this.f288669d;
        if (kotlin.jvm.internal.o.b(wVar.getRenderSurface(), this.f288670e)) {
            w.c(wVar);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
