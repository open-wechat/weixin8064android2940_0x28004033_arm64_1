package cp0;

import android.content.DialogInterface;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import rq0.pb;

/* loaded from: classes6.dex */
public final class n2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a7 f204928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204930f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.r f204931g;

    public n2(a7 a7Var, pq0.a0 a0Var, i1 i1Var, pq0.r rVar) {
        this.f204928d = a7Var;
        this.f204929e = a0Var;
        this.f204930f = i1Var;
        this.f204931g = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        a7 a7Var = this.f204928d;
        a7Var.J();
        double currentSpeed = a7Var.getCurrentSpeed();
        pq0.a0 a0Var = this.f204929e;
        List list = a0Var.f329777g.f329857e;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            pq0.r rVar = (pq0.r) it.next();
            pq0.c cVar = rVar instanceof pq0.c ? (pq0.c) rVar : null;
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(Boolean.valueOf(((pq0.c) it5.next()).C(currentSpeed)));
        }
        EnumSet enumSetOf = EnumSet.of(nq0.d.f313321f);
        kotlin.jvm.internal.o.f(enumSetOf, "of(...)");
        a0Var.J(enumSetOf, null);
        i1 i1Var = this.f204930f;
        pb pbVarL3 = i1Var.L3();
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        String string = a7Var.getContext().getString(R.string.m1u);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, null);
        a7Var.D = false;
        a7Var.e(true, true);
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new m2(i1Var, this.f204931g, null), 3, null);
    }
}
