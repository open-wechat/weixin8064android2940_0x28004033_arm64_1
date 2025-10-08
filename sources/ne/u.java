package ne;

import android.view.View;
import android.view.WindowInsets;
import io.flutter.embedding.engine.renderer.FlutterRenderer;

/* loaded from: classes12.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public final FlutterRenderer.ViewportMetrics f310659a = new FlutterRenderer.ViewportMetrics();

    /* renamed from: b, reason: collision with root package name */
    public final View f310660b;

    public u(View view) {
        this.f310660b = view;
    }

    public final int a(WindowInsets windowInsets) {
        if (windowInsets.getSystemWindowInsetBottom() < this.f310660b.getRootView().getHeight() * 0.18d) {
            return 0;
        }
        return windowInsets.getSystemWindowInsetBottom();
    }
}
