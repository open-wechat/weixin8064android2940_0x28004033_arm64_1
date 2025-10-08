package qf5;

import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes12.dex */
public class e implements FlutterUiDisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlutterView f336558a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f336559b;

    public e(n nVar, FlutterView flutterView) {
        this.f336559b = nVar;
        this.f336558a = flutterView;
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiDisplayed() {
        final FlutterRenderer attachedRenderer = this.f336558a.getAttachedRenderer();
        if (attachedRenderer != null) {
            attachedRenderer.removeIsDisplayingFlutterUiListener(this);
            attachedRenderer.onNextFrameDisplayed(new Runnable() { // from class: qf5.e$$a
                @Override // java.lang.Runnable
                public final void run() {
                    attachedRenderer.requestDrawLastFrame();
                }
            });
            this.f336559b.f336588i.postDelayed(new Runnable() { // from class: qf5.e$$b
                @Override // java.lang.Runnable
                public final void run() {
                    final FlutterRenderer flutterRenderer = attachedRenderer;
                    flutterRenderer.onNextFrameDisplayed(new Runnable() { // from class: qf5.e$$c
                        @Override // java.lang.Runnable
                        public final void run() {
                            flutterRenderer.requestDrawLastFrame();
                        }
                    });
                    flutterRenderer.requestDrawLastFrame();
                }
            }, 100L);
            attachedRenderer.requestDrawLastFrame();
        }
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiNoLongerDisplayed() {
        FlutterRenderer attachedRenderer = this.f336558a.getAttachedRenderer();
        if (attachedRenderer != null) {
            attachedRenderer.removeIsDisplayingFlutterUiListener(this);
        }
    }
}
