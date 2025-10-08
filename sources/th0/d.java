package th0;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import x52.nl;

/* loaded from: classes3.dex */
public final class d implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f364376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uh0.a f364377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextureView f364378f;

    public d(q qVar, long j16, uh0.a aVar, TextureView textureView) {
        this.f364376d = qVar;
        this.f364377e = aVar;
        this.f364378f = textureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("MicroMsg.LiveCoreAnchor", "float onSurfaceTextureAvailable, surface:" + surface + ", size:[" + i16 + ", " + i17 + ']', null);
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        uh0.a aVar = this.f364377e;
        int i18 = nk.b(aVar.f372955a).x;
        int i19 = nk.b(aVar.f372955a).y;
        if (i18 <= i19) {
            i18 = i19;
            i19 = i18;
        }
        qh0.g gVar = qh0.g.f336979a;
        boolean z17 = false;
        if (qh0.g.f336980b != null) {
            if (((Number) ((o32.g) ((oh5.n) nl.L4).getValue()).p()).intValue() == 0) {
                z17 = true;
            }
        }
        if (!z17) {
            if (i16 < i17) {
                i17 = (int) (i16 * (i18 / i19));
            } else if (i17 < i16) {
                i16 = (int) (i17 * (i18 / i19));
            }
        }
        q qVar = this.f364376d;
        qVar.f221499r.b(this.f364378f.getSurfaceTexture(), qVar.J());
        qVar.f221499r.k(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("MicroMsg.LiveCoreAnchor", "float onSurfaceTextureDestroyed", null);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("MicroMsg.LiveCoreAnchor", "float onSurfaceTextureSizeChanged, surface:" + surface + ", size:[" + i16 + ", " + i17 + ']', null);
        this.f364376d.f221499r.k(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
