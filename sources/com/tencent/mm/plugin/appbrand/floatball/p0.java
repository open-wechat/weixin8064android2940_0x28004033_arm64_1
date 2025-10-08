package com.tencent.mm.plugin.appbrand.floatball;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f73704d;

    /* renamed from: e */
    public final /* synthetic */ q0 f73705e;

    public p0(q0 q0Var, String str) {
        this.f73705e = q0Var;
        this.f73704d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f73705e;
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "updateCover run isPlaying:%b", Boolean.valueOf(q0Var.f73708f.C));
        c1 c1Var = q0Var.f73708f;
        Bundle bundle = c1Var.f87720d.G;
        String str = this.f73704d;
        bundle.putString("coverUrl", str);
        Bundle bundle2 = c1Var.f87720d.G;
        Bitmap bitmap = q0Var.f73706d;
        bundle2.putInt("coverHeight", bitmap.getHeight());
        c1Var.f87720d.G.putInt("coverWidth", bitmap.getWidth());
        c1Var.f87720d.G.putFloat("aspectRatio", q0Var.f73707e);
        c1Var.f87720d.G.putBoolean("onlyCover", c1Var.F);
        if (x8.K0(str)) {
            c1Var.f87720d.f87643p.f87656f = Integer.valueOf(a3.a(R.color.ae6));
        } else {
            c1Var.f87720d.f87643p.f87654d = str;
        }
        c1Var.V1(c1Var.f87720d.f87643p);
        c1Var.G0();
        BallInfo ballInfo = c1Var.f87720d;
        zh1.x xVar = c1Var.f87724h;
        if (xVar != null) {
            xVar.W(ballInfo);
        }
        Surface surface = c1Var.D;
        if (surface == null || !c1Var.C) {
            m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "surface is null", null);
        } else {
            c1Var.f73648y.u(surface);
        }
    }
}
