package sm1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.p43;
import wq4.y50;

/* loaded from: classes4.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n0 f357383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(n0 n0Var) {
        super(1);
        this.f357383d = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String ret_msg;
        p43 p43Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar != null) {
            m2.j("MicroMsg.HistoryCardListViewModel", "Force refresh card, errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
            int i16 = fVar.f66520a;
            n0 n0Var = this.f357383d;
            if (i16 == 0 && fVar.f66521b == 0 && (p43Var = (p43) fVar.f66523d) != null) {
                m2.j("MicroMsg.HistoryCardListViewModel", "Force refresh card, retcode: " + p43Var.f407061d + ", retmsg: " + p43Var.f407062e, null);
                if (p43Var.f407061d == 0) {
                    n0Var.f357399n = 0;
                    boolean z16 = p43Var.f407063f;
                    androidx.lifecycle.j0 j0Var = n0Var.f357381g;
                    if (z16) {
                        j0Var.postValue(o0.f357408i);
                    } else {
                        j0Var.postValue(o0.f357407h);
                    }
                    n0Var.f357400o = p43Var;
                    n0Var.f357378d.postValue(p43Var.f407066i);
                    androidx.lifecycle.j0 j0Var2 = n0Var.f357380f;
                    y50 items_list = p43Var.f407067m;
                    kotlin.jvm.internal.o.f(items_list, "items_list");
                    j0Var2.postValue(n0Var.F3(items_list, true));
                } else {
                    ret_msg = p43Var.f407062e;
                    kotlin.jvm.internal.o.f(ret_msg, "ret_msg");
                }
            } else {
                ret_msg = "";
            }
            o0 o0Var = o0.f357409m;
            o0Var.f357411d = ret_msg;
            n0Var.f357381g.postValue(o0Var);
        }
        return oh5.f0.f319900a;
    }
}
