package ke;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.skyline.SkylineLogic;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.engine.FlutterEngine;

/* loaded from: classes12.dex */
public final class y extends c {

    /* renamed from: a, reason: collision with root package name */
    public final w f288725a;

    /* renamed from: b, reason: collision with root package name */
    public final int f288726b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f288727c;

    /* renamed from: d, reason: collision with root package name */
    public final z f288728d;

    public y(w flutterView, int i16, ViewGroup parent) {
        kotlin.jvm.internal.o.g(flutterView, "flutterView");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f288725a = flutterView;
        this.f288726b = i16;
        this.f288727c = parent;
        flutterView.getRenderMode();
        RenderMode renderMode = RenderMode.surface;
        flutterView.setEnableSwitchSurface(false);
        this.f288728d = z.f288730d;
    }

    @Override // ke.x
    public void a(boolean z16) {
        w wVar = this.f288725a;
        wVar.setTranslationX(0.0f);
        ViewParent parent = wVar.getParent();
        ViewGroup viewGroup = this.f288727c;
        if (!kotlin.jvm.internal.o.b(parent, viewGroup)) {
            ViewParent parent2 = wVar.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(wVar);
            }
            viewGroup.addView(wVar);
        }
        e();
    }

    @Override // ke.x
    public void b(boolean z16) {
        this.f288725a.setVisibility(z16 ? 0 : 4);
    }

    @Override // ke.x
    public void c() {
        w wVar = this.f288725a;
        SkylineLogic.detachFlutterView(wVar);
        g.f288603a.c(wVar);
    }

    @Override // ke.x
    public void d(boolean z16) {
        w wVar = this.f288725a;
        wVar.setTranslationX(-wVar.getWidth());
        SkylineLogic.detachFlutterView(wVar);
        ViewParent parent = wVar.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(wVar);
        }
    }

    @Override // ke.x
    public void e() {
        w wVar = this.f288725a;
        FlutterEngine attachedFlutterEngine = wVar.getAttachedFlutterEngine();
        int i16 = this.f288726b;
        if (attachedFlutterEngine == null || !kotlin.jvm.internal.o.b(attachedFlutterEngine, SkylineLogic.getFlutterEngine(i16))) {
            SkylineLogic.attachFlutterEngine(i16, wVar);
            l(i16);
        }
    }

    @Override // ke.x
    public void f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f288725a.d(context);
    }

    @Override // ke.x
    public z i() {
        return this.f288728d;
    }

    @Override // ke.x
    public void j(d dVar) {
        m(this.f288725a, dVar);
    }

    @Override // ke.x
    public void setBackgroundColor(int i16) {
        this.f288725a.setBackgroundColor(i16);
    }
}
