package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class z40 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ a50 f128450d;

    public z40(a50 a50Var) {
        this.f128450d = a50Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a50 a50Var = this.f128450d;
        long j16 = jCurrentTimeMillis - a50Var.f125696e;
        int i16 = (int) (j16 / 30000);
        a50Var.f125695d = i16;
        if (i16 < a50Var.f125700i || j16 < a50Var.f125699h) {
            return true;
        }
        kotlinx.coroutines.l.d(a50Var.getMainScope(), null, null, new y40(a50Var, null), 3, null);
        return false;
    }
}
