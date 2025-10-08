package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.chatting.t3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.flow.q2;
import rg0.j1;

/* loaded from: classes7.dex */
public final class v extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new ky4.a();
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        ArrayList arrayList = new ArrayList();
        LinkedList linkedListK = ((ky4.a) O3()).k();
        if (linkedListK != null) {
            Iterator it = linkedListK.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                sn0.f0 f0Var = sn0.g0.U0;
                ky4.a aVar = (ky4.a) O3();
                i8 i8VarN = f0Var.n(aVar.getString(aVar.f25376d + 1), jLongValue);
                if (i8VarN != null) {
                    arrayList.add(i8VarN);
                }
            }
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d1) d05.z.f207384a.a(activity).a(d1.class)).K3(arrayList, dc.d(action.f428831b), 0);
        return true;
    }

    @Override // i10.i
    public void U3() {
        rn0.i1 i1Var;
        WeakReference weakReference = t3.f190173a.f190126c;
        if (weakReference == null || (i1Var = (rn0.i1) weakReference.get()) == null) {
            return;
        }
        i1Var.z6(rn0.h1.trans);
    }

    @Override // i10.i
    public void V3(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        qn4.c cVarM = ((ky4.a) O3()).m();
        if (cVarM == null) {
            return;
        }
        qs.k kVar = new qs.k(toUser, cVarM);
        kVar.f339441c = "forward_merge_record";
        ((gs.m) ((hs.b0) bv4.n0.c(hs.b0.class))).getClass();
        zs.l lVar = new zs.l(kVar);
        ((ll.o) ((i73.i) bv4.n0.c(i73.i.class))).getClass();
        i73.p[] pVarArr = i73.p.f268070d;
        kotlinx.coroutines.flow.j jVarKa = ll.f.f298652a[5] == 1 ? ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ka(lVar) : q2.b(0, 0, null, 7, null);
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new u(jVarKa, null), 1, null);
        }
    }
}
