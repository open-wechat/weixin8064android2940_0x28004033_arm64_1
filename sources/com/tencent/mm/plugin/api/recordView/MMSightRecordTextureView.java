package com.tencent.mm.plugin.api.recordView;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMTextureView;

/* loaded from: classes10.dex */
class MMSightRecordTextureView extends MMTextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: h, reason: collision with root package name */
    public g f70383h;

    /* renamed from: i, reason: collision with root package name */
    public f f70384i;

    public MMSightRecordTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setSurfaceTextureListener(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.MMSightRecordTextureViewImpl", "onSurfaceTextureAvailable, surface: %s, width: %s, height: %s", surfaceTexture, Integer.valueOf(i16), Integer.valueOf(i17));
        this.f70383h = new g();
        this.f70384i = new f(surfaceTexture, this.f70383h);
        this.f70383h.a(i16, i17);
        this.f70384i.f70402m = true;
        this.f70384i.start();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) throws InterruptedException {
        this.f70384i.f70402m = false;
        try {
            this.f70384i.join();
        } catch (InterruptedException e16) {
            m2.n("MicroMsg.MMSightRecordTextureViewImpl", e16, "onSurfaceTextureDestroyed error: %s", e16.getMessage());
        }
        this.f70384i = null;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.MMSightRecordTextureViewImpl", "onSurfaceTextureSizeChanged, surface: %s, width: %s, height: %s", surfaceTexture, Integer.valueOf(i16), Integer.valueOf(i17));
        this.f70383h.a(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public MMSightRecordTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setSurfaceTextureListener(this);
    }
}
