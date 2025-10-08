package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class m2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ zc.u0 f131302d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f131303e;

    public m2(j2 j2Var, zc.u0 u0Var, Bundle bundle) {
        this.f131302d = u0Var;
        this.f131303e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        zc.x xVar = this.f131302d.f443408f;
        if (xVar == null || ((zc.u) xVar).f443449a == null) {
            return;
        }
        zc.w wVar = ((zc.u) xVar).f443449a;
        Bundle bundle = this.f131303e;
        wVar.g(bundle.getString("rawUrl"), bundle);
    }
}
