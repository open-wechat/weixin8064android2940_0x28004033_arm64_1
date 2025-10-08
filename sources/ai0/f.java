package ai0;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class f implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ h f3636d;

    public f(h hVar) {
        this.f3636d = hVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        h hVar = this.f3636d;
        SurfaceTexture surfaceTextureS5 = hVar.f3629i.s5();
        if (surfaceTextureS5 == null || hVar.f3639l.getSurfaceTexture() == surfaceTextureS5) {
            hVar.f3640m = surfaceTexture;
        } else {
            try {
                hVar.f3639l.setSurfaceTexture(surfaceTextureS5);
                hVar.f3640m = surfaceTextureS5;
                hVar.f3629i.K1(null);
            } catch (Exception e16) {
                m2.j(hVar.f3638k, "setSurfaceTexture error onSurfacetextureAvailable " + e16, null);
                hVar.f3640m = surfaceTexture;
            }
        }
        hVar.f3628h = true;
        hVar.l(i16, i17);
        m2.j(hVar.f3638k, "onSurfaceTextureAvailable surfaceTexture = " + surfaceTexture + " " + hVar.f3621a + " " + hVar.f3622b, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        h hVar = this.f3636d;
        if (hVar.f3641n) {
            hVar.f3629i.K1(surfaceTexture);
        } else {
            if (surfaceTexture == hVar.f3629i.s5()) {
                hVar.f3629i.K1(null);
            }
            hVar.f3640m = null;
        }
        m2.j(hVar.f3638k, "onSurfaceTextureDestroyed mSaveSurfaceTexture = " + hVar.f3629i.s5(), null);
        return hVar.f3629i.s5() == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        h hVar = this.f3636d;
        hVar.l(i16, i17);
        m2.j(hVar.f3638k, "onSurfaceTextureSizeChanged " + surfaceTexture + " " + hVar.f3621a + " " + hVar.f3622b, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
