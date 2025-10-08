package dn0;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f215013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f215014e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Float f215015f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f215016g;

    public c(j jVar, SurfaceTexture surfaceTexture, Float f16, di5.l lVar) {
        this.f215013d = jVar;
        this.f215014e = surfaceTexture;
        this.f215015f = f16;
        this.f215016g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        j jVar = this.f215013d;
        jVar.f215061t = jElapsedRealtime;
        jVar.g("StartPreviewTimeStamp", Long.valueOf(jVar.f215061t));
        jVar.f215043b.r(this.f215014e, jVar.f215042a.c(), this.f215015f, jVar.f215042a.getResolutionLimit());
        if (!((wm0.b) jVar.f215043b).G() && !jVar.f215042a.c()) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markGpuCropFailed", null);
            g0.INSTANCE.B(985L, 10L, 1L);
        }
        di5.l lVar2 = this.f215016g;
        if (lVar2 != null) {
            lVar2.invoke(Boolean.valueOf(((wm0.b) jVar.f215043b).G()));
        }
        jVar.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        jVar.g("PreviewSuccessTImeStamp", Long.valueOf(jElapsedRealtime2));
        jVar.g("CameraFirstFrameCost", Long.valueOf(jElapsedRealtime2 - jVar.f215061t));
        wm0.c cVarZ = jVar.f215043b.z();
        m2.j("MicroMsg.CameraPreviewContainer", "afterStartPreview, cameraConfig:" + cVarZ, null);
        if (cVarZ != null) {
            jn0.a aVar = jVar.f215042a;
            aVar.getCameraPreviewView().p(cVarZ);
            jVar.a();
            jVar.b(cVarZ);
            VideoTransPara videoTransPara = aVar.getVideoTransPara();
            pm0.c cVar = jVar.f215063v;
            if ((cVar == null ? true : cVar instanceof l) && (lVar = (l) cVar) != null) {
                int i16 = videoTransPara.f66753d;
                int i17 = videoTransPara.f66754e;
                boolean z17 = jVar.f215060s;
                lVar.f215073w = i16;
                lVar.f215074x = i17;
                lVar.f215075y = z17;
                m2.j("MicroMsg.Media.AbsSurfaceRenderer", "setOutputTextureInfo size:[" + i16 + ", " + i17 + "], outputMirror:" + lVar.f215075y, null);
            }
            if (jVar.f215059r) {
                return;
            }
            jVar.f215057p.a(!jVar.f215047f && aVar.n(), cVarZ);
        }
    }
}
