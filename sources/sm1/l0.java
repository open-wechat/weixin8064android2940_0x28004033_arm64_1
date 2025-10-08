package sm1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.br;
import wq4.rc5;

/* loaded from: classes4.dex */
public final class l0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ n0 f357387a;

    /* renamed from: b */
    public final /* synthetic */ o0 f357388b;

    /* renamed from: c */
    public final /* synthetic */ a f357389c;

    public l0(n0 n0Var, o0 o0Var, a aVar) {
        this.f357387a = n0Var;
        this.f357388b = o0Var;
        this.f357389c = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String ret_msg;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.HistoryCardListViewModel", "do delete card, errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        n0 n0Var = this.f357387a;
        n0Var.f357382h.postValue(Boolean.FALSE);
        int i16 = fVar.f66520a;
        androidx.lifecycle.j0 j0Var = n0Var.f357381g;
        if (i16 == 0 && fVar.f66521b == 0) {
            rc5 rc5Var = (rc5) fVar.f66523d;
            m2.j("MicroMsg.HistoryCardListViewModel", "do delete card, retCode: %s", Integer.valueOf(rc5Var.f408957d));
            if (rc5Var.f408957d == 0) {
                j0Var.postValue(this.f357388b);
                androidx.lifecycle.j0 j0Var2 = n0Var.f357380f;
                ArrayList arrayList = n0Var.f357401p;
                a aVar = this.f357389c;
                Boolean boolValueOf = arrayList != null ? Boolean.valueOf(arrayList.remove(aVar)) : null;
                StringBuilder sb6 = new StringBuilder("remove card, is removed: ");
                sb6.append(boolValueOf);
                sb6.append(", data type: ");
                sb6.append(aVar.f357317a);
                sb6.append(", errMsg: ");
                br brVar = aVar.f357319c;
                sb6.append(brVar != null ? brVar.f395851d : null);
                m2.j("MicroMsg.HistoryCardListViewModel", sb6.toString(), null);
                j0Var2.postValue(arrayList);
                return oh5.f0.f319900a;
            }
            ret_msg = ((rc5) fVar.f66523d).f408958e;
            kotlin.jvm.internal.o.f(ret_msg, "ret_msg");
        } else {
            ret_msg = "";
        }
        o0 o0Var = o0.f357409m;
        o0Var.f357411d = ret_msg;
        j0Var.postValue(o0Var);
        return oh5.f0.f319900a;
    }
}
