package ke;

import io.flutter.embedding.engine.renderer.SwapRenderSurface;

/* loaded from: classes12.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwapRenderSurface f288695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f288696e;

    public u(SwapRenderSurface swapRenderSurface, w wVar) {
        this.f288695d = swapRenderSurface;
        this.f288696e = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f288696e;
        if (kotlin.jvm.internal.o.b(this.f288695d, wVar.f288715g)) {
            wVar.getClass();
            w.c(wVar);
        }
    }
}
