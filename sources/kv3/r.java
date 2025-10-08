package kv3;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes4.dex */
public class r implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ AdAlphaPlayerView f294302d;

    public r(AdAlphaPlayerView adAlphaPlayerView) {
        this.f294302d = adAlphaPlayerView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$8");
        w.e("AdAlphaPlayerView", "onSurfaceTextureAvailable " + surfaceTexture);
        int i18 = AdAlphaPlayerView.f153693u;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        AdAlphaPlayerView adAlphaPlayerView = this.f294302d;
        TextureView textureView = adAlphaPlayerView.f153696f;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        if (textureView.getSurfaceTexture() != surfaceTexture) {
            w.e("AdAlphaPlayerView", "onSurfaceTextureAvailable change surface " + surfaceTexture);
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            TextureView textureView2 = adAlphaPlayerView.f153696f;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            textureView2.setSurfaceTexture(surfaceTexture);
        }
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        TextureView textureView3 = adAlphaPlayerView.f153696f;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        SnsMethodCalculate.markStartTimeMs("startRenderPlay", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        w.a("AdAlphaPlayerView", "startPlay: width-" + i16 + " height-" + i17);
        SnsMethodCalculate.markStartTimeMs("setupRenderer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        if (adAlphaPlayerView.f153696f == null || i16 == 0 || i17 == 0) {
            SnsMethodCalculate.markStartTimeMs("w", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
            m2.s("AlphaPlayer_AdAlphaPlayerView", String.valueOf("setupRenderer failed: surface-" + textureView3 + ", width-" + i16 + ", height-" + i17), null);
            SnsMethodCalculate.markEndTimeMs("w", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.MtLog");
            SnsMethodCalculate.markEndTimeMs("setupRenderer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        } else {
            v vVar = new v(adAlphaPlayerView.getContext(), textureView3.getSurfaceTexture(), i16, i17, adAlphaPlayerView.f153700m);
            adAlphaPlayerView.f153694d = vVar;
            SnsMethodCalculate.markStartTimeMs("setRendererStatusChangeListener", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            vVar.f294284q = adAlphaPlayerView;
            SnsMethodCalculate.markEndTimeMs("setRendererStatusChangeListener", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.TextureSurfaceRenderer");
            SnsMethodCalculate.markEndTimeMs("setupRenderer", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        }
        SnsMethodCalculate.markEndTimeMs("startRenderPlay", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$8");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureDestroyed", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$8");
        w.e("AdAlphaPlayerView", "onSurfaceTextureDestroyed");
        ((t0) t0.f344539d).B(new q(this));
        AdAlphaPlayerView adAlphaPlayerView = this.f294302d;
        int i16 = AdAlphaPlayerView.f153693u;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        v vVar = adAlphaPlayerView.f153694d;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        if (vVar != null) {
            vVar.d();
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureDestroyed", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$8");
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureSizeChanged", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$8");
        w.a("AdAlphaPlayerView", "onSurfaceTextureSizeChanged width:" + i16 + " height:" + i17);
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureSizeChanged", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$8");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$8");
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$8");
    }
}
