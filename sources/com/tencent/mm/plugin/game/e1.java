package com.tencent.mm.plugin.game;

import com.tencent.mm.app.l2;
import com.tencent.mm.opensdk.utils.Log;

/* loaded from: classes6.dex */
public final class e1 implements l2 {

    /* renamed from: d */
    public final /* synthetic */ i1 f131033d;

    public e1(i1 i1Var) {
        this.f131033d = i1Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        de5.c cVar;
        Log.i("MicroMsg.GameLiteAppStoreService", "onAppBackground");
        i1 i1Var = this.f131033d;
        i1Var.f131055g = true;
        de5.c cVar2 = i1Var.f131054f;
        if (cVar2 != null) {
            kotlin.jvm.internal.o.d(cVar2);
            if (!cVar2.isDone() && (cVar = this.f131033d.f131054f) != null) {
                cVar.cancel(true);
            }
        }
        i1 i1Var2 = this.f131033d;
        i1Var2.f131054f = ((rd5.t0) rd5.t0.f344539d).k(new b1(i1Var2), 500L, "GameLiteAppStoreService.SerialQueue");
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        Log.i("MicroMsg.GameLiteAppStoreService", "onAppForeground ".concat(this.f131033d.f131056h ? "cool start" : "hot start"));
        i1 i1Var = this.f131033d;
        i1Var.f131055g = false;
        if (!i1Var.f131056h) {
            ((rd5.t0) rd5.t0.f344539d).h(new d1(this.f131033d), "GameLiteAppStoreService.SerialQueue");
        } else {
            i1Var.f131056h = false;
            ((rd5.t0) rd5.t0.f344539d).h(new c1(this.f131033d), "GameLiteAppStoreService.SerialQueue");
        }
    }
}
