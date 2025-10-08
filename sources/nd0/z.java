package nd0;

import android.app.Activity;
import android.content.Context;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import io.flutter.Log;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes12.dex */
public final class z implements FlutterPlugin, ActivityAware {

    /* renamed from: d */
    public MethodChannel f310089d;

    /* renamed from: e */
    public Activity f310090e;

    /* renamed from: f */
    public i f310091f;

    /* renamed from: g */
    public boolean f310092g;

    /* renamed from: h */
    public FlutterView f310093h;

    public final void a(double d16) {
        MethodChannel methodChannel = this.f310089d;
        if (methodChannel != null) {
            methodChannel.invokeMethod("didScroll", Double.valueOf(d16));
        }
    }

    public final View b(ViewGroup viewGroup, Class cls) {
        View viewB;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (cls.isInstance(childAt)) {
                return (View) cls.cast(childAt);
            }
            if ((childAt instanceof ViewGroup) && (viewB = b((ViewGroup) childAt, cls)) != null) {
                return viewB;
            }
        }
        return null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        i iVar;
        Window window;
        Window window2;
        Window window3;
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f310090e = binding.getActivity();
        ViewConfiguration.get(binding.getActivity()).getScaledTouchSlop();
        Activity activity = this.f310090e;
        decorView = null;
        View decorView = null;
        if (!(((activity == null || (window3 = activity.getWindow()) == null) ? null : window3.getDecorView()) instanceof ViewGroup)) {
            StringBuilder sb6 = new StringBuilder("attach decor view error, decor view is ");
            Activity activity2 = this.f310090e;
            if (activity2 != null && (window2 = activity2.getWindow()) != null) {
                decorView = window2.getDecorView();
            }
            sb6.append(decorView);
            Log.w("NativeScrollViewPlugin", sb6.toString());
            return;
        }
        Activity activity3 = this.f310090e;
        ViewGroup viewGroup = (ViewGroup) ((activity3 == null || (window = activity3.getWindow()) == null) ? null : window.getDecorView());
        if (viewGroup != null) {
            FlutterView flutterView = this.f310093h;
            if (flutterView == null) {
                flutterView = (FlutterView) b(viewGroup, FlutterView.class);
            }
            this.f310093h = flutterView;
        }
        if (this.f310091f == null) {
            Context applicationContext = binding.getActivity().getApplicationContext();
            kotlin.jvm.internal.o.f(applicationContext, "getApplicationContext(...)");
            i iVar2 = new i(applicationContext);
            this.f310091f = iVar2;
            iVar2.f310036n = this;
            iVar2.f310029d.i(true);
            i iVar3 = this.f310091f;
            if (iVar3 != null) {
                iVar3.A = this.f310093h;
            }
            FlutterView flutterView2 = this.f310093h;
            ViewGroup viewGroup2 = (ViewGroup) (flutterView2 != null ? flutterView2.getParent() : null);
            if (viewGroup2 != null) {
                int iIndexOfChild = viewGroup2.indexOfChild(this.f310093h);
                i iVar4 = this.f310091f;
                int i16 = iIndexOfChild + 1;
                FlutterView flutterView3 = this.f310093h;
                viewGroup2.addView(iVar4, i16, flutterView3 != null ? flutterView3.getLayoutParams() : null);
            }
            if (!this.f310092g || (iVar = this.f310091f) == null) {
                return;
            }
            iVar.B = true;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MethodChannel methodChannel = new MethodChannel(binding.getBinaryMessenger(), "nativeScroll");
        this.f310089d = methodChannel;
        methodChannel.setMethodCallHandler(new y(this));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f310090e = null;
        this.f310093h = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        i iVar = this.f310091f;
        if (iVar != null) {
            iVar.f310031f = 0;
            iVar.f310030e.forceFinished(true);
            iVar.f310032g = 0;
            VelocityTracker velocityTracker = iVar.f310044v;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            iVar.f310044v = null;
        }
        MethodChannel methodChannel = this.f310089d;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }
}
