package com.tencent.mm.plugin.game;

import com.tencent.mm.opensdk.utils.Log;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f130298d;

    public b1(i1 i1Var) {
        this.f130298d = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i1 i1Var = this.f130298d;
        if (!i1Var.f131055g) {
            Log.i("MicroMsg.GameLiteAppStoreService", "cancal delay release store, after enter foreground");
        } else {
            if (x8.K0(i1Var.f131052d)) {
                return;
            }
            i1.da(i1Var);
            Log.i("MicroMsg.GameLiteAppStoreService", "delay release store, after enter background.");
        }
    }
}
