package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class k4 implements com.tencent.mm.plugin.appbrand.game.preload.a {

    /* renamed from: a */
    public final /* synthetic */ long f84596a;

    /* renamed from: b */
    public final /* synthetic */ v4 f84597b;

    public k4(v4 v4Var, long j16) {
        this.f84597b = v4Var;
        this.f84596a = j16;
    }

    public void a(Bitmap bitmap, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", "onLoadingImageLoaded", null);
        v4 v4Var = this.f84597b;
        v4Var.Q = true;
        if (v4Var.W != null) {
            zc1.k0.b(new j4(this, bitmap, j16));
        }
    }
}
