package com.tencent.mm.plugin.ball.service;

import android.content.Context;
import android.graphics.Point;
import com.tencent.mm.plugin.ball.appbrand.FloatBallVideoPanelView;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zh1.w f87715e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f87716f;

    public b0(s sVar, BallInfo ballInfo, zh1.w wVar) {
        this.f87716f = sVar;
        this.f87714d = ballInfo;
        this.f87715e = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        BallInfo ballInfo = this.f87714d;
        Object[] objArr = {Integer.valueOf(ballInfo.f87634d)};
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallCustomViewFlatFactory", "flatViewByBallInfo type:%d", objArr);
        if (ballInfo.f87634d == 40) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.g(context, "context");
            FloatBallVideoPanelView floatBallVideoPanelView = new FloatBallVideoPanelView(context, null);
            ballInfo.f87638h = floatBallVideoPanelView;
            if (ballInfo.f87639i == null) {
                ballInfo.f87639i = new Point();
            }
            floatBallVideoPanelView.setOnCoverClickListener(new a(this.f87715e, ballInfo));
            floatBallVideoPanelView.setBallInfo(ballInfo);
            ballInfo.f87641n = 1;
            BallInfo.BallCollapseInfo ballCollapseInfo = ballInfo.f87644q;
            ballCollapseInfo.f87669d = false;
            ballCollapseInfo.f87670e = 2000L;
            String string = ballInfo.G.getString("coverUrl");
            ballInfo.G.getInt("coverHeight");
            ballInfo.G.getInt("coverWidth");
            float f16 = ballInfo.G.getFloat("aspectRatio");
            floatBallVideoPanelView.c(string, 0, 0);
            b.a(f16, ballInfo, floatBallVideoPanelView);
        }
        s sVar = this.f87716f;
        sVar.Q(ballInfo);
        sVar.b(ballInfo);
        sVar.c(ballInfo);
    }
}
