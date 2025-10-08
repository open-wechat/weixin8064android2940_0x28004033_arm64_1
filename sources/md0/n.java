package md0;

import com.tencent.mm.flutter.ui.FlutterViewEngine;
import io.flutter.Log;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes12.dex */
public final class n implements FlutterUiDisplayListener {

    /* renamed from: a */
    public final /* synthetic */ FlutterViewEngine f303910a;

    /* renamed from: b */
    public final /* synthetic */ FlutterRenderer f303911b;

    /* renamed from: c */
    public final /* synthetic */ di5.a f303912c;

    public n(FlutterViewEngine flutterViewEngine, FlutterRenderer flutterRenderer, di5.a aVar) {
        this.f303910a = flutterViewEngine;
        this.f303911b = flutterRenderer;
        this.f303912c = aVar;
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiDisplayed() {
        FlutterViewEngine flutterViewEngine = this.f303910a;
        Log.i(flutterViewEngine.D, "do switchToSurfaceView onFlutterUiDisplayed");
        this.f303911b.removeIsDisplayingFlutterUiListener(this);
        flutterViewEngine.B = null;
        this.f303912c.invoke();
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiNoLongerDisplayed() {
    }
}
