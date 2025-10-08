package xa1;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.m;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.OpenMaterialWebView;
import com.tencent.mm.ui.vas.VASActivity;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d implements wa1.b, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f421808d;

    /* renamed from: e, reason: collision with root package name */
    public View f421809e;

    /* renamed from: f, reason: collision with root package name */
    public final g f421810f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f421811g;

    /* renamed from: h, reason: collision with root package name */
    public ViewTreeObserver f421812h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f421813i;

    /* renamed from: m, reason: collision with root package name */
    public int f421814m;

    /* JADX WARN: Multi-variable type inference failed */
    public d(Context context, di5.l contentViewConfigureAction) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(contentViewConfigureAction, "contentViewConfigureAction");
        this.f421808d = context;
        g gVar = new g(context);
        this.f421810f = gVar;
        this.f421811g = oh5.h.b(oh5.i.f319905f, new c(this));
        OpenMaterialWebView openMaterialWebView = new OpenMaterialWebView(context instanceof VASActivity ? ((VASActivity) context).getContainerActivity() : context);
        contentViewConfigureAction.invoke(openMaterialWebView);
        gVar.f421818f.setContentView(openMaterialWebView);
        gVar.setOnDismissListener(new a(this));
        final b bVar = new b(this);
        androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        if (yVar != null) {
            yVar.getLifecycle().a(new androidx.lifecycle.v() { // from class: com.tencent.mm.lifecycle.MMLifecycleExtensionKt$addOnDestroyObserver$1
                @Override // androidx.lifecycle.v
                public void onStateChanged(y source, m event) {
                    o.g(source, "source");
                    o.g(event, "event");
                    if (event == m.ON_DESTROY) {
                        source.getLifecycle().c(this);
                        bVar.invoke();
                    }
                }
            });
        }
    }

    public final void a() {
        ViewTreeObserver viewTreeObserver = this.f421812h;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                View view = (View) this.f421811g.getValue();
                viewTreeObserver = view != null ? view.getViewTreeObserver() : null;
                this.f421812h = viewTreeObserver;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            this.f421812h = null;
        }
    }

    @Override // c65.a
    public void dead() {
        this.f421810f.f421818f.dead();
    }

    public void hide() {
        Context context = this.f421808d;
        boolean z16 = context instanceof Activity;
        g gVar = this.f421810f;
        if (!z16 || ((Activity) context).isFinishing() || ((Activity) context).isDestroyed()) {
            gVar.dismiss();
        } else {
            gVar.dismiss();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.f421810f.isShowing()) {
            View view = (View) this.f421811g.getValue();
            boolean z16 = true;
            if (!(view == null || !(view.isShown() || view.getVisibility() == 0))) {
                boolean z17 = this.f421813i;
                Context context = this.f421808d;
                if (z17 == (2 == context.getResources().getConfiguration().orientation)) {
                    if (this.f421814m == (context instanceof Activity ? ((Activity) context).getWindowManager().getDefaultDisplay().getRotation() : 0)) {
                        z16 = false;
                    }
                }
                if (!z16) {
                    return;
                }
            }
            hide();
        }
    }
}
