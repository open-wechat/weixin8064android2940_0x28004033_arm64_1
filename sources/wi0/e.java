package wi0;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePreviewView f392186d;

    public e(LivePreviewView livePreviewView) {
        this.f392186d = livePreviewView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        LivePreviewView livePreviewView = this.f392186d;
        m2.j(livePreviewView.f64607d, "onSurfaceTextureAvailable " + surface, null);
        l lVar = livePreviewView.f64612i;
        if (lVar != null) {
        }
        p pVar = livePreviewView.f64613m;
        if (pVar != null) {
        }
        di5.a aVar = livePreviewView.f64615o;
        if (aVar != null) {
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        m2.j(this.f392186d.f64607d, "onSurfaceTextureDestroyed " + surface, null);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        LivePreviewView livePreviewView = this.f392186d;
        m2.j(livePreviewView.f64607d, "onSurfaceTextureSizeChanged width is " + i16 + " and height is " + i17 + ' ' + surface, null);
        p pVar = livePreviewView.f64613m;
        if (pVar != null) {
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
        m2.j(this.f392186d.f64607d, "onSurfaceTextureUpdated " + surface, null);
    }
}
