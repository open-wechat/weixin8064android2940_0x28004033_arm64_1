package ke;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineLogic;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class m0 extends c {

    /* renamed from: a, reason: collision with root package name */
    public final w f288651a;

    /* renamed from: b, reason: collision with root package name */
    public final int f288652b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f288653c;

    /* renamed from: d, reason: collision with root package name */
    public final z f288654d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f288655e;

    /* renamed from: f, reason: collision with root package name */
    public q2 f288656f;

    public m0(w flutterView, int i16) {
        kotlin.jvm.internal.o.g(flutterView, "flutterView");
        this.f288651a = flutterView;
        this.f288652b = i16;
        flutterView.setEnableSwitchSurface(true);
        this.f288654d = z.f288731e;
        this.f288655e = kotlinx.coroutines.y0.b();
    }

    @Override // ke.x
    public void a(boolean z16) {
        n(RenderMode.surface, z16);
    }

    @Override // ke.x
    public void b(boolean z16) {
        FlutterRenderer attachedRenderer;
        int i16 = z16 ? 0 : 4;
        w wVar = this.f288651a;
        wVar.setVisibility(i16);
        if (!z16 || (attachedRenderer = wVar.getAttachedRenderer()) == null) {
            return;
        }
        m2.j("SkylineFlutterViewWrapperSwapRenderSurfaceImpl", "setRenderSurfaceVisible " + this.f288652b + ", visible:" + z16 + ", displaying:" + attachedRenderer.isDisplayingFlutterUi(), null);
        if (attachedRenderer.isDisplayingFlutterUi()) {
            return;
        }
        attachedRenderer.requestDrawLastFrame();
    }

    @Override // ke.x
    public void c() {
        w wVar = this.f288651a;
        SkylineLogic.detachFlutterView(wVar);
        g.f288603a.c(wVar);
    }

    @Override // ke.x
    public void d(boolean z16) {
        n(RenderMode.texture, z16);
    }

    @Override // ke.x
    public void e() {
        int i16 = this.f288652b;
        w wVar = this.f288651a;
        SkylineLogic.attachFlutterEngine(i16, wVar);
        l(i16);
        FlutterRenderer attachedRenderer = wVar.getAttachedRenderer();
        if (attachedRenderer == null) {
            return;
        }
        attachedRenderer.setCheckSurfaceOnStopOrPause(true);
    }

    @Override // ke.x
    public void f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f288651a.d(context);
    }

    @Override // ke.x
    public void h() {
        FlutterRenderer attachedRenderer;
        w wVar = this.f288651a;
        if (wVar.f288714f.isAvailableForRendering()) {
            FlutterRenderer attachedRenderer2 = wVar.getAttachedRenderer();
            if (!((attachedRenderer2 == null || attachedRenderer2.isDisplayingFlutterUi()) ? false : true) || (attachedRenderer = wVar.getAttachedRenderer()) == null) {
                return;
            }
            attachedRenderer.startRenderingToSurface(wVar.getRenderSurface().getRenderSurface(), false);
        }
    }

    @Override // ke.x
    public z i() {
        return this.f288654d;
    }

    @Override // ke.x
    public void j(d dVar) {
        m(this.f288651a, dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(io.flutter.embedding.android.RenderMode r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ke.m0.n(io.flutter.embedding.android.RenderMode, boolean):void");
    }

    @Override // ke.x
    public void setBackgroundColor(int i16) {
        this.f288651a.setBackgroundColor(i16);
    }
}
