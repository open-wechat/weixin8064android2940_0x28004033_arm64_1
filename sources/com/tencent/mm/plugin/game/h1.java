package com.tencent.mm.plugin.game;

import com.tencent.mm.opensdk.utils.Log;

/* loaded from: classes6.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f131046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f131047e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ lf0.g f131048f;

    public h1(i1 i1Var, String str, lf0.g gVar) {
        this.f131046d = i1Var;
        this.f131047e = str;
        this.f131048f = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (i1.aa(this.f131046d)) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
            String str = this.f131047e;
            lf0.g gVar = this.f131048f;
            com.tencent.mm.plugin.lite.w.l(str, gVar);
            Log.i("MicroMsg.GameLiteAppStoreService", "publishGlobalEventToAll, " + str + ", " + gVar);
        }
    }
}
