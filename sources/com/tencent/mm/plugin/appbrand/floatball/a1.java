package com.tencent.mm.plugin.appbrand.floatball;

import android.graphics.Bitmap;
import android.view.Surface;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a1 implements h81.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f73638a;

    public a1(c1 c1Var) {
        this.f73638a = c1Var;
    }

    @Override // h81.e
    public void a() {
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "onBackgroundAudioStart", null);
        c1 c1Var = this.f73638a;
        c1Var.C = true;
        BallInfo.BallButtonInfo ballButtonInfo = c1Var.f87720d.f87642o;
        ballButtonInfo.f87657d = true;
        c1Var.W1(ballButtonInfo);
        c1Var.G0();
        Surface surface = c1Var.D;
        if (surface != null) {
            c1Var.f73648y.u(surface);
        }
    }

    @Override // h81.e
    public void b() {
        c1 c1Var = this.f73638a;
        h81.f fVar = c1Var.f73648y;
        c1Var.C = fVar != null && fVar.l();
        BallInfo.BallButtonInfo ballButtonInfo = c1Var.f87720d.f87642o;
        boolean z16 = c1Var.C;
        ballButtonInfo.f87657d = z16;
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "onBackgroundAudioUpdate isPlaying:%b", Boolean.valueOf(z16));
        c1Var.W1(c1Var.f87720d.f87642o);
        c1Var.G0();
        Surface surface = c1Var.D;
        if (surface == null || !c1Var.C) {
            return;
        }
        c1Var.f73648y.u(surface);
    }

    @Override // h81.e
    public void c(Bitmap bitmap) {
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(bitmap != null);
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "onVideoSnapshot ret:%b", objArr);
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        c1 c1Var = this.f73638a;
        c1Var.G2(bitmap, c1Var.f73648y.j());
    }

    @Override // h81.e
    public void d() {
    }

    @Override // h81.e
    public void e() {
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "onBackgroundAudioPause", null);
        c1 c1Var = this.f73638a;
        c1Var.C = false;
        BallInfo.BallButtonInfo ballButtonInfo = c1Var.f87720d.f87642o;
        ballButtonInfo.f87657d = false;
        c1Var.W1(ballButtonInfo);
        c1Var.G0();
    }
}
