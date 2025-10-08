package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes13.dex */
public class v implements t1 {

    /* renamed from: a */
    public final /* synthetic */ FloatBallProxyUI f87953a;

    public v(FloatBallProxyUI floatBallProxyUI) {
        this.f87953a = floatBallProxyUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            return;
        }
        m2.j("MicroMsg.FloatBallProxyUI", "dismiss dialog", null);
        FloatBallProxyUI floatBallProxyUI = this.f87953a;
        FloatBallProxyUI.K6(floatBallProxyUI, 2);
        floatBallProxyUI.finish();
    }
}
