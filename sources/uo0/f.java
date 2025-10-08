package uo0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import rq0.b7;

/* loaded from: classes6.dex */
public final class f implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ f0 f374569d;

    public f(f0 f0Var) {
        this.f374569d = f0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        MJTime mJTime = (MJTime) obj;
        kotlin.jvm.internal.o.d(mJTime);
        f0 f0Var = this.f374569d;
        if (f0Var.G3().A.getValue() == b7.f347809h) {
            BaseTimelineView.l(f0Var.e4(), mJTime, false, 2, null);
        }
        pq0.f fVar = f0Var.B;
        if (fVar == null) {
            return;
        }
        f0Var.C3().d4(fVar.f329848b, false);
    }
}
