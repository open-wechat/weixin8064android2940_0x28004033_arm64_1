package ke;

import android.view.SurfaceHolder;
import com.tencent.mm.sdk.platformtools.x3;
import io.flutter.embedding.engine.renderer.SwapRenderSurface;

/* loaded from: classes12.dex */
public final class v implements SurfaceHolder.Callback {

    /* renamed from: d */
    public final /* synthetic */ SwapRenderSurface f288706d;

    /* renamed from: e */
    public final /* synthetic */ w f288707e;

    public v(SwapRenderSurface swapRenderSurface, w wVar) {
        this.f288706d = swapRenderSurface;
        this.f288707e = wVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        x3.h(new u(this.f288706d, this.f288707e));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        w wVar = this.f288707e;
        if (kotlin.jvm.internal.o.b(this.f288706d, wVar.f288715g)) {
            wVar.getClass();
        }
    }
}
