package mu1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import wq4.rf0;

/* loaded from: classes10.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f307023d;

    /* renamed from: e */
    public final /* synthetic */ n0 f307024e;

    /* renamed from: f */
    public final /* synthetic */ j0 f307025f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(kotlin.jvm.internal.h0 h0Var, n0 n0Var, j0 j0Var) {
        super(1);
        this.f307023d = h0Var;
        this.f307024e = n0Var;
        this.f307025f = j0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Object obj2 = this.f307023d.f292782d;
        j0 j0Var = this.f307025f;
        n0 n0Var = this.f307024e;
        List list = (List) obj2;
        if ((!list.isEmpty()) && j0Var.f307033o.f307008e.size() > iIntValue) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list.subList(0, iIntValue));
            String str = j0Var.f307029h;
            StringBuilder sb6 = new StringBuilder("setId:");
            rf0 rf0Var = ((y0) n0Var).f307111b;
            sb6.append(rf0Var != null ? Integer.valueOf(rf0Var.f409006g) : null);
            sb6.append(", spanCount changed, new spanCount:");
            sb6.append(iIntValue);
            sb6.append(", adapter try change data");
            m2.j(str, sb6.toString(), null);
            ((rd5.t0) rd5.t0.f344539d).B(new h0(j0Var, arrayList));
        }
        ((y0) this.f307024e).f307112c = iIntValue;
        return oh5.f0.f319900a;
    }
}
