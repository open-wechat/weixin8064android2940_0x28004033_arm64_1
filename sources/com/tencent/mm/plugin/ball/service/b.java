package com.tencent.mm.plugin.ball.service;

import android.graphics.Point;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.appbrand.FloatBallVideoPanelView;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.ui.lk;

/* loaded from: classes13.dex */
public abstract class b {
    public static void a(float f16, BallInfo ballInfo, FloatBallVideoPanelView floatBallVideoPanelView) {
        Object[] objArr = {Float.valueOf(f16)};
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallCustomViewFlatFactory", "updateCustomView aspectRatio:%f", objArr);
        if (f16 == 1.0f) {
            ballInfo.f87639i.x = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36477bx);
            ballInfo.f87639i.y = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36477bx);
            Point point = ballInfo.f87639i;
            floatBallVideoPanelView.d(point.x, point.y);
            return;
        }
        if (f16 > 1.0f) {
            ballInfo.f87639i.x = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36484c3);
            ballInfo.f87639i.y = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36470br);
            Point point2 = ballInfo.f87639i;
            floatBallVideoPanelView.d(point2.x, point2.y);
            return;
        }
        ballInfo.f87639i.x = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36470br);
        ballInfo.f87639i.y = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36484c3);
        Point point3 = ballInfo.f87639i;
        floatBallVideoPanelView.d(point3.x, point3.y);
    }
}
