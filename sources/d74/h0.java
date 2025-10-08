package d74;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class h0 implements a74.a {

    /* renamed from: d, reason: collision with root package name */
    public long f208595d = -1;

    /* renamed from: e, reason: collision with root package name */
    public Surface f208596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerSurfaceView f208597f;

    public h0(ThumbPlayerSurfaceView thumbPlayerSurfaceView) {
        this.f208597f = thumbPlayerSurfaceView;
    }

    @Override // a74.a
    public boolean a(Object surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208597f;
        m2.s(thumbPlayerSurfaceView.f164580d, "onSurfaceTextureDestroyed", null);
        int i16 = thumbPlayerSurfaceView.f164593t;
        if (i16 != 11 && i16 != 8 && i16 != 9) {
            thumbPlayerSurfaceView.f164590q.e(thumbPlayerSurfaceView.f164591r);
        }
        y64.c cVar = thumbPlayerSurfaceView.f164581e;
        if (cVar != null) {
            ((y64.f0) cVar).setSurface(null);
        }
        Surface surface2 = this.f208596e;
        if (surface2 != null) {
            surface2.release();
        }
        this.f208596e = null;
        thumbPlayerSurfaceView.f164588o = false;
        return false;
    }

    @Override // a74.a
    public void b(Object surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j(this.f208597f.f164580d, "onSurfaceTextureSizeChanged: " + i16 + " x " + i17, null);
    }

    @Override // a74.a
    public void c(Object surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208597f;
        m2.j(thumbPlayerSurfaceView.f164580d, "onSurfaceTextureAvailable\uff1a " + surface + '(' + thumbPlayerSurfaceView.getWidth() + " x " + thumbPlayerSurfaceView.getHeight() + ')', null);
        Surface surface2 = this.f208596e;
        if (surface2 != null || !(surface instanceof SurfaceHolder)) {
            m2.s(thumbPlayerSurfaceView.f164580d, "surface is already valid", null);
            return;
        }
        if (surface2 != null) {
            surface2.release();
        }
        Surface surface3 = ((SurfaceHolder) surface).getSurface();
        this.f208596e = surface3;
        y64.c cVar = thumbPlayerSurfaceView.f164581e;
        if (cVar != null) {
            ((y64.f0) cVar).setSurface(surface3, 2);
        }
        thumbPlayerSurfaceView.f164588o = false;
        thumbPlayerSurfaceView.l();
        Double d16 = thumbPlayerSurfaceView.f164584h;
        if (d16 != null) {
            thumbPlayerSurfaceView.a(d16.doubleValue(), thumbPlayerSurfaceView.f164583g);
        }
    }

    @Override // a74.a
    public void d(Object surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        if (surface instanceof SurfaceHolder) {
            this.f208595d = System.currentTimeMillis();
        }
    }
}
