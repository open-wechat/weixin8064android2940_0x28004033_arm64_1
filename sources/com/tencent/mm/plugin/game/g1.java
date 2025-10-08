package com.tencent.mm.plugin.game;

import com.tencent.mm.opensdk.utils.Log;

/* loaded from: classes6.dex */
public final class g1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i1 f131041d;

    public g1(i1 i1Var) {
        this.f131041d = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i1.da(this.f131041d);
        Log.i("MicroMsg.GameLiteAppStoreService", "onAccountReleased, releaseStore");
    }
}
