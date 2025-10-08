package ni0;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.TextureView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ri0.m0;
import ri0.u1;

/* loaded from: classes3.dex */
public final class p implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f311567d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f311568e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f311569f;

    public p(s sVar, u1 u1Var, long j16) {
        this.f311567d = sVar;
        this.f311568e = u1Var;
        this.f311569f = j16;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("MicroMsg.LiveCoreVisitor", "float onSurfaceTextureAvailable, surface:" + surface + ", size:[" + i16 + ", " + i17 + ']', null);
        u1 renderSurface = this.f311568e;
        kotlin.jvm.internal.o.f(renderSurface, "$renderSurface");
        m0.a(renderSurface, surface, false, 2, null);
        renderSurface.d(i16, i17);
        boolean z16 = x8.f182599a;
        int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f311569f);
        m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorMiniViewCost is " + iElapsedRealtime, null);
        g0.INSTANCE.m(1383, 21, 22, iElapsedRealtime, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("MicroMsg.LiveCoreVisitor", "float onSurfaceTextureDestroyed", null);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        if (this.f311567d.D.i()) {
            return;
        }
        this.f311568e.d(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
