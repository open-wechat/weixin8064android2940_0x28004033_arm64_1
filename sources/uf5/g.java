package uf5;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import io.flutter.embedding.android.FlutterTextureView;

/* loaded from: classes12.dex */
public class g implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextureView.SurfaceTextureListener f372735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterTextureView f372736e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f372737f;

    public g(a aVar, TextureView.SurfaceTextureListener surfaceTextureListener, FlutterTextureView flutterTextureView) {
        this.f372737f = aVar;
        this.f372735d = surfaceTextureListener;
        this.f372736e = flutterTextureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.f372735d.onSurfaceTextureAvailable(surfaceTexture, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return this.f372735d.onSurfaceTextureDestroyed(surfaceTexture);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.f372735d.onSurfaceTextureSizeChanged(surfaceTexture, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f372735d.onSurfaceTextureUpdated(surfaceTexture);
        this.f372737f.f372719d.postOnAnimation(new f(this));
    }
}
