package ai0;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.wxmm.v2helper;
import java.util.HashMap;
import yh0.m;
import yh0.o;

/* loaded from: classes13.dex */
public class h extends a {

    /* renamed from: k, reason: collision with root package name */
    public final String f3638k;

    /* renamed from: l, reason: collision with root package name */
    public TextureView f3639l;

    /* renamed from: m, reason: collision with root package name */
    public SurfaceTexture f3640m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f3641n;

    /* renamed from: o, reason: collision with root package name */
    public m f3642o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f3643p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3644q;

    public h(o oVar) {
        super(oVar);
        this.f3638k = "TextureView_Render_" + hashCode();
        this.f3639l = null;
        this.f3640m = null;
        this.f3641n = false;
        this.f3642o = null;
        this.f3643p = new HashMap();
        this.f3644q = false;
        this.f3641n = true;
    }

    @Override // ai0.b
    public Surface getSurface() {
        SurfaceTexture surfaceTexture = this.f3640m;
        if (surfaceTexture == null) {
            return null;
        }
        HashMap map = this.f3643p;
        if (map.get(surfaceTexture) == null) {
            map.put(this.f3640m, new Surface(this.f3640m));
        }
        return (Surface) map.get(this.f3640m);
    }

    @Override // ai0.a, ai0.b
    public void l(int i16, int i17) {
        super.l(i16, i17);
        m mVar = this.f3642o;
        if (mVar == null || this.f3625e == 1) {
            return;
        }
        mVar.g(this.f3621a, this.f3622b);
    }

    @Override // ai0.a, ai0.b
    public void release() {
        m2.j(this.f3638k, "release", null);
        if (qh0.g.f336979a.l()) {
            x3.h(new g(this));
        }
    }

    @Override // ai0.b
    public void reset() {
    }

    @Override // ai0.a, ai0.b
    public void s(boolean z16) {
        this.f3644q = z16;
    }

    @Override // ai0.a, ai0.b
    public void setRenderMode(int i16) {
        this.f3626f = i16;
        m2.j(this.f3638k, "setRenderMode: renderMode=" + i16, null);
        m mVar = this.f3642o;
        if (mVar == null || this.f3625e == 1) {
            return;
        }
        mVar.b(i16);
    }

    @Override // ai0.a, ai0.b
    public void setRenderRotation(int i16) {
        this.f3627g = i16;
        m mVar = this.f3642o;
        if (mVar == null || this.f3625e == 1) {
            return;
        }
        mVar.d(i16 % v2helper.VOIP_ENC_HEIGHT_LV1);
    }

