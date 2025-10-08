package m31;

import android.opengl.EGLContext;
import android.view.SurfaceHolder;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a implements n {

    /* renamed from: d */
    public final p f302119d;

    public a(p pVar) {
        this.f302119d = pVar;
    }

    @Override // m31.n
    public void e(SurfaceHolder surfaceHolder, o oVar, boolean z16) {
        p pVar = this.f302119d;
        pVar.a(surfaceHolder, z16);
        pVar.b(oVar);
    }

    @Override // m31.n
    public void g(SurfaceHolder surfaceHolder, o oVar) {
        p pVar = this.f302119d;
        pVar.h(surfaceHolder);
        pVar.b(oVar);
    }

    @Override // m31.u
    public pm0.c getAbsSurfaceRenderer() {
        m2.s("MicroMsg.GameRecordableSurfaceView.DefaultImp", "hy: dummy queueEvent", null);
        return null;
    }

    @Override // m31.u
    public EGLContext getEGLContext() {
        m2.s("MicroMsg.GameRecordableSurfaceView.DefaultImp", "hy: dummy getEGLContext", null);
        return null;
    }

    @Override // m31.u
    public int getPreviewTextureId() {
        m2.s("MicroMsg.GameRecordableSurfaceView.DefaultImp", "hy: dummy getPreviewTextureId", null);
        return 0;
    }

    @Override // m31.u
    public int getSurfaceHeight() {
        return this.f302119d.f302175n;
    }

    @Override // m31.n
    public Object getSurfaceTexture() {
        return this.f302119d.c();
    }

    @Override // m31.u
    public int getSurfaceWidth() {
        return this.f302119d.f302174m;
    }

    @Override // m31.n
    public void init() {
        m2.j("MicroMsg.GameRecordableSurfaceView.DefaultImp", "hy: init. switch to support node js", null);
    }

    @Override // m31.u
    public boolean isAvailable() {
        return this.f302119d.f302173i;
    }

    @Override // m31.n
    public boolean j(int i16) {
        return i16 == 0;
    }

    @Override // hn0.r
    public void requestRender() {
        m2.s("MicroMsg.GameRecordableSurfaceView.DefaultImp", "hy: dummy requestRender", null);
    }

    @Override // m31.u
    public void setOnSurfaceTextureAvailableDelegate(t tVar) {
        m2.s("MicroMsg.GameRecordableSurfaceView.DefaultImp", "hy: dummy setOnSurfaceTextureAvailableDelegate", null);
    }

    @Override // m31.u
    public void setOnTextureDrawFinishDelegate(di5.l lVar) {
        m2.s("MicroMsg.GameRecordableSurfaceView.DefaultImp", "hy: dummy setOnTextureDrawFinishDelegate", null);
    }

    @Override // m31.u
    public void setPreviewRenderer(pm0.c cVar) {
        m2.s("MicroMsg.GameRecordableSurfaceView.DefaultImp", "hy: dummy setPreviewRenderer", null);
    }

    @Override // hn0.r
    public void t(di5.a aVar) {
        m2.s("MicroMsg.GameRecordableSurfaceView.DefaultImp", "hy: dummy requestRender", null);
    }

    @Override // m31.n
    public void x(SurfaceHolder surfaceHolder, int i16, int i17, int i18, o oVar) {
        p pVar = this.f302119d;
        pVar.f(surfaceHolder, i16, i17, i18);
        pVar.b(oVar);
    }
}
