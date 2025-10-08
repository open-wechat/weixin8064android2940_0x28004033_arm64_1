package uo0;

import android.view.View;
import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f0 f374591d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f0 f0Var) {
        super(1);
        this.f374591d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f0 f0Var = this.f374591d;
        pq0.f fVar = f0Var.B;
        if (fVar != null) {
            MJTime endTime = fVar.i().getEndTime();
            kotlin.jvm.internal.o.f(endTime, "getEndTime(...)");
            fVar.w(endTime);
            MJTime endTime2 = f0Var.A.getEndTime();
            kotlin.jvm.internal.o.f(endTime2, "getEndTime(...)");
            fVar.v(endTime2);
            MJTime duration = f0Var.A.getDuration();
            kotlin.jvm.internal.o.f(duration, "getDuration(...)");
            fVar.w(duration);
        }
        kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new k(f0Var, null), 3, null);
        return Boolean.TRUE;
    }
}
