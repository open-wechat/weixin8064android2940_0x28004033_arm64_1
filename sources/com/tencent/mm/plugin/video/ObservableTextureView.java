package com.tencent.mm.plugin.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMTextureView;
import xa4.b;

/* loaded from: classes13.dex */
public class ObservableTextureView extends MMTextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: h, reason: collision with root package name */
    public b f165456h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f165457i;

    public ObservableTextureView(Context context) {
        super(context);
        this.f165457i = false;
        setSurfaceTextureListener(this);
        getSurfaceTexture();
    }

    @Override // android.view.TextureView
    public boolean isAvailable() {
        return this.f165457i;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.ObservableTextureView", "onSurfaceTextureAvailable", null);
        C();
        this.f165457i = true;
        b bVar = this.f165456h;
        if (bVar != null) {
            bVar.onSurfaceTextureAvailable(surfaceTexture, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m2.j("MicroMsg.ObservableTextureView", "onSurfaceTextureDestroyed", null);
        this.f165457i = false;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void setTextureChangeCallback(b bVar) {
        this.f165456h = bVar;
    }

    public ObservableTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f165457i = false;
        setSurfaceTextureListener(this);
        getSurfaceTexture();
    }

    public ObservableTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f165457i = false;
    }
}
