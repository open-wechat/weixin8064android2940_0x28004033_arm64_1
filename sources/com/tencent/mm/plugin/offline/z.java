package com.tencent.mm.plugin.offline;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes10.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f143974d;

    public z(a0 a0Var, w wVar) {
        this.f143974d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.OfflineTokensMgr", "mUpdateTokenRunnable, do doNetSceneToken", null);
        if (j1.b().m()) {
            this.f143974d.b(6, 6);
        } else {
            m2.s("MicroMsg.OfflineTokensMgr", "account not init.", null);
        }
    }
}
