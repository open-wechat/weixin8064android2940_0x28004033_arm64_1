package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes11.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b0 f135451d;

    public z(b0 b0Var) {
        this.f135451d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            LiteAppCenter.class.getClassLoader();
            eo.d0.n("owl");
            b0.b(this.f135451d);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppLite.LiteAppCheckerListener", th6, null, new Object[0]);
        }
    }
}
