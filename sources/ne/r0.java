package ne;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes12.dex */
public final class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t0 f310632d;

    public r0(t0 t0Var) {
        this.f310632d = t0Var;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ne.q0] */
    @Override // java.lang.Runnable
    public final void run() {
        FlutterEngine attachedFlutterEngine;
        FlutterRenderer renderer;
        final t0 t0Var = this.f310632d;
        FlutterView flutterView = (FlutterView) ph5.n0.W(t0Var.f310653h);
        Bitmap bitmap = (flutterView == null || (attachedFlutterEngine = flutterView.getAttachedFlutterEngine()) == null || (renderer = attachedFlutterEngine.getRenderer()) == null) ? null : renderer.getBitmap();
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        t0Var.setForeground(new BitmapDrawable(t0Var.getResources(), bitmap));
        if (flutterView != null) {
            flutterView.removeOnFirstFrameRenderedListener((FlutterUiDisplayListener) new kotlin.jvm.internal.y(t0Var) { // from class: ne.q0
                @Override // kotlin.jvm.internal.y, ki5.s
                public Object get() {
                    return ((t0) this.receiver).f310656n;
                }
            }.get());
        }
    }
}
