package com.tencent.mm.media.widget.camerarecordview.preview;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMTextureView;
import hn0.a;

/* loaded from: classes13.dex */
public class CameraObservableTextureView extends MMTextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: h, reason: collision with root package name */
    public boolean f64928h;

    public CameraObservableTextureView(Context context) {
        super(context);
        this.f64928h = false;
        setSurfaceTextureListener(this);
        getSurfaceTexture();
    }

    @Override // android.view.TextureView
    public boolean isAvailable() {
        return this.f64928h;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        m2.j("MicroMsg.ObservableTextureView", "onSurfaceTextureAvailable", null);
        C();
        this.f64928h = true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m2.j("MicroMsg.ObservableTextureView", "onSurfaceTextureDestroyed", null);
        this.f64928h = false;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void setTextureChangeCallback(a aVar) {
    }

    public CameraObservableTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64928h = false;
        setSurfaceTextureListener(this);
        getSurfaceTexture();
    }

    public CameraObservableTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f64928h = false;
    }
}