    @Override // ai0.b
    public void startPlay() {
        this.f3641n = true;
        TXCloudVideoView tXCloudVideoView = this.f3630j;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.clearLog();
            this.f3630j.setVisibility(0);
        }
        TextureView textureView = this.f3639l;
        if (textureView != null) {
            textureView.setVisibility(0);
        }
    }

    @Override // ai0.b
    public void stopPlay(boolean z16) {
        m2.j(this.f3638k, "stopPlay saveTextureWhenStop: " + this.f3644q + " clearLastFrame = " + z16, null);
        if (!this.f3644q || z16) {
            this.f3641n = false;
        } else {
            this.f3641n = true;
        }
        this.f3644q = false;
        this.f3629i.K1(null);
        if (z16) {
            TXCloudVideoView tXCloudVideoView = this.f3630j;
            if (tXCloudVideoView != null) {
                tXCloudVideoView.setVisibility(8);
            }
            TextureView textureView = this.f3639l;
            if (textureView != null) {
                textureView.setVisibility(8);
            }
        }
    }

    @Override // ai0.a, ai0.b
    public boolean t(TXCloudVideoView tXCloudVideoView) {
        return tXCloudVideoView != null && tXCloudVideoView.getVideoView() == this.f3639l;
    }

    @Override // ai0.a, ai0.b
    public void u(TXCloudVideoView tXCloudVideoView) {
        TextureView videoView;
        o oVar = this.f3629i;
        TXCloudVideoView tXCloudVideoViewG0 = oVar.G0();
        if (tXCloudVideoViewG0 != null && tXCloudVideoViewG0 != tXCloudVideoView && (videoView = tXCloudVideoViewG0.getVideoView()) != null) {
            tXCloudVideoViewG0.removeView(videoView);
        }
        SurfaceTexture surfaceTextureS5 = oVar.s5();
        this.f3630j = tXCloudVideoView;
        if (tXCloudVideoView != null) {
            TextureView videoView2 = tXCloudVideoView.getVideoView();
            this.f3639l = videoView2;
            if (videoView2 == null) {
                TextureView textureView = new TextureView(this.f3630j.getContext());
                this.f3639l = textureView;
                this.f3630j.addVideoView(textureView);
                this.f3639l.setOpaque(false);
                this.f3639l.setTransform(new Matrix());
                this.f3639l.setScaleX(1.0f);
                this.f3639l.setScaleY(1.0f);
                this.f3639l.setRotation(0.0f);
            }
        }
        String str = "onViewRenderSet mSaveSurfaceTexture = " + surfaceTextureS5 + " mTextureView = " + this.f3639l;
        String str2 = this.f3638k;
        m2.j(str2, str, null);
        TextureView textureView2 = this.f3639l;
        if (textureView2 != null && surfaceTextureS5 == null) {
            textureView2.setSurfaceTextureListener(null);
        }
        if (this.f3639l.getWidth() != 0 && this.f3639l.getHeight() != 0) {
            this.f3640m = this.f3639l.getSurfaceTexture();
            this.f3621a = this.f3639l.getWidth();
            this.f3622b = this.f3639l.getHeight();
            m2.j(str2, "onViewRenderSet mSurfaceTexture = " + this.f3640m + " mViewWidth = " + this.f3621a + " mViewHeight = " + this.f3622b, null);
        }
        TextureView textureView3 = this.f3639l;
        if (textureView3 != null && this.f3625e != 1) {
            this.f3621a = textureView3.getWidth();
            this.f3622b = this.f3639l.getHeight();
            m mVar = new m(this.f3639l);
            this.f3642o = mVar;
            mVar.f(this.f3623c, this.f3624d);
            this.f3642o.g(this.f3621a, this.f3622b);
            this.f3642o.b(this.f3626f);
            this.f3642o.d(this.f3627g % v2helper.VOIP_ENC_HEIGHT_LV1);
        }
        this.f3639l.setSurfaceTextureListener(new f(this));
        if (surfaceTextureS5 != null) {
            if (this.f3640m != null) {
                surfaceTextureS5.release();
                oVar.K1(null);
                m2.j(str2, "not valid cacheSurfaceTexture use, use self " + this.f3639l.getSurfaceTexture() + ", cacheSurfaceTexture " + surfaceTextureS5, null);
                return;
            }
            m2.j(str2, "setSurfaceTexture from cacheSurfaceTexture " + this.f3639l + ", mSaveSurfaceTexture " + surfaceTextureS5, null);
            try {
                this.f3639l.setSurfaceTexture(surfaceTextureS5);
                this.f3640m = surfaceTextureS5;
            } catch (Exception e16) {
                m2.j(str2, "setSurfaceTexture error " + e16, null);
                this.f3640m = this.f3639l.getSurfaceTexture();
            }
        }
    }

    @Override // ai0.a, ai0.b
    public void v(int i16, int i17) {
        m mVar;
        boolean z16 = (this.f3623c == i16 && this.f3624d == i17) ? false : true;
        super.v(i16, i17);
        if (!z16 || (mVar = this.f3642o) == null || this.f3625e == 1) {
            return;
        }
        mVar.f(this.f3623c, this.f3624d);
    }
}
