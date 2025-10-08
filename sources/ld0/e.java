package ld0;

import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes12.dex */
public final class e implements FlutterUiDisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f297502a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f297503b;

    public e(di5.a aVar, g gVar) {
        this.f297502a = aVar;
        this.f297503b = gVar;
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiDisplayed() {
        this.f297502a.invoke();
        this.f297503b.f297511f.removeIsDisplayingFlutterUiListener(this);
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiNoLongerDisplayed() {
    }
}
