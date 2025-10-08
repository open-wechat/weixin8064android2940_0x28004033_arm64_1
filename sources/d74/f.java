package d74;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.plugin.thumbplayer.view.MMMvVideoLayout;
import com.tencent.mm.plugin.thumbplayer.view.MMThumbPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class f implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ MMMvVideoLayout f208585d;

    public f(MMMvVideoLayout mMMvVideoLayout) {
        this.f208585d = mMMvVideoLayout;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        MMMvVideoLayout mMMvVideoLayout = this.f208585d;
        m2.j(mMMvVideoLayout.f164517d, "onSurfaceTextureAvailable, surface:" + surface.hashCode() + ", width:" + i16 + ", height:" + i17 + ", enableEffect:" + mMMvVideoLayout.f164528r, null);
        mMMvVideoLayout.f164527q = surface;
        mMMvVideoLayout.getEffector().f(i16, i17);
        if (mMMvVideoLayout.f164528r) {
            mMMvVideoLayout.getEffector().c(surface);
            return;
        }
        mMMvVideoLayout.f164529s = surface;
        Surface surface2 = mMMvVideoLayout.f164530t;
        if (surface2 != null && surface2 != null) {
            surface2.release();
        }
        mMMvVideoLayout.f164530t = new Surface(mMMvVideoLayout.f164529s);
        y64.v currentPlayer = mMMvVideoLayout.getCurrentPlayer();
        if (currentPlayer != null) {
            currentPlayer.J(mMMvVideoLayout.f164530t, true);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Surface surface2;
        kotlin.jvm.internal.o.g(surface, "surface");
        MMMvVideoLayout mMMvVideoLayout = this.f208585d;
        m2.j(mMMvVideoLayout.f164517d, "onSurfaceTextureDestroyed, surface:" + surface.hashCode() + ' ' + mMMvVideoLayout.c(), null);
        mMMvVideoLayout.f164527q = null;
        if (!mMMvVideoLayout.f164528r && (surface2 = mMMvVideoLayout.f164530t) != null) {
            surface2.release();
        }
        y64.v currentPlayer = mMMvVideoLayout.getCurrentPlayer();
        if (currentPlayer == null) {
            return true;
        }
        y64.b.f(currentPlayer, null, false, 2, null);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        MMMvVideoLayout mMMvVideoLayout = this.f208585d;
        m2.j(mMMvVideoLayout.f164517d, "onSurfaceTextureSizeChanged " + surface + ", size:[" + i16 + ',' + i17 + ']', null);
        mMMvVideoLayout.f164527q = surface;
        mMMvVideoLayout.getEffector().f(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        MMMvVideoLayout mMMvVideoLayout = this.f208585d;
        MMThumbPlayerTextureView mMThumbPlayerTextureView = mMMvVideoLayout.textureView;
        if (mMThumbPlayerTextureView != null) {
            mMThumbPlayerTextureView.setAlpha(1.0f);
        }
        mMMvVideoLayout.f164527q = surface;
    }
}
