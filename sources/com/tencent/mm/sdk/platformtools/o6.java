package com.tencent.mm.sdk.platformtools;

/* loaded from: classes.dex */
public class o6 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ t6 f182407d;

    public o6(t6 t6Var) {
        this.f182407d = t6Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f182407d.a(false);
        m2.j("MicroMsg.RWCache", "summer timer onTimerExpired e appendAll takes: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", null);
        return false;
    }
}
