package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public class u4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public int f85014d = 50;

    /* renamed from: e */
    public final /* synthetic */ v4 f85015e;

    public u4(v4 v4Var, h4 h4Var) {
        this.f85015e = v4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16 = this.f85014d;
        if (i16 >= 100) {
            return false;
        }
        int i17 = i16 + 1;
        this.f85014d = i17;
        v4 v4Var = this.f85015e;
        v4Var.H.setProgress(i17);
        if (this.f85014d == 100) {
            v4Var.L = true;
            Runnable runnable = v4Var.M;
            if (runnable != null) {
                runnable.run();
                v4Var.M = null;
            }
        }
        return true;
    }
}
