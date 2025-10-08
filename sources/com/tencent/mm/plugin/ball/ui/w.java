package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes13.dex */
public class w implements t1 {

    /* renamed from: a */
    public final /* synthetic */ FloatBallProxyUI f87954a;

    public w(FloatBallProxyUI floatBallProxyUI) {
        this.f87954a = floatBallProxyUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            m2.j("MicroMsg.FloatBallProxyUI", "click ok", null);
            FloatBallProxyUI floatBallProxyUI = this.f87954a;
            floatBallProxyUI.f87854h = true;
            FloatBallProxyUI.K6(floatBallProxyUI, 1);
            floatBallProxyUI.finish();
        }
    }
}
