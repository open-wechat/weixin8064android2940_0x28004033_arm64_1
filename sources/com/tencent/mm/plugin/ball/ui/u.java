package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes13.dex */
public class u implements y0 {

    /* renamed from: d */
    public final /* synthetic */ FloatBallProxyUI f87940d;

    public u(FloatBallProxyUI floatBallProxyUI) {
        this.f87940d = floatBallProxyUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        m2.j("MicroMsg.FloatBallProxyUI", "dismiss bottom sheet", null);
        FloatBallProxyUI floatBallProxyUI = this.f87940d;
        FloatBallProxyUI.K6(floatBallProxyUI, 2);
        floatBallProxyUI.finish();
    }
}
