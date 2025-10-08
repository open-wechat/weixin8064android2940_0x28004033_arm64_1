package com.tencent.mm.plugin.ball.service;

import android.view.TextureView;
import android.view.View;
import com.tencent.mm.plugin.ball.appbrand.FloatBallVideoPanelView;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f87718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f87719e;

    public c0(s sVar, BallInfo ballInfo) {
        this.f87719e = sVar;
        this.f87718d = ballInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f87719e;
        BallInfo ballInfo = this.f87718d;
        sVar.Q(ballInfo);
        BallInfo ballInfoP0 = sVar.p0(ballInfo);
        if (ballInfoP0 == null || ballInfoP0.f87638h == null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(ballInfoP0 != null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateCustomViewInMMProcess exitBallInfo exist:%b", objArr);
            return;
        }
        sVar.c(ballInfoP0);
        Object[] objArr2 = {Integer.valueOf(ballInfoP0.f87634d)};
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallCustomViewFlatFactory", "updateCustomView type:%d", objArr2);
        if (ballInfoP0.f87634d == 40) {
            View view = ballInfoP0.f87638h;
            if (view instanceof FloatBallVideoPanelView) {
                FloatBallVideoPanelView floatBallVideoPanelView = (FloatBallVideoPanelView) view;
                String string = ballInfoP0.G.getString("coverUrl");
                ballInfoP0.G.getInt("coverHeight");
                ballInfoP0.G.getInt("coverWidth");
                float f16 = ballInfoP0.G.getFloat("aspectRatio");
                boolean z16 = ballInfoP0.G.getBoolean("onlyCover", false);
                floatBallVideoPanelView.c(string, 0, 0);
                b.a(f16, ballInfoP0, floatBallVideoPanelView);
                if (z16) {
                    TextureView textureView = floatBallVideoPanelView.f87566g;
                    if (textureView == null) {
                        return;
                    }
                    textureView.setVisibility(8);
                    return;
                }
                TextureView textureView2 = floatBallVideoPanelView.f87566g;
                if (textureView2 == null) {
                    return;
                }
                textureView2.setVisibility(0);
            }
        }
    }
}
