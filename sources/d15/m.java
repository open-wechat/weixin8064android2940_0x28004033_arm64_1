package d15;

import android.R;
import android.content.Context;
import android.util.TypedValue;
import android.view.SurfaceView;
import android.view.Window;
import android.widget.FrameLayout;

/* loaded from: classes9.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f207523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Window f207524e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f207525f;

    public m(v vVar, Window window, FrameLayout frameLayout) {
        this.f207523d = vVar;
        this.f207524e = window;
        this.f207525f = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceView surfaceView;
        if (this.f207523d.f207550a.f207479a == b.f207474e) {
            Context context = this.f207524e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.windowIsTranslucent, typedValue, true);
            if (!(typedValue.data != 0) || (surfaceView = (SurfaceView) this.f207525f.findViewById(com.tencent.mm.R.id.r8u)) == null) {
                return;
            }
            surfaceView.setVisibility(8);
        }
    }
}
