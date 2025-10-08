package ks3;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import y64.f0;

/* loaded from: classes4.dex */
public final class o implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public long f293986d = -1;

    /* renamed from: e, reason: collision with root package name */
    public Surface f293987e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f293988f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f293989g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AdThumbPlayerVideoView f293990h;

    public o(AdThumbPlayerVideoView adThumbPlayerVideoView) {
        this.f293990h = adThumbPlayerVideoView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SurfaceTexture surfaceTexture2;
        SurfaceTexture surfaceTexture3;
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293990h;
        m2.j(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "onSurfaceTextureAvailable\uff1a " + surfaceTexture + '(' + i16 + " x " + i17 + ')', null);
        if (this.f293987e != null) {
            m2.s(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "surface is already valid", null);
            if (Build.VERSION.SDK_INT >= 26 && (surfaceTexture3 = this.f293988f) != null) {
                surfaceTexture3.isReleased();
            }
            if (adThumbPlayerVideoView.getNeedReuseSurface() && (surfaceTexture2 = this.f293988f) != null) {
                adThumbPlayerVideoView.setSurfaceTexture(surfaceTexture2);
            }
            SnsMethodCalculate.markEndTimeMs("onSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
            return;
        }
        if (adThumbPlayerVideoView.getNeedReuseSurface()) {
            this.f293988f = surfaceTexture;
        } else {
            Surface surface = this.f293987e;
            if (surface != null) {
                surface.release();
            }
        }
        this.f293987e = new Surface(surfaceTexture);
        SnsMethodCalculate.markStartTimeMs("access$getPlayer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        y64.c cVar = adThumbPlayerVideoView.f153295i;
        SnsMethodCalculate.markEndTimeMs("access$getPlayer$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        if (cVar != null) {
            ((f0) cVar).setSurface(this.f293987e, 1);
        }
        SnsMethodCalculate.markStartTimeMs("access$setFirstFrameNotified$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        adThumbPlayerVideoView.f153302s = false;
        SnsMethodCalculate.markEndTimeMs("access$setFirstFrameNotified$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markStartTimeMs("access$setVideoCenter", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        adThumbPlayerVideoView.s();
        SnsMethodCalculate.markEndTimeMs("access$setVideoCenter", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        SnsMethodCalculate.markStartTimeMs("access$getSeekTarget$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        Double d16 = adThumbPlayerVideoView.f153298o;
        SnsMethodCalculate.markEndTimeMs("access$getSeekTarget$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        if (d16 != null) {
            adThumbPlayerVideoView.a(d16.doubleValue(), AdThumbPlayerVideoView.m(adThumbPlayerVideoView));
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureDestroyed", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293990h;
        m2.s(AdThumbPlayerVideoView.n(adThumbPlayerVideoView), "onSurfaceTextureDestroyed", null);
        if (!adThumbPlayerVideoView.getNeedReuseSurface()) {
            Surface surface = this.f293987e;
            if (surface != null) {
                surface.release();
            }
            this.f293987e = null;
            SnsMethodCalculate.markStartTimeMs("access$setFirstFrameNotified$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
            adThumbPlayerVideoView.f153302s = false;
            SnsMethodCalculate.markEndTimeMs("access$setFirstFrameNotified$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        }
        if (adThumbPlayerVideoView.getNeedReuseSurface() && this.f293989g) {
            SnsMethodCalculate.markEndTimeMs("onSurfaceTextureDestroyed", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureDestroyed", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureSizeChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j(AdThumbPlayerVideoView.n(this.f293990h), "onSurfaceTextureSizeChanged: " + i16 + " x " + i17, null);
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureSizeChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f293986d = surface.getTimestamp();
        AdThumbPlayerVideoView adThumbPlayerVideoView = this.f293990h;
        d dVarK = AdThumbPlayerVideoView.k(adThumbPlayerVideoView);
        dVarK.getClass();
        SnsMethodCalculate.markStartTimeMs("getNextFrameUpdated", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        di5.a aVar = dVarK.f293973c;
        SnsMethodCalculate.markEndTimeMs("getNextFrameUpdated", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        if (aVar != null) {
            aVar.invoke();
            d dVarK2 = AdThumbPlayerVideoView.k(adThumbPlayerVideoView);
            dVarK2.getClass();
            SnsMethodCalculate.markStartTimeMs("setNextFrameUpdated", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
            dVarK2.f293973c = null;
            SnsMethodCalculate.markEndTimeMs("setNextFrameUpdated", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$Callbacks");
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$SurfaceListener");
    }
}
