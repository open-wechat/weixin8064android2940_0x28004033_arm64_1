package vd4;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l1 implements or2.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p1 f381047a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f381048b;

    public l1(p1 p1Var, q qVar) {
        this.f381047a = p1Var;
        this.f381048b = qVar;
    }

    @Override // or2.i
    public void a(int i16, int i17) {
        m2.j("MicroMsg.VoIPRenderMgr", "onSurfaceTextureSizeChanged: width=" + i16 + ", height=" + i17, null);
        this.f381047a.j(this.f381048b, i16, i17, 1);
    }

    @Override // or2.i
    public void b() {
        m2.s("MicroMsg.VoIPRenderMgr", "onSurfaceTextureDestroy", null);
        x1 x1Var = this.f381047a.f381093g;
        if (x1Var != null) {
            x1Var.c(this.f381048b, 1);
        }
    }

    public void c(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m2.j("MicroMsg.VoIPRenderMgr", "onSurfaceTextureReady: " + surfaceTexture, null);
        this.f381047a.k(this.f381048b, 1);
    }
}
