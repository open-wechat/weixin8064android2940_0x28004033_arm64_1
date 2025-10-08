package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class m3 implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140572a;

    public m3(SightCaptureUI sightCaptureUI) {
        this.f140572a = sightCaptureUI;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.j0
    public void a() {
        boolean z16 = x8.f182599a;
        c4.b(true);
        SightCaptureUI sightCaptureUI = this.f140572a;
        w63.m mVar = sightCaptureUI.f140432n;
        if (mVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "onSimpleTap, mediaRecorder.status: %s", mVar.t());
            sightCaptureUI.f140432n.cancel();
        }
        s63.d.x("TIME_RECODER_2_PLAY");
        SightCaptureUI.K6(sightCaptureUI);
    }
}
