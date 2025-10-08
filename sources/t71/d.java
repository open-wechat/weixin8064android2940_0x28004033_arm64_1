package t71;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;
import rd5.t0;

/* loaded from: classes14.dex */
public class d implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ AbstractVideoTextureView f361957d;

    public d(AbstractVideoTextureView abstractVideoTextureView) {
        this.f361957d = abstractVideoTextureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        AbstractVideoTextureView abstractVideoTextureView = this.f361957d;
        Surface surface = abstractVideoTextureView.f78745f;
        ((t0) t0.f344539d).g(new e(abstractVideoTextureView, surface));
        abstractVideoTextureView.f78745f = new Surface(surfaceTexture);
        abstractVideoTextureView.e("on texture available %d*%d mIsPrepared[%b] mSurface[%d] ", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(abstractVideoTextureView.f78747h), Integer.valueOf(abstractVideoTextureView.f78745f.hashCode()));
        m71.e eVar = abstractVideoTextureView.f78746g;
        if (eVar == null || !abstractVideoTextureView.f78747h) {
            abstractVideoTextureView.h();
        } else {
            eVar.setSurface(abstractVideoTextureView.f78745f);
            if (abstractVideoTextureView.H) {
                abstractVideoTextureView.f78746g.start();
            } else {
                abstractVideoTextureView.I = true;
                abstractVideoTextureView.f78746g.c(0.0f, 0.0f);
                abstractVideoTextureView.f78746g.start();
            }
            abstractVideoTextureView.H = false;
        }
        c0 c0Var = abstractVideoTextureView.f78755s;
        if (c0Var != null) {
            AbstractVideoView abstractVideoView = (AbstractVideoView) c0Var;
            abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "on surface available", new Object[0]);
            abstractVideoView.p(false);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        AbstractVideoTextureView abstractVideoTextureView = this.f361957d;
        abstractVideoTextureView.e("on texture destroyed mIsPrepared[%b]", Boolean.valueOf(abstractVideoTextureView.f78747h));
        Surface surface = abstractVideoTextureView.f78745f;
        ((t0) t0.f344539d).g(new e(abstractVideoTextureView, surface));
        abstractVideoTextureView.f78745f = null;
        if (abstractVideoTextureView.f78746g == null || !abstractVideoTextureView.f78747h) {
            abstractVideoTextureView.j();
            abstractVideoTextureView.H = false;
        } else if (abstractVideoTextureView.c()) {
            abstractVideoTextureView.H = true;
            abstractVideoTextureView.f78746g.pause();
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        int i18 = AbstractVideoTextureView.Q;
        AbstractVideoTextureView abstractVideoTextureView = this.f361957d;
        abstractVideoTextureView.e("on texture size changed width : " + i16 + " height : " + i17, new Object[0]);
        m71.e eVar = abstractVideoTextureView.f78746g;
        if (eVar != null && abstractVideoTextureView.f78747h && abstractVideoTextureView.f78748i == i16 && abstractVideoTextureView.f78749m == i17) {
            eVar.start();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        d0 d0Var;
        int i16 = AbstractVideoTextureView.Q;
        AbstractVideoTextureView abstractVideoTextureView = this.f361957d;
        abstractVideoTextureView.d("on surface texture updated", new Object[0]);
        if (abstractVideoTextureView.I) {
            m71.e eVar = abstractVideoTextureView.f78746g;
            if (eVar != null) {
                eVar.pause();
                if (abstractVideoTextureView.L) {
                    abstractVideoTextureView.f78746g.c(0.0f, 0.0f);
                } else {
                    abstractVideoTextureView.f78746g.c(1.0f, 1.0f);
                }
            }
            abstractVideoTextureView.I = false;
        }
        if (abstractVideoTextureView.G > 0 && (d0Var = abstractVideoTextureView.f78752p) != null) {
            AbstractVideoView abstractVideoView = (AbstractVideoView) d0Var;
            abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "onTextureUpdate ", new Object[0]);
            abstractVideoView.h();
            abstractVideoTextureView.f78752p = null;
        }
        abstractVideoTextureView.G = System.currentTimeMillis();
        if (abstractVideoTextureView.f78742J) {
            abstractVideoTextureView.e("flush surface pause now time[%d]", Integer.valueOf(abstractVideoTextureView.getCurrentPosition()));
            m71.e eVar2 = abstractVideoTextureView.f78746g;
            if (eVar2 != null) {
                eVar2.pause();
                abstractVideoTextureView.setMute(abstractVideoTextureView.L);
            }
            abstractVideoTextureView.f78742J = false;
        }
    }
}
