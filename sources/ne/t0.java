package ne;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Paint;
import android.os.Build;
import android.os.Looper;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.q3;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes12.dex */
public class t0 extends FrameLayout implements ma5.a {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f310648p = 0;

    /* renamed from: d, reason: collision with root package name */
    public WindowInsets f310649d;

    /* renamed from: e, reason: collision with root package name */
    public final u f310650e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f310651f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f310652g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f310653h;

    /* renamed from: i, reason: collision with root package name */
    public final q3 f310654i;

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f310655m;

    /* renamed from: n, reason: collision with root package name */
    public final FlutterUiDisplayListener f310656n;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f310657o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f310650e = new u(this);
        this.f310653h = new LinkedHashSet();
        this.f310654i = new q3(Looper.getMainLooper());
        this.f310655m = new o0(this);
        this.f310656n = new p0(this);
        this.f310657o = new r0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        super.dispatchTouchEvent(ev5);
        if (this.f310652g && (ev5.getAction() == 0 || ev5.getAction() == 5)) {
            q3 q3Var = this.f310654i;
            q3Var.removeCallbacks(this.f310657o);
            Runnable runnable = this.f310655m;
            q3Var.removeCallbacks(runnable);
            ((o0) runnable).run();
        }
        return !this.f310653h.isEmpty();
    }

    public final boolean getEnabledSnapshotCover() {
        return this.f310652g;
    }

    public final u getFlutterViewportMetricsCompat$luggage_skyline_ext_release() {
        return this.f310650e;
    }

    public final View.OnApplyWindowInsetsListener getNoInterceptOnApplyWindowInsetsListener() {
        return this.f310651f;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        FlutterRenderer renderer;
        Bitmap bitmap;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Iterator it = this.f310653h.iterator();
        while (true) {
            if (!it.hasNext()) {
                renderer = null;
                break;
            }
            FlutterEngine attachedFlutterEngine = ((FlutterView) it.next()).getAttachedFlutterEngine();
            renderer = attachedFlutterEngine != null ? attachedFlutterEngine.getRenderer() : null;
            if (renderer != null) {
                break;
            }
        }
        if (renderer == null || (bitmap = renderer.getBitmap()) == null || bitmap.isRecycled()) {
            return true;
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return true;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets insets) {
        kotlin.jvm.internal.o.g(insets, "insets");
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(insets);
        if (!(!this.f310653h.isEmpty())) {
            this.f310649d = new WindowInsets(windowInsetsOnApplyWindowInsets);
            int i16 = Build.VERSION.SDK_INT;
            u uVar = this.f310650e;
            FlutterRenderer.ViewportMetrics viewportMetrics = uVar.f310659a;
            if (i16 == 29) {
                Insets systemGestureInsets = insets.getSystemGestureInsets();
                viewportMetrics.systemGestureInsetTop = systemGestureInsets.top;
                viewportMetrics.systemGestureInsetRight = systemGestureInsets.right;
                viewportMetrics.systemGestureInsetBottom = systemGestureInsets.bottom;
                viewportMetrics.systemGestureInsetLeft = systemGestureInsets.left;
            }
            View view = uVar.f310660b;
            boolean z16 = (view.getWindowSystemUiVisibility() & 4) == 0;
            boolean z17 = (view.getWindowSystemUiVisibility() & 2) == 0;
            if (i16 >= 30) {
                int iNavigationBars = z17 ? 0 | WindowInsets.Type.navigationBars() : 0;
                if (z16) {
                    iNavigationBars |= WindowInsets.Type.statusBars();
                }
                Insets insets2 = insets.getInsets(iNavigationBars);
                viewportMetrics.viewPaddingTop = insets2.top;
                viewportMetrics.viewPaddingRight = insets2.right;
                viewportMetrics.viewPaddingBottom = insets2.bottom;
                viewportMetrics.viewPaddingLeft = insets2.left;
                Insets insets3 = insets.getInsets(WindowInsets.Type.ime());
                viewportMetrics.viewInsetTop = insets3.top;
                viewportMetrics.viewInsetRight = insets3.right;
                viewportMetrics.viewInsetBottom = insets3.bottom;
                viewportMetrics.viewInsetLeft = insets3.left;
                Insets insets4 = insets.getInsets(WindowInsets.Type.systemGestures());
                viewportMetrics.systemGestureInsetTop = insets4.top;
                viewportMetrics.systemGestureInsetRight = insets4.right;
                viewportMetrics.systemGestureInsetBottom = insets4.bottom;
                viewportMetrics.systemGestureInsetLeft = insets4.left;
                DisplayCutout displayCutout = insets.getDisplayCutout();
                if (displayCutout != null) {
                    Insets waterfallInsets = displayCutout.getWaterfallInsets();
                    viewportMetrics.viewPaddingTop = Math.max(Math.max(viewportMetrics.viewPaddingTop, waterfallInsets.top), displayCutout.getSafeInsetTop());
                    viewportMetrics.viewPaddingRight = Math.max(Math.max(viewportMetrics.viewPaddingRight, waterfallInsets.right), displayCutout.getSafeInsetRight());
                    viewportMetrics.viewPaddingBottom = Math.max(Math.max(viewportMetrics.viewPaddingBottom, waterfallInsets.bottom), displayCutout.getSafeInsetBottom());
                    viewportMetrics.viewPaddingLeft = Math.max(Math.max(viewportMetrics.viewPaddingLeft, waterfallInsets.left), displayCutout.getSafeInsetLeft());
                }
            } else {
                t tVar = t.NONE;
                t tVar2 = t.LEFT;
                t tVar3 = t.RIGHT;
                t tVar4 = t.BOTH;
                if (!z17) {
                    Context context = view.getContext();
                    int i17 = context.getResources().getConfiguration().orientation;
                    Object obj = u3.j.f369215a;
                    int rotation = ((WindowManager) u3.f.b(context, WindowManager.class)).getDefaultDisplay().getRotation();
                    if (i17 == 2) {
                        if (rotation == 1) {
                            tVar = tVar3;
                        } else if (rotation == 3) {
                            tVar = tVar2;
                        } else if (rotation == 0 || rotation == 2) {
                            tVar = tVar4;
                        }
                    }
                }
                viewportMetrics.viewPaddingTop = z16 ? insets.getSystemWindowInsetTop() : 0;
                viewportMetrics.viewPaddingRight = (tVar == tVar3 || tVar == tVar4) ? 0 : insets.getSystemWindowInsetRight();
                viewportMetrics.viewPaddingBottom = (z17 && uVar.a(insets) == 0) ? insets.getSystemWindowInsetBottom() : 0;
                viewportMetrics.viewPaddingLeft = (tVar == tVar2 || tVar == tVar4) ? 0 : insets.getSystemWindowInsetLeft();
                viewportMetrics.viewInsetTop = 0;
                viewportMetrics.viewInsetRight = 0;
                viewportMetrics.viewInsetBottom = uVar.a(insets);
                viewportMetrics.viewInsetLeft = 0;
            }
            int i18 = viewportMetrics.viewPaddingTop;
        }
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f310651f;
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsetsOnApplyWindowInsets);
        }
        kotlin.jvm.internal.o.f(windowInsetsOnApplyWindowInsets, "also(...)");
        return windowInsetsOnApplyWindowInsets;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof FlutterView) {
            this.f310653h.add(view);
            WindowInsets windowInsets = this.f310649d;
            if (windowInsets != null) {
                ((FlutterView) view).dispatchApplyWindowInsets(windowInsets);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof FlutterView) {
            this.f310653h.remove(view);
        }
    }

    public final void setEnabledSnapshotCover(boolean z16) {
        this.f310652g = z16;
        if (z16) {
            return;
        }
        q3 q3Var = this.f310654i;
        q3Var.removeCallbacks(this.f310657o);
        q3Var.removeCallbacks(this.f310655m);
    }

    public final void setNoInterceptOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f310651f = onApplyWindowInsetsListener;
    }
}
