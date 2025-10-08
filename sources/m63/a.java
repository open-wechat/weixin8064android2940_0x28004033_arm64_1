package m63;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;
import com.tencent.mm.plugin.mmplayer.render.MMSurfaceViewRender;
import com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import j63.d;
import j63.e;
import j63.f;
import j63.g;
import j63.h;
import j63.i;
import j63.j;
import j63.k;
import j63.l;
import j63.m;
import j63.n;
import j63.o;
import j63.q;
import j63.s;
import oh5.f0;

/* loaded from: classes14.dex */
public final class a implements TextureView.SurfaceTextureListener, n63.a, k, d, n, i, m, e, g, h, j, f, l {

    /* renamed from: d */
    public final /* synthetic */ MMVideoFrameLayout f302887d;

    public a(MMVideoFrameLayout mMVideoFrameLayout) {
        this.f302887d = mMVideoFrameLayout;
    }

    @Override // j63.d
    public void a(o mp5) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        MMVideoFrameLayout mMVideoFrameLayout = this.f302887d;
        m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.onInfo#onBufferingEnd() pos:" + mMVideoFrameLayout.getCurrentPlayMs(), null);
        mMVideoFrameLayout.c();
    }

    @Override // j63.d
    public void b(o mp5) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        MMVideoFrameLayout mMVideoFrameLayout = this.f302887d;
        m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.onInfo#onBufferingStart() pos:" + mMVideoFrameLayout.getCurrentPlayMs(), null);
        o63.b mediaSource = mMVideoFrameLayout.getMediaSource();
        mMVideoFrameLayout.d(mediaSource != null ? mediaSource.f316882a : null);
    }

    @Override // j63.i
    public void c(o mp5, int i16, long j16, long j17, Object obj) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        MMVideoFrameLayout mMVideoFrameLayout = this.f302887d;
        m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.onInfo() what:" + i16 + " arg1:" + j16 + " arg2:" + j17 + " extraObject:" + obj, null);
        if (i16 == 105) {
            m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.onInfo#firstAudioFrameRendered", null);
        } else if (i16 == 108) {
            m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.onInfo#firstVideoFrameRenderedAfterSurfaceChange", null);
            n63.b bVar = mMVideoFrameLayout.renderView;
            MMSurfaceViewRender mMSurfaceViewRender = bVar instanceof MMSurfaceViewRender ? (MMSurfaceViewRender) bVar : null;
            if (mMSurfaceViewRender != null) {
                mMSurfaceViewRender.post(new b(mMVideoFrameLayout));
            }
        } else if (i16 == 150) {
            mMVideoFrameLayout.m();
        } else if (i16 == 204) {
            int i17 = (int) j16;
            mMVideoFrameLayout.getClass();
            String fTPPTag = mMVideoFrameLayout.getFTPPTag();
            StringBuilder sb6 = new StringBuilder("FTPP.onInfo#videoDecodeType:");
            sb6.append(i17);
            sb6.append(' ');
            o63.b bVar2 = mMVideoFrameLayout.mediaSource;
            sb6.append(bVar2 != null ? bVar2.f316882a : null);
            m2.j(fTPPTag, sb6.toString(), null);
        } else if (i16 == 502) {
            mMVideoFrameLayout.getClass();
        } else if (i16 == 1006 && (obj instanceof TPPlayerMsg.TPDownLoadProgressInfo)) {
            m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.onInfo#downloadProgressUpdate: " + ((TPPlayerMsg.TPDownLoadProgressInfo) obj).playableDurationMS, null);
        }
        mMVideoFrameLayout.getClass();
    }

    @Override // j63.j
    public void d(o mp5, long j16, long j17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        this.f302887d.l(mp5, j16, j17);
    }

    @Override // j63.h
    public void e(o mp5) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        MMVideoFrameLayout mMVideoFrameLayout = this.f302887d;
        m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.onInfo#firstVideoFrameRendered", null);
        mMVideoFrameLayout.j("onFirstFrameRendered", mMVideoFrameLayout.f139981q);
    }

    @Override // j63.n
    public void f(o player, int i16, int i17) {
        kotlin.jvm.internal.o.g(player, "player");
        MMVideoFrameLayout mMVideoFrameLayout = this.f302887d;
        m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.OnVideoSizeChanged() width:" + i16 + " height:" + i17, null);
        n63.b renderView = mMVideoFrameLayout.getRenderView();
        if (renderView != null) {
            renderView.a(i16, i17);
        }
        mMVideoFrameLayout.n(i16, i17);
    }

    @Override // j63.m
    public void g(o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        MMVideoFrameLayout mMVideoFrameLayout = this.f302887d;
        m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.onStateChange() preState:" + i16 + " curState:" + i17, null);
        m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.handleOnStateChange", null);
    }

    @Override // j63.k
    public void h(o mp5, s mediaInfo) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        this.f302887d.k(mp5, mediaInfo);
    }

    @Override // j63.e
    public void i(o player) {
        kotlin.jvm.internal.o.g(player, "player");
        this.f302887d.e();
    }

    @Override // j63.g
    public void j(o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        this.f302887d.i(mp5, i16, i17);
    }

    @Override // j63.l
    public void k(o mp5) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        MMVideoFrameLayout mMVideoFrameLayout = this.f302887d;
        String fTPPTag = mMVideoFrameLayout.getFTPPTag();
        StringBuilder sb6 = new StringBuilder("FTPP.onInfo#handleOnSeekComplete ");
        o63.b bVar = mMVideoFrameLayout.mediaSource;
        sb6.append(bVar != null ? bVar.f316882a : null);
        m2.j(fTPPTag, sb6.toString(), null);
    }

    public void l(Object surface) {
        SurfaceTexture surfaceTexture;
        kotlin.jvm.internal.o.g(surface, "surface");
        boolean z16 = surface instanceof SurfaceTexture;
        MMVideoFrameLayout mMVideoFrameLayout = this.f302887d;
        if (!z16) {
            if (!(surface instanceof SurfaceHolder)) {
                m2.s(mMVideoFrameLayout.getFTPPTag(), "FTPP.onSurfaceAvailable() width:" + mMVideoFrameLayout.getWidth() + " height:" + mMVideoFrameLayout.getHeight() + " surface:" + surface, null);
                return;
            }
            SurfaceHolder surfaceHolder = (SurfaceHolder) surface;
            int i16 = MMVideoFrameLayout.f139970s;
            m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.handleOnSurfaceHolderAvailable() width:" + mMVideoFrameLayout.getWidth() + " height:" + mMVideoFrameLayout.getHeight() + " surfaceHolder:" + surfaceHolder.hashCode(), null);
            ((q) mMVideoFrameLayout.getOnePlayContext()).f277647b = surfaceHolder.getSurface();
            mMVideoFrameLayout.getPlayer().setSurface(surfaceHolder.getSurface());
            mMVideoFrameLayout.s();
            return;
        }
        SurfaceTexture surfaceTexture2 = (SurfaceTexture) surface;
        if (!(mMVideoFrameLayout.renderView instanceof MMTextureViewRender)) {
            m2.j(mMVideoFrameLayout.getFTPPTag(), "handleOnSurfaceAvailable return for renderView:" + mMVideoFrameLayout.renderView, null);
            return;
        }
        String fTPPTag = mMVideoFrameLayout.getFTPPTag();
        StringBuilder sb6 = new StringBuilder("FTPP.handleOnSurfaceAvailable() width:");
        sb6.append(mMVideoFrameLayout.getWidth());
        sb6.append(" height:");
        sb6.append(mMVideoFrameLayout.getHeight());
        sb6.append(" surfaceTexture:");
        sb6.append(surfaceTexture2.hashCode());
        sb6.append(" curSurfaceTexture:");
        SurfaceTexture surfaceTexture3 = mMVideoFrameLayout.f139980p;
        sb6.append(surfaceTexture3 != null ? Integer.valueOf(surfaceTexture3.hashCode()) : null);
        m2.j(fTPPTag, sb6.toString(), null);
        mMVideoFrameLayout.getOnePlayContext().getClass();
        if (((q) mMVideoFrameLayout.getOnePlayContext()).f277647b == null || (surfaceTexture = mMVideoFrameLayout.f139980p) == null) {
            mMVideoFrameLayout.f139980p = surfaceTexture2;
            ((q) mMVideoFrameLayout.getOnePlayContext()).f277647b = new Surface(surfaceTexture2);
            mMVideoFrameLayout.getPlayer().setSurface(((q) mMVideoFrameLayout.getOnePlayContext()).f277647b);
            mMVideoFrameLayout.s();
            return;
        }
        Boolean boolValueOf = Build.VERSION.SDK_INT < 26 ? Boolean.FALSE : Boolean.valueOf(surfaceTexture.isReleased());
        String fTPPTag2 = mMVideoFrameLayout.getFTPPTag();
        StringBuilder sb7 = new StringBuilder("FTPP.handleOnSurfaceAvailable() return for surface:");
        Surface surface2 = ((q) mMVideoFrameLayout.getOnePlayContext()).f277647b;
        sb7.append(surface2 != null ? Integer.valueOf(surface2.hashCode()) : null);
        sb7.append(" valid:");
        Surface surface3 = ((q) mMVideoFrameLayout.getOnePlayContext()).f277647b;
        sb7.append(surface3 != null ? Boolean.valueOf(surface3.isValid()) : null);
        sb7.append(" released:");
        sb7.append(boolValueOf);
        m2.j(fTPPTag2, sb7.toString(), null);
        n63.b bVar = mMVideoFrameLayout.renderView;
        kotlin.jvm.internal.o.e(bVar, "null cannot be cast to non-null type com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender");
        SurfaceTexture surfaceTexture4 = mMVideoFrameLayout.f139980p;
        kotlin.jvm.internal.o.d(surfaceTexture4);
        ((MMTextureViewRender) bVar).setSurfaceTexture(surfaceTexture4);
    }

    public void m(Object surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j(this.f302887d.getFTPPTag(), "FTPP.onSurfaceChange  surface:" + surface.hashCode() + ' ' + i16 + ' ' + i17, null);
    }

    public boolean n(Object surface) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(surface, "surface");
        MMVideoFrameLayout mMVideoFrameLayout = this.f302887d;
        f0 f0Var2 = null;
        m2.j(mMVideoFrameLayout.getFTPPTag(), "FTPP.onSurfaceDestroy  surface:" + surface.hashCode(), null);
        if (surface instanceof SurfaceTexture) {
            return false;
        }
        if (!(surface instanceof SurfaceHolder)) {
            m2.s(mMVideoFrameLayout.getFTPPTag(), "FTPP.onSurfaceDestroy() surface:" + surface, null);
            return false;
        }
        mMVideoFrameLayout.getPlayer().setSurface(null);
        lt0.d dVar = mMVideoFrameLayout.f139977m;
        Object renderView = mMVideoFrameLayout.getRenderView();
        dVar.getClass();
        if ((renderView instanceof MMSurfaceViewRender ? (MMSurfaceViewRender) renderView : null) == null) {
            m2.j(dVar.b(), "captureFrame return for renderView:" + renderView + '.', null);
            return false;
        }
        View viewFindViewWithTag = dVar.f300297a.findViewWithTag("MMSurfaceViewSwitchHelper.COVER_VIEW");
        f0 f0Var3 = f0.f319900a;
        if (viewFindViewWithTag != null) {
            m2.s(dVar.b(), "showCoverBitmap return for duplicated.", null);
            f0Var = f0Var3;
        } else {
            f0Var = null;
        }
        if (f0Var != null) {
            return false;
        }
        Bitmap bitmap = dVar.f300301e;
        if (bitmap != null) {
            dVar.c((View) renderView, bitmap, " captureFrame success.");
            f0Var2 = f0Var3;
        }
        if (f0Var2 != null) {
            return false;
        }
        dVar.c((View) renderView, dVar.f300300d, "captureFrame fail.");
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j(this.f302887d.getFTPPTag(), "FTPP.onSurfaceTextureAvailable  surfaceTexture:" + surfaceTexture.hashCode() + ' ' + i16 + ' ' + i17, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j(this.f302887d.getFTPPTag(), "FTPP.onSurfaceTextureDestroyed() surfaceTexture:" + surfaceTexture.hashCode(), null);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j(this.f302887d.getFTPPTag(), "FTPP.onSurfaceTextureSizeChanged  surfaceTexture:" + surfaceTexture.hashCode() + ' ' + i16 + ' ' + i17, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f302887d.getClass();
    }
}
