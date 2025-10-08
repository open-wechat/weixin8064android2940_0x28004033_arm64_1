package th0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import ri0.m0;
import ri0.r1;
import ri0.u1;

/* loaded from: classes3.dex */
public final class g implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f364381d;

    public g(u1 u1Var) {
        this.f364381d = u1Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.LiveCoreAnchor", "customRender onSurfaceTextureAvailable, size:[%s, %s]", Integer.valueOf(i16), Integer.valueOf(i17));
        u1 renderSurface = this.f364381d;
        kotlin.jvm.internal.o.f(renderSurface, "$renderSurface");
        m0.a(renderSurface, new Surface(surfaceTexture), false, 2, null);
        renderSurface.d(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.LiveCoreAnchor", "customRender onSurfaceTextureDestroyed", null);
        u1 u1Var = this.f364381d;
        u1Var.getClass();
        u1Var.c(new r1(u1Var));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.LiveCoreAnchor", "customRender onSurfaceTextureSizeChanged, size:[%s, %s]", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f364381d.d(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
