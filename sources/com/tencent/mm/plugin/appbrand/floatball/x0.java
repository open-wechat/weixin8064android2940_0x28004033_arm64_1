package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x0 extends zh1.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f73738a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f73739b;

    public x0(c1 c1Var, boolean z16) {
        this.f73739b = c1Var;
        this.f73738a = z16;
    }

    @Override // zh1.d0, zh1.c0
    public void M0(BallInfo ballInfo) {
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "onFloatBallInfoAdded ballInfo: %s", ballInfo.f87651x);
        if (this.f73738a) {
            this.f73739b.B2();
        }
    }
}
