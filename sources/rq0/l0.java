package rq0;

import com.tencent.maas.model.time.MJTimeRange;

/* loaded from: classes6.dex */
public final class l0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f348100d;

    public l0(u0 u0Var) {
        this.f348100d = u0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ao0.w wVar = (ao0.w) obj;
        u0 u0Var = this.f348100d;
        MJTimeRange mJTimeRange = u0Var.M;
        boolean z16 = (mJTimeRange == null || mJTimeRange.containsTime(wVar)) ? false : true;
        kotlin.jvm.internal.o.d(wVar);
        boolean zC = ao0.v.c(wVar, 8L);
        if (ao0.v.c(wVar, 1L) && z16 && !zC && u0Var.U3().d() && !ao0.v.c(wVar, 16L)) {
            u0Var.R3(false);
        }
    }
}
