package com.tencent.mm.plugin.ball.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes13.dex */
public class t implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FloatBallProxyUI f87938d;

    public t(FloatBallProxyUI floatBallProxyUI) {
        this.f87938d = floatBallProxyUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        FloatBallProxyUI floatBallProxyUI = this.f87938d;
        if (itemId == 0) {
            m2.j("MicroMsg.FloatBallProxyUI", "click remove all balls", null);
            FloatBallProxyUI.K6(floatBallProxyUI, 1);
            floatBallProxyUI.finish();
        } else {
            m2.j("MicroMsg.FloatBallProxyUI", "click cancel remove all balls", null);
            FloatBallProxyUI.K6(floatBallProxyUI, 2);
            floatBallProxyUI.finish();
        }
    }
}
