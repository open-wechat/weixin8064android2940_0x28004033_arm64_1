package ke;

import io.flutter.embedding.engine.renderer.FlutterRenderer;

/* loaded from: classes8.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FlutterRenderer f288619d;

    /* renamed from: e */
    public final /* synthetic */ i0 f288620e;

    public h0(FlutterRenderer flutterRenderer, i0 i0Var) {
        this.f288619d = flutterRenderer;
        this.f288620e = i0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f288619d.removeIsDisplayingFlutterUiListener(this.f288620e);
    }
}
