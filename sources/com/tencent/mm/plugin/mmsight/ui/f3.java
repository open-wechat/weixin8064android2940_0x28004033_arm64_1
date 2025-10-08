package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class f3 implements com.tencent.mm.pluginsdk.ui.tools.v3 {

    /* renamed from: d */
    public final /* synthetic */ g3 f140534d;

    public f3(g3 g3Var) {
        this.f140534d = g3Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.v3
    public void q() {
        x3.i(new e3(this), 50L);
        SightCaptureUI sightCaptureUI = this.f140534d.f140538d;
        if (sightCaptureUI.W.f140025r) {
            sightCaptureUI.f140454y.setVisibility(0);
        }
    }
}
