package com.tencent.mm.plugin.mmsight.ui;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class s2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140620d;

    public s2(SightCaptureUI sightCaptureUI, int i16, int i17) {
        this.f140620d = sightCaptureUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SightCaptureUI sightCaptureUI = this.f140620d;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SightCaptureUI", "call stop callback now, currentStatus: %s", sightCaptureUI.Y6(sightCaptureUI.f140428h));
        this.f140620d.f140431m.m(v63.l.Stoping);
        this.f140620d.Q6();
        long jN = s63.d.n("TIME_RECODER_2_PLAY");
        ((rd5.t0) rd5.t0.f344539d).g(new r2(this, jN));
        boolean z16 = x8.f182599a;
        c4.b(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "stop finish, filepath: %s %s time_takevideo %s", this.f140620d.f140432n.getFilePath(), Long.valueOf(w6.l(this.f140620d.f140432n.getFilePath())), Long.valueOf(jN));
        SightCaptureUI sightCaptureUI2 = this.f140620d;
        sightCaptureUI2.f140450w1 = sightCaptureUI2.f140432n.getMd5();
        SightCaptureUI.L6(this.f140620d);
        SightCaptureUI sightCaptureUI3 = this.f140620d;
        sightCaptureUI3.getClass();
        v63.u.f379432a.postToWorker(new u2(sightCaptureUI3));
        SightCaptureUI sightCaptureUI4 = this.f140620d;
        sightCaptureUI4.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "start preview", null);
        eo.e eVar = sightCaptureUI4.f140455y0;
        if (eVar != null) {
            eVar.b();
        }
        sightCaptureUI4.I.setVisibility(0);
        sightCaptureUI4.I.setAlpha(0.0f);
        sightCaptureUI4.I.setVideoPath(sightCaptureUI4.f140432n.getFilePath());
        sightCaptureUI4.I.setLoop(true);
        sightCaptureUI4.I.setForceScaleFullScreen(true);
        sightCaptureUI4.I.setVideoCallback(sightCaptureUI4.G1);
        x3.i(this.f140620d.F1, 1000L);
        int i16 = this.f140620d.W.f140022o;
        if (i16 == 1 || i16 == 2 || i16 == 7) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13819, 2, Integer.valueOf(this.f140620d.W.f140022o), this.f140620d.W.f140024q, Long.valueOf(x8.i1()));
        }
    }
}
