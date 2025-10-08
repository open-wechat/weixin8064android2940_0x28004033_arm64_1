package ke;

import android.content.Context;
import com.tencent.skyline.SkylineLogic;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.engine.FlutterEngine;

/* loaded from: classes12.dex */
public final class n0 extends c {

    /* renamed from: a, reason: collision with root package name */
    public final w f288665a;

    /* renamed from: b, reason: collision with root package name */
    public final int f288666b;

    /* renamed from: c, reason: collision with root package name */
    public final z f288667c;

    public n0(w flutterView, int i16) {
        kotlin.jvm.internal.o.g(flutterView, "flutterView");
        this.f288665a = flutterView;
        this.f288666b = i16;
        flutterView.getRenderMode();
        RenderMode renderMode = RenderMode.surface;
        flutterView.setEnableSwitchSurface(false);
        this.f288667c = z.f288733g;
    }

    @Override // ke.x
    public void a(boolean z16) {
    }

    @Override // ke.x
    public void b(boolean z16) {
        this.f288665a.setVisibility(z16 ? 0 : 4);
    }

    @Override // ke.x
    public void c() {
        w wVar = this.f288665a;
        SkylineLogic.detachFlutterView(wVar);
        g.f288603a.c(wVar);
    }

    @Override // ke.x
    public void d(boolean z16) {
    }

    @Override // ke.x
    public void e() {
        w wVar = this.f288665a;
        FlutterEngine attachedFlutterEngine = wVar.getAttachedFlutterEngine();
        int i16 = this.f288666b;
        if (attachedFlutterEngine == null || !kotlin.jvm.internal.o.b(attachedFlutterEngine, SkylineLogic.getFlutterEngine(i16))) {
            SkylineLogic.attachFlutterEngine(i16, wVar);
            l(i16);
        }
    }

    @Override // ke.x
    public void f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f288665a.d(context);
    }

    @Override // ke.x
    public z i() {
        return this.f288667c;
    }

    @Override // ke.x
    public void j(d dVar) {
        m(this.f288665a, dVar);
    }

    @Override // ke.x
    public void setBackgroundColor(int i16) {
        this.f288665a.setBackgroundColor(i16);
    }
}
