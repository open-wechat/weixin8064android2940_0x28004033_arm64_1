package com.tencent.mm.plugin.finder.view;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* loaded from: classes13.dex */
public final class pk implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ qk f124805d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f124806e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f124807f;

    public pk(qk qkVar, di5.l lVar, di5.a aVar) {
        this.f124805d = qkVar;
        this.f124806e = lVar;
        this.f124807f = aVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        qk qkVar = this.f124805d;
        com.tencent.mm.sdk.platformtools.q3 q3Var = qkVar.f124855k;
        if (q3Var != null) {
            q3Var.post(new ok(qkVar, surface, this.f124806e, this.f124807f));
        } else {
            kotlin.jvm.internal.o.o("handler");
            throw null;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f124805d.d();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
