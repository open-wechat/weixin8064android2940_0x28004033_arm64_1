package m31;

import android.opengl.EGLContext;
import android.view.Surface;
import android.view.SurfaceHolder;
import bv4.n0;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.gamelive.render.GameLiveAppbrandRenderMgrService$Payload;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import tw2.o0;

/* loaded from: classes13.dex */
public class w implements n {

    /* renamed from: d, reason: collision with root package name */
    public final p f302188d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f302189e;

    public w(p pVar) {
        this.f302188d = pVar;
    }

    @Override // m31.n
    public void e(SurfaceHolder surfaceHolder, o oVar, boolean z16) {
        m2.j("MicroMsg.GameRecordableSurfaceView.LiveImp", "surface destroyed", null);
        p pVar = this.f302188d;
        pVar.a(surfaceHolder, z16);
        pVar.b(oVar);
    }

    @Override // m31.n
    public void g(SurfaceHolder surfaceHolder, o oVar) {
        int iWidth = surfaceHolder.getSurfaceFrame().width();
        int iHeight = surfaceHolder.getSurfaceFrame().height();
        m2.j("MicroMsg.GameRecordableSurfaceView.LiveImp", "surface created %s %d %d", surfaceHolder, Integer.valueOf(iWidth), Integer.valueOf(iHeight));
        o0 o0Var = (o0) n0.c(o0.class);
        Surface surface = surfaceHolder.getSurface();
        ((tw2.s) o0Var).getClass();
        String str = z9.f182649a;
        com.tencent.mm.ipcinvoker.extension.l.a(str, new GameLiveCommonService$IPCLiveControlData(j20.l.f276145m, null, 0, surface, 6, null), j20.q.class, null);
        o0 o0Var2 = (o0) n0.c(o0.class);
        v vVar = new v(this, iWidth, iHeight, surfaceHolder, oVar);
        ((tw2.s) o0Var2).getClass();
        com.tencent.mm.ipcinvoker.extension.l.a(str, new GameLiveCommonService$IPCLiveControlData(j20.l.f276146n, null, 0, null, 12, null), j20.q.class, new tw2.r(vVar));
    }

    @Override // m31.u
    public pm0.c getAbsSurfaceRenderer() {
        m2.s("MicroMsg.GameRecordableSurfaceView.LiveImp", "hy: dummy queueEvent", null);
        return null;
    }

    @Override // m31.u
    public EGLContext getEGLContext() {
        m2.s("MicroMsg.GameRecordableSurfaceView.LiveImp", "hy: dummy getEGLContext", null);
        return null;
    }

    @Override // m31.u
    public int getPreviewTextureId() {
        m2.s("MicroMsg.GameRecordableSurfaceView.LiveImp", "hy: dummy getPreviewTextureId", null);
        return 0;
    }

    @Override // m31.u
    public int getSurfaceHeight() {
        return this.f302188d.f302175n;
    }

    @Override // m31.n
    public Object getSurfaceTexture() {
        m2.j("MicroMsg.GameRecordableSurfaceView.LiveImp", "getSurfaceTexture %s", this.f302189e);
        return this.f302189e;
    }

    @Override // m31.u
    public int getSurfaceWidth() {
        return this.f302188d.f302174m;
    }

    @Override // m31.n
    public void init() {
        this.f302189e = null;
    }

    @Override // m31.u
    public boolean isAvailable() {
        return this.f302188d.f302173i;
    }

    @Override // m31.n
    public boolean j(int i16) {
        int i17 = p.f302170p;
        return (i16 & 2) > 0;
    }

    @Override // hn0.r
    public void requestRender() {
        m2.s("MicroMsg.GameRecordableSurfaceView.LiveImp", "hy: dummy requestRender", null);
    }

    @Override // m31.u
    public void setOnSurfaceTextureAvailableDelegate(t tVar) {
        m2.s("MicroMsg.GameRecordableSurfaceView.LiveImp", "hy: dummy setOnSurfaceTextureAvailableDelegate", null);
    }

    @Override // m31.u
    public void setOnTextureDrawFinishDelegate(di5.l lVar) {
        m2.s("MicroMsg.GameRecordableSurfaceView.LiveImp", "hy: dummy setOnTextureDrawFinishDelegate", null);
    }

    @Override // m31.u
    public void setPreviewRenderer(pm0.c cVar) {
        m2.s("MicroMsg.GameRecordableSurfaceView.LiveImp", "hy: dummy setPreviewRenderer", null);
    }

    @Override // hn0.r
    public void t(di5.a aVar) {
        m2.s("MicroMsg.GameRecordableSurfaceView.LiveImp", "hy: dummy requestRender", null);
    }

    @Override // m31.n
    public void x(SurfaceHolder surfaceHolder, int i16, int i17, int i18, o oVar) {
        m2.j("MicroMsg.GameRecordableSurfaceView.LiveImp", "surface changed %s %d %d", surfaceHolder, Integer.valueOf(i17), Integer.valueOf(i18));
        ((tw2.s) ((o0) n0.c(o0.class))).getClass();
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276147o, null, 0, new GameLiveAppbrandRenderMgrService$Payload(i17, i18), 6, null), j20.q.class, null);
        p pVar = this.f302188d;
        pVar.f(surfaceHolder, i16, i17, i18);
        pVar.b(oVar);
    }
}
