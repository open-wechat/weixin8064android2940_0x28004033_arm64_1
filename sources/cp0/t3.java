package cp0;

import android.view.MenuItem;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import rq0.pb;

/* loaded from: classes6.dex */
public final class t3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f205045d;

    public t3(i1 i1Var) {
        this.f205045d = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        i1 i1Var = this.f205045d;
        if (itemId == 1) {
            rq0.p5 p5VarE3 = i1Var.E3();
            kq0.a[] aVarArr = kq0.a.f293543d;
            p5VarE3.R3("BatchClippingTimeRangeTo1s");
            MJTime mJTimeFromSeconds = MJTime.fromSeconds(1.0d);
            kotlin.jvm.internal.o.f(mJTimeFromSeconds, "fromSeconds(...)");
            v3.b(i1Var, mJTimeFromSeconds);
            return;
        }
        if (itemId == 2) {
            rq0.p5 p5VarE32 = i1Var.E3();
            kq0.a[] aVarArr2 = kq0.a.f293543d;
            p5VarE32.R3("BatchClippingTimeRangeTo3s");
            MJTime mJTimeFromSeconds2 = MJTime.fromSeconds(3.0d);
            kotlin.jvm.internal.o.f(mJTimeFromSeconds2, "fromSeconds(...)");
            v3.b(i1Var, mJTimeFromSeconds2);
            return;
        }
        if (itemId != 3) {
            return;
        }
        rq0.p5 p5VarE33 = i1Var.E3();
        kq0.a[] aVarArr3 = kq0.a.f293543d;
        p5VarE33.R3("BatchClippingTimeRangeToOrigin");
        pq0.a0 a0VarK4 = i1Var.k4();
        if (a0VarK4 == null) {
            return;
        }
        Iterator it = ((ArrayList) a0VarK4.f329777g.f329857e).iterator();
        while (it.hasNext()) {
            pq0.r rVar = (pq0.r) it.next();
            rVar.d();
            rVar.e();
        }
        pb pbVarL3 = i1Var.L3();
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        String string = i1Var.getContext().getString(R.string.f48331lm0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, null);
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new q3(i1Var, a0VarK4, null), 3, null);
    }
}
