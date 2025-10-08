package wo;

import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class m implements i, TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final TextureView f394074d;

    /* renamed from: e, reason: collision with root package name */
    public h f394075e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f394076f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f394077g = false;

    public m(TextureView textureView, boolean z16) {
        this.f394076f = z16;
        this.f394074d = textureView;
        textureView.setOpaque(false);
        textureView.setSurfaceTextureListener(this);
        m2.j("TextureDanmakuView", String.format("init textureview useSurfaceTextureUpdatedForCallback:%b,danmakuViewChangedhaveCallback:%b", Boolean.valueOf(z16), Boolean.valueOf(this.f394077g)), null);
    }

    @Override // wo.i
    public void a(h hVar) {
        this.f394075e = hVar;
        m2.j("TextureDanmakuView", "setCallBack", null);
    }

    @Override // wo.i
    public float b() {
        return this.f394074d.getY();
    }

    @Override // wo.i
    public View getView() {
        return this.f394074d;
    }

    @Override // wo.i
    public Canvas lockCanvas() {
        return this.f394074d.lockCanvas();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.f394077g = true;
        this.f394074d.setOpaque(false);
        if (this.f394075e != null) {
            m2.j("surface_lock", "surfaceCreated", null);
            ((to.j) this.f394075e).l();
        }
        m2.j("TextureDanmakuView", String.format("onSurfaceTextureAvailable width=%d,height=%d", Integer.valueOf(i16), Integer.valueOf(i17)), null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        h hVar = this.f394075e;
        if (hVar != null) {
            ((to.j) hVar).m();
        }
        m2.j("TextureDanmakuView", "onSurfaceTextureDestroyed", null);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        this.f394077g = true;
        h hVar = this.f394075e;
        if (hVar != null) {
            ((to.j) hVar).l();
        }
        m2.j("TextureDanmakuView", String.format("onSurfaceTextureSizeChanged width=%d,height=%d", Integer.valueOf(i16), Integer.valueOf(i17)), null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (!this.f394076f || this.f394077g) {
            return;
        }
        this.f394077g = true;
        h hVar = this.f394075e;
        if (hVar != null) {
            ((to.j) hVar).l();
        }
        m2.j("TextureDanmakuView", "onSurfaceTextureUpdated", null);
    }

    @Override // wo.i
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f394074d.setOnTouchListener(onTouchListener);
    }

    @Override // wo.i
    public void unlock() {
    }

    @Override // wo.i
    public void unlockCanvasAndPost(Canvas canvas) {
        this.f394074d.unlockCanvasAndPost(canvas);
    }
}
