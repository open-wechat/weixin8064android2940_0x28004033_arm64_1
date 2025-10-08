package ni0;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ri0.m0;
import ri0.r1;
import ri0.u1;

/* loaded from: classes3.dex */
public final class k implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f311560d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f311561e;

    public k(u1 u1Var, long j16) {
        this.f311560d = u1Var;
        this.f311561e = j16;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.LiveCoreVisitor", "customRender onSurfaceTextureAvailable, size:[%s, %s]", Integer.valueOf(i16), Integer.valueOf(i17));
        u1 renderSurface = this.f311560d;
        kotlin.jvm.internal.o.f(renderSurface, "$renderSurface");
        m0.a(renderSurface, new Surface(surfaceTexture), false, 2, null);
        renderSurface.d(i16, i17);
        boolean z16 = x8.f182599a;
        int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f311561e);
        m2.j("MicroMsg.LiveVisitorPerformanceIDKeyStat", "markVisitorMaxiViewCost is " + iElapsedRealtime, null);
        g0.INSTANCE.m(1383, 18, 19, iElapsedRealtime, false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.LiveCoreVisitor", "customRender onSurfaceTextureDestroyed", null);
        u1 u1Var = this.f311560d;
        u1Var.getClass();
        u1Var.c(new r1(u1Var));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.LiveCoreVisitor", "customRender onSurfaceTextureSizeChanged, size:[%s, %s]", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f311560d.d(i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
