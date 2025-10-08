package d74;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class c1 implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public long f208574d = -1;

    /* renamed from: e, reason: collision with root package name */
    public Surface f208575e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerVideoView f208576f;

    public c1(ThumbPlayerVideoView thumbPlayerVideoView) {
        this.f208576f = thumbPlayerVideoView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208576f;
        m2.j(thumbPlayerVideoView.f164601h, "onSurfaceTextureAvailable\uff1a " + surfaceTexture + '(' + i16 + " x " + i17 + ')', null);
        Surface surface = this.f208575e;
        if (surface != null) {
            m2.s(thumbPlayerVideoView.f164601h, "surface is already valid", null);
            return;
        }
        if (surface != null) {
            surface.release();
        }
        Surface surface2 = new Surface(surfaceTexture);
        this.f208575e = surface2;
        y64.c cVar = thumbPlayerVideoView.f164602i;
        if (cVar != null) {
            ((y64.f0) cVar).setSurface(surface2, 1);
        }
        thumbPlayerVideoView.f164609s = false;
        thumbPlayerVideoView.o();
        Double d16 = thumbPlayerVideoView.f164605o;
        if (d16 != null) {
            thumbPlayerVideoView.a(d16.doubleValue(), thumbPlayerVideoView.f164604n);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208576f;
        m2.s(thumbPlayerVideoView.f164601h, "onSurfaceTextureDestroyed", null);
        Surface surface = this.f208575e;
        if (surface != null) {
            surface.release();
        }
        this.f208575e = null;
        thumbPlayerVideoView.f164609s = false;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j(this.f208576f.f164601h, "onSurfaceTextureSizeChanged: " + i16 + " x " + i17, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f208574d = surface.getTimestamp();
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208576f;
        di5.a aVar = thumbPlayerVideoView.f164607q.f208637c;
        if (aVar != null) {
            aVar.invoke();
            thumbPlayerVideoView.f164607q.f208637c = null;
        }
    }
}
