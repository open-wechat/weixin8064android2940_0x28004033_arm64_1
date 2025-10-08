package kp0;

import android.content.DialogInterface;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.mm.R;
import cp0.i1;
import java.util.ArrayList;
import java.util.Iterator;
import rq0.pb;

/* loaded from: classes6.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f293390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f293391e;

    public e(i1 i1Var, r rVar) {
        this.f293390d = i1Var;
        this.f293391e = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        i1 i1Var = this.f293390d;
        kotlin.jvm.internal.o.g(i1Var, "<this>");
        r transitionInfo = this.f293391e;
        kotlin.jvm.internal.o.g(transitionInfo, "transitionInfo");
        lo0.i iVar = lo0.i.f298885d;
        lo0.i iVar2 = transitionInfo.f293443b;
        MJMaterialInfo mJMaterialInfo = transitionInfo.f293442a;
        if (iVar2 != iVar || kotlin.jvm.internal.o.b(mJMaterialInfo.f29674b, r.f293441d.f293442a.f29674b)) {
            pq0.a0 a0VarK4 = i1Var.k4();
            if (a0VarK4 != null) {
                String str = mJMaterialInfo.f29674b;
                kotlin.jvm.internal.o.f(str, "getMaterialID(...)");
                Iterator it = ((ArrayList) a0VarK4.f329777g.f329861i).iterator();
                while (it.hasNext()) {
                    a0VarK4.x((pq0.j0) it.next(), str);
                }
                a0VarK4.J(nq0.d.f313321f.a(nq0.d.f313320e), null);
            }
            pq0.a0 a0VarK42 = i1Var.k4();
            if (a0VarK42 != null) {
                pq0.i0.m(a0VarK42);
            }
            pb pbVarL3 = i1Var.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = i1Var.getContext().getString(R.string.m1t);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
            f0 f0Var = i1Var.E;
            if (f0Var != null) {
                f0Var.D = false;
            }
            if (f0Var != null) {
                f0Var.e(true, true);
            }
            kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new a(i1Var, null), 3, null);
        }
    }
}
