package uf5;

import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes12.dex */
public class b implements FlutterUiDisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f372728a;

    public b(a aVar) {
        this.f372728a = aVar;
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiDisplayed() {
        this.f372728a.f372718c.onFlutterUiDisplayed();
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiNoLongerDisplayed() {
    }
}
