package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.ball.service.o4;
import com.tencent.mm.plugin.ball.service.z4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z4 f73685a;

    public j(l lVar, z4 z4Var) {
        this.f73685a = z4Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.floatball.n0
    public void a() {
        m2.j("MicroMsg.AppBrandFloatBallHelper", "beforeOnMenuFloatBallSelected, afterShowVOIPTip", null);
        z4 z4Var = this.f73685a;
        if (z4Var != null) {
            ((o4) z4Var).a();
        }
    }
}
