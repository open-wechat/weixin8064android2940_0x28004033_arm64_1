package ne;

import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes8.dex */
public final class r1 implements FlutterUiDisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlutterRenderer f310633a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f310634b;

    public r1(FlutterRenderer flutterRenderer, Runnable runnable) {
        this.f310633a = flutterRenderer;
        this.f310634b = runnable;
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiDisplayed() {
        this.f310633a.removeIsDisplayingFlutterUiListener(this);
        this.f310634b.run();
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiNoLongerDisplayed() {
    }
}
