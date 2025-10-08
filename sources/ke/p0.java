package ke;

import android.view.Choreographer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes8.dex */
public final class p0 implements FlutterUiDisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Choreographer.FrameCallback f288676a;

    public p0(Choreographer.FrameCallback frameCallback) {
        this.f288676a = frameCallback;
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiDisplayed() {
        Choreographer.getInstance().postFrameCallback(this.f288676a);
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiNoLongerDisplayed() {
    }
}
