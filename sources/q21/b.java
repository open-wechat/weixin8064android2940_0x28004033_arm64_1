package q21;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f332533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, AppBrandRuntime runtime) {
        super(context);
        o.g(context, "context");
        o.g(runtime, "runtime");
        this.f332533d = runtime;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackgroundColor(0);
    }

    public final AppBrandRuntime getRuntime() {
        return this.f332533d;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        o.g(event, "event");
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        return false;
    }
}
