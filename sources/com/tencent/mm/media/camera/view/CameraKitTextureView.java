package com.tencent.mm.media.camera.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import em0.b;
import em0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ql0.z;
import sl0.i0;
import sl0.j0;
import sl0.l0;
import sl0.m0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/media/camera/view/CameraKitTextureView;", "Landroid/view/TextureView;", "Lem0/i;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lql0/z;", "kit", "Loh5/f0;", "setCameraKitEnv", "", "radius", "setCornerRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-camera_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class CameraKitTextureView extends TextureView implements i, TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public z f64861d;

    /* renamed from: e, reason: collision with root package name */
    public SurfaceTexture f64862e;

    /* renamed from: f, reason: collision with root package name */
    public int f64863f;

    /* renamed from: g, reason: collision with root package name */
    public int f64864g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraKitTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setSurfaceTextureListener(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        m2.j("MicroMsg.Camera.CameraKitTextureView", "[" + hashCode() + "]onSurfaceTextureAvailable", null);
        z zVar = this.f64861d;
        if (zVar != null) {
            m0 m0Var = (m0) zVar;
            m0Var.m("bindSurfaceTexture", new i0(m0Var, surface, null, null, null));
        }
        z zVar2 = this.f64861d;
        if (zVar2 != null) {
            m0 m0Var2 = (m0) zVar2;
            m0Var2.l("updateScreenSize", new l0(m0Var2, i16, i17, null));
        }
        this.f64862e = surface;
        this.f64863f = i16;
        this.f64864g = i17;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        m2.j("MicroMsg.Camera.CameraKitTextureView", "[" + hashCode() + "]onSurfaceTextureDestroyed", null);
        z zVar = this.f64861d;
        if (zVar != null) {
            m0 m0Var = (m0) zVar;
            m0Var.m("unbindSurface", new j0(m0Var, null));
        }
        this.f64862e = null;
        this.f64863f = 0;
        this.f64864g = 0;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        m2.j("MicroMsg.Camera.CameraKitTextureView", "[" + hashCode() + "]onSurfaceTextureSizeChanged", null);
        z zVar = this.f64861d;
        if (zVar != null) {
            m0 m0Var = (m0) zVar;
            m0Var.l("updateScreenSize", new l0(m0Var, i16, i17, null));
        }
        this.f64863f = i16;
        this.f64864g = i17;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
    }

    @Override // em0.i
    public void setCameraKitEnv(z zVar) {
        this.f64861d = zVar;
        SurfaceTexture surfaceTexture = this.f64862e;
        if (surfaceTexture == null || zVar == null) {
            return;
        }
        m0 m0Var = (m0) zVar;
        m0Var.m("bindSurfaceTexture", new i0(m0Var, surfaceTexture, Integer.valueOf(this.f64863f), Integer.valueOf(this.f64864g), null));
    }

    @Override // em0.i
    public void setCornerRadius(float f16) {
        if (f16 == 0.0f) {
            return;
        }
        setClipToOutline(true);
        setOutlineProvider(new b(f16));
    }
}
