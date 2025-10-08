package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class z2 implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140657a;

    public z2(SightCaptureUI sightCaptureUI) {
        this.f140657a = sightCaptureUI;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.z1
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "on video edit error", null);
        SightCaptureUI sightCaptureUI = this.f140657a;
        a2 a2Var = sightCaptureUI.L;
        if (a2Var != null) {
            a2Var.e();
            sightCaptureUI.L = null;
        }
        x3.h(new y2(this));
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.z1
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "on video edit finish", null);
        SightCaptureUI sightCaptureUI = this.f140657a;
        a2 a2Var = sightCaptureUI.L;
        if (a2Var != null) {
            String str = a2Var.A;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            sightCaptureUI.f140450w1 = str;
            a2Var.f(false, sightCaptureUI.W.f140024q);
            this.f140657a.L.e();
            this.f140657a.L = null;
        }
        this.f140657a.f140437q.setVisibility(0);
        this.f140657a.f140439r.setVisibility(0);
        this.f140657a.f140454y.setVisibility(0);
        this.f140657a.I.stop();
        SightCaptureUI sightCaptureUI2 = this.f140657a;
        sightCaptureUI2.I.setVideoPath(sightCaptureUI2.f140432n.getFilePath());
        this.f140657a.I.setLoop(true);
        this.f140657a.I.setForceScaleFullScreen(true);
        SightCaptureUI sightCaptureUI3 = this.f140657a;
        sightCaptureUI3.I.setVideoCallback(sightCaptureUI3.G1);
        this.f140657a.setSelfNavigationBarVisible(8);
        ((rd5.t0) rd5.t0.f344539d).g(new x2(this));
        this.f140657a.f140446u1 = true;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.z1
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "on video edit exit", null);
        SightCaptureUI sightCaptureUI = this.f140657a;
        a2 a2Var = sightCaptureUI.L;
        if (a2Var != null) {
            a2Var.f(true, sightCaptureUI.W.f140024q);
            sightCaptureUI.L.e();
            sightCaptureUI.L = null;
        }
        sightCaptureUI.setSelfNavigationBarVisible(8);
        sightCaptureUI.f140437q.setVisibility(0);
        sightCaptureUI.f140439r.setVisibility(0);
        sightCaptureUI.f140454y.setVisibility(0);
    }
}
