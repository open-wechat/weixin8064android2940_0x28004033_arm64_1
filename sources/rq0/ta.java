package rq0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class ta implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f348362d;

    public ta(gb gbVar) {
        this.f348362d = gbVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ao0.w wVar = (ao0.w) obj;
        gb gbVar = this.f348362d;
        if (!gbVar.S) {
            kotlin.jvm.internal.o.d(wVar);
            if (ao0.v.c(wVar, -1000000002L)) {
                gbVar.S = true;
                return;
            }
        }
        gb.P3(gbVar, wVar, (MJTime) gbVar.G3().D.getValue());
    }
}
