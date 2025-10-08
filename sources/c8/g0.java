package c8;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class g0 implements k9.t, d8.n, y8.k, p8.f, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f20499d;

    public g0(h0 h0Var, f0 f0Var) {
        this.f20499d = h0Var;
    }

    @Override // d8.n
    public void A(Format format) {
        h0 h0Var = this.f20499d;
        h0Var.getClass();
        h0Var.getClass();
    }

    @Override // y8.k
    public void a(List list) {
        Iterator it = this.f20499d.f20506d.iterator();
        while (it.hasNext()) {
            ((y8.k) it.next()).a(list);
        }
    }

    @Override // d8.n
    public void d(String str, long j16, long j17) {
        this.f20499d.getClass();
    }

    @Override // d8.n
    public void e(e8.f fVar) {
        h0 h0Var = this.f20499d;
        h0Var.getClass();
        h0Var.getClass();
    }

    @Override // k9.t
    public void f(e8.f fVar) {
        h0 h0Var = this.f20499d;
        h0Var.getClass();
        h0Var.getClass();
    }

    @Override // d8.n
    public void g(e8.f fVar) {
        h0 h0Var = this.f20499d;
        h0Var.getClass();
        h0Var.getClass();
        h0Var.getClass();
        h0Var.getClass();
    }

    @Override // k9.t
    public void h(int i16, long j16) {
        this.f20499d.getClass();
    }

    @Override // k9.t
    public void j(e8.f fVar) {
        h0 h0Var = this.f20499d;
        h0Var.getClass();
        h0Var.getClass();
        h0Var.getClass();
    }

    @Override // k9.t
    public void l(int i16, int i17, int i18, float f16) {
        h0 h0Var = this.f20499d;
        Iterator it = h0Var.f20505c.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        h0Var.getClass();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        h0.g(this.f20499d, new Surface(surfaceTexture), true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        h0.g(this.f20499d, null, true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // k9.t
    public void p(String str, long j16, long j17) {
        this.f20499d.getClass();
    }

    @Override // d8.n
    public void q(int i16) {
        h0 h0Var = this.f20499d;
        h0Var.getClass();
        h0Var.getClass();
    }

    @Override // k9.t
    public void r(Surface surface) {
        h0 h0Var = this.f20499d;
        if (h0Var.f20510h == surface) {
            Iterator it = h0Var.f20505c.iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                throw null;
            }
        }
        h0Var.getClass();
    }

    @Override // p8.f
    public void s(Metadata metadata) {
        Iterator it = this.f20499d.f20507e.iterator();
        while (it.hasNext()) {
            ((p8.f) it.next()).s(metadata);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        h0.g(this.f20499d, surfaceHolder.getSurface(), false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        h0.g(this.f20499d, null, false);
    }

    @Override // k9.t
    public void t(Format format) {
        h0 h0Var = this.f20499d;
        h0Var.getClass();
        h0Var.getClass();
    }

    @Override // d8.n
    public void v(int i16, long j16, long j17) {
        this.f20499d.getClass();
    }
}
