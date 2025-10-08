package we2;

import com.tencent.unit_rc.BaseObject;
import gf5.ew;
import gf5.jm;
import gf5.po;
import gf5.qr;
import gf5.sl;
import java.util.LinkedList;
import wq4.v96;
import wq4.w96;

/* loaded from: classes2.dex */
public final class p extends BaseObject implements n53.a {

    /* renamed from: e */
    public static final /* synthetic */ int f391385e = 0;

    /* renamed from: d */
    public final oh5.g f391386d = oh5.h.a(o.f391381d);

    public static final w96 g0(p pVar, qr qrVar, int i16) {
        pVar.getClass();
        if (qrVar == null) {
            return null;
        }
        w96 w96Var = new w96();
        LinkedList<sl> linkedList = qrVar.f243782d;
        if (linkedList != null) {
            for (sl slVar : linkedList) {
                LinkedList list = w96Var.getList(0);
                v96 v96Var = new v96();
                v96Var.set(0, Long.valueOf(slVar.f244312d));
                boolean[] zArr = slVar.f244325k2;
                v96Var.set(1, zArr[25] ? slVar.E : "");
                v96Var.set(2, 23);
                v96Var.set(3, zArr[34] ? slVar.N : "");
                jm jmVar = zArr[98] ? slVar.f244324j2 : new jm();
                v96Var.set(4, jmVar != null ? jmVar.A1[43] ? jmVar.U : com.tencent.mm.protobuf.g.f181695b : null);
                list.add(v96Var);
            }
        }
        return w96Var;
    }

    @Override // n53.a
    public String h1() {
        return "AndroidNativeMainFeedsCache";
    }

    @Override // n53.a
    public void r(po poVar, ew ewVar, di5.l onSuccess, di5.p onFail) {
        kotlin.jvm.internal.o.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.o.g(onFail, "onFail");
        kotlinx.coroutines.l.d((kotlinx.coroutines.x0) ((oh5.n) this.f391386d).getValue(), null, null, new n(poVar, ewVar, this, onSuccess, onFail, null), 3, null);
    }
}
