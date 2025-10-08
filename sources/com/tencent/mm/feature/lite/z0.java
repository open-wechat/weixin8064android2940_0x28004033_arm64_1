package com.tencent.mm.feature.lite;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f63369d;

    public z0(a1 a1Var) {
        this.f63369d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.tencent.mm.app.x.INSTANCE.f51246n) {
            return;
        }
        a1 a1Var = this.f63369d;
        m2.j("MicroMsg.LiteAppFeatureService", "preloadLiteApp real release, appId:%s, engineId:%s, appUuid:%s, path:%s", a1Var.f63190d, Integer.valueOf(a1Var.f63191e), Long.valueOf(this.f63369d.f63192f), this.f63369d.f63193g);
        a1 a1Var2 = this.f63369d;
        a1Var2.f63194h.Fd(a1Var2.f63190d, a1Var2.f63193g);
    }
}
