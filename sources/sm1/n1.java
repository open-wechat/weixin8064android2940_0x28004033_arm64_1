package sm1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.f93;

/* loaded from: classes4.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f357402d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(o1 o1Var) {
        super(1);
        this.f357402d = o1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String ret_msg;
        f93 f93Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar != null) {
            m2.j("MicroMsg.MemberHistoryCardListViewModel", "refresh member history card, errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
            int i16 = fVar.f66520a;
            o1 o1Var = this.f357402d;
            if (i16 == 0 && fVar.f66521b == 0 && (f93Var = (f93) fVar.f66523d) != null) {
                m2.j("MicroMsg.MemberHistoryCardListViewModel", "refresh member history card, retcode: " + f93Var.f398883d + ", retmsg: " + f93Var.f398884e, null);
                if (f93Var.f398883d == 0) {
                    o1Var.f357414n = 0;
                    boolean z16 = f93Var.f398885f;
                    androidx.lifecycle.j0 j0Var = o1Var.f357381g;
                    if (z16) {
                        j0Var.postValue(o0.f357408i);
                    } else {
                        j0Var.postValue(o0.f357407h);
                    }
                    o1Var.f357415o = f93Var;
                    o1Var.f357378d.postValue(f93Var.f398888i);
                    androidx.lifecycle.j0 j0Var2 = o1Var.f357380f;
                    LinkedList items = f93Var.f398889m;
                    kotlin.jvm.internal.o.f(items, "items");
                    j0Var2.postValue(o1Var.F3(items, true));
                } else {
                    ret_msg = f93Var.f398884e;
                    kotlin.jvm.internal.o.f(ret_msg, "ret_msg");
                }
            } else {
                ret_msg = "";
            }
            o0 o0Var = o0.f357409m;
            o0Var.f357411d = ret_msg;
            o1Var.f357381g.postValue(o0Var);
        }
        return oh5.f0.f319900a;
    }
}
