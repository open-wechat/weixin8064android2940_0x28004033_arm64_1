package d74;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.plugin.thumbplayer.view.MMTPVideoLayout;
import com.tencent.mm.plugin.thumbplayer.view.MMThumbPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class o implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ MMTPVideoLayout f208623d;

    public o(MMTPVideoLayout mMTPVideoLayout) {
        this.f208623d = mMTPVideoLayout;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        MMTPVideoLayout mMTPVideoLayout = this.f208623d;
        m2.j(mMTPVideoLayout.f164548d, "onSurfaceTextureAvailable, surface:" + surface.hashCode() + ", width:" + i16 + ", height:" + i17 + ", enableEffect:" + mMTPVideoLayout.f164553i, null);
        mMTPVideoLayout.f164552h = surface;
        mMTPVideoLayout.getClass();
        mMTPVideoLayout.getClass();
        ((u64.h0) mMTPVideoLayout.getEffector()).f(i16, i17);
        if (mMTPVideoLayout.f164553i) {
            ((u64.h0) mMTPVideoLayout.getEffector()).c(surface);
            return;
        }
        mMTPVideoLayout.f164554m = surface;
        Surface surface2 = mMTPVideoLayout.f164555n;
        if (surface2 != null && surface2 != null) {
            surface2.release();
        }
        mMTPVideoLayout.f164555n = new Surface(mMTPVideoLayout.f164554m);
        y64.b player = mMTPVideoLayout.getPlayer();
        if (player != null) {
            ((y64.v) player).J(mMTPVideoLayout.f164555n, true);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Surface surface2;
        kotlin.jvm.internal.o.g(surface, "surface");
        MMTPVideoLayout mMTPVideoLayout = this.f208623d;
        m2.j(mMTPVideoLayout.f164548d, "onSurfaceTextureDestroyed, surface:" + surface.hashCode() + ", enableEffect:" + mMTPVideoLayout.f164553i, null);
        mMTPVideoLayout.f164552h = null;
        if (!mMTPVideoLayout.f164553i && (surface2 = mMTPVideoLayout.f164555n) != null) {
            surface2.release();
        }
        y64.b player = mMTPVideoLayout.getPlayer();
        if (player == null) {
            return true;
        }
        y64.b.f(player, null, false, 2, null);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        MMTPVideoLayout mMTPVideoLayout = this.f208623d;
        m2.j(mMTPVideoLayout.f164548d, "onSurfaceTextureSizeChanged, surface:" + surface.hashCode() + ", width:" + i16 + ", height:" + i17 + ", layout size:[" + mMTPVideoLayout.getWidth() + ',' + mMTPVideoLayout.getHeight() + ']', null);
        mMTPVideoLayout.f164552h = surface;
        mMTPVideoLayout.getClass();
        mMTPVideoLayout.getClass();
        ((u64.h0) mMTPVideoLayout.getEffector()).f(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        int i16 = MMTPVideoLayout.f164547p;
        MMTPVideoLayout mMTPVideoLayout = this.f208623d;
        MMThumbPlayerTextureView textureView = mMTPVideoLayout.getTextureView();
        if (textureView != null) {
            textureView.setAlpha(1.0f);
        }
        mMTPVideoLayout.f164552h = surface;
    }
}
