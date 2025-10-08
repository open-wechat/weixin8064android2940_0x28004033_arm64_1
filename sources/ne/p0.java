package ne;

import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes8.dex */
public final class p0 implements FlutterUiDisplayListener {

    /* renamed from: a */
    public final /* synthetic */ t0 f310627a;

    public p0(t0 t0Var) {
        this.f310627a = t0Var;
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiDisplayed() {
        t0 t0Var = this.f310627a;
        t0Var.f310654i.removeCallbacks(t0Var.f310655m);
        t0Var.f310654i.post(t0Var.f310655m);
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiNoLongerDisplayed() {
    }
}
