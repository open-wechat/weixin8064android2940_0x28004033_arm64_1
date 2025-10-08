package ki0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import ri0.r1;
import ri0.u1;

/* loaded from: classes3.dex */
public class y implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f289684d;

    public y(c0 c0Var, u1 u1Var) {
        this.f289684d = u1Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("TRTCRemoteUserManager", "customRender onSurfaceTextureAvailable, size:[%s, %s]", Integer.valueOf(i16), Integer.valueOf(i17));
        Surface surface = new Surface(surfaceTexture);
        u1 u1Var = this.f289684d;
        u1Var.b(surface, false);
        u1Var.d(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m2.j("TRTCRemoteUserManager", "customRender onSurfaceTextureDestroyed", null);
        u1 u1Var = this.f289684d;
        u1Var.getClass();
        u1Var.c(new r1(u1Var));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("TRTCRemoteUserManager", "customRender onSurfaceTextureSizeChanged, size:[%s, %s]", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f289684d.d(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
