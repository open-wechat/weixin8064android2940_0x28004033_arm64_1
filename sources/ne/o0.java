package ne;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes12.dex */
public final class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t0 f310622d;

    public o0(t0 t0Var) {
        this.f310622d = t0Var;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ne.n0] */
    @Override // java.lang.Runnable
    public final void run() {
        final t0 t0Var = this.f310622d;
        Drawable foreground = t0Var.getForeground();
        BitmapDrawable bitmapDrawable = foreground instanceof BitmapDrawable ? (BitmapDrawable) foreground : null;
        Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
        t0Var.setForeground(null);
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            } catch (Exception unused) {
            }
        }
        FlutterView flutterView = (FlutterView) ph5.n0.W(t0Var.f310653h);
        if (flutterView != null) {
            flutterView.removeOnFirstFrameRenderedListener((FlutterUiDisplayListener) new kotlin.jvm.internal.y(t0Var) { // from class: ne.n0
                @Override // kotlin.jvm.internal.y, ki5.s
                public Object get() {
                    return ((t0) this.receiver).f310656n;
                }
            }.get());
        }
    }
}
