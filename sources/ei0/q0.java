package ei0;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class q0 implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221468d;

    public q0(v0 v0Var) {
        this.f221468d = v0Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("MicroMsg.LiveCore", "docMode onSurfaceTextureAvailable, surface:" + surface + ", size:[" + i16 + ", " + i17 + ']', null);
        v0 v0Var = this.f221468d;
        LivePreviewView livePreviewView = v0Var.f221505u;
        TextureView cameraView = livePreviewView != null ? livePreviewView.getCameraView() : null;
        if (cameraView != null) {
            cameraView.setSurfaceTextureListener(null);
        }
        v0Var.f221499r.b(surface, v0Var.J());
        v0Var.f221499r.k(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("MicroMsg.LiveCore", "docMode onSurfaceTextureDestroyed", null);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("MicroMsg.LiveCore", "docMode onSurfaceTextureSizeChanged, surface:" + surface + ", size:[" + i16 + ", " + i17 + ']', null);
        this.f221468d.f221499r.k(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
