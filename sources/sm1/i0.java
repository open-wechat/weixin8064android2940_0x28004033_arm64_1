package sm1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.r43;

/* loaded from: classes4.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j0 f357367d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var) {
        super(1);
        this.f357367d = j0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String ret_msg;
        r43 r43Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar != null) {
            m2.j("MicroMsg.CouponAndGiftCardViewModel", "refresh coupon and gift list errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
            int i16 = fVar.f66520a;
            j0 j0Var = this.f357367d;
            if (i16 == 0 && fVar.f66521b == 0 && (r43Var = (r43) fVar.f66523d) != null) {
                m2.j("MicroMsg.CouponAndGiftCardViewModel", "refresh coupon and gift list retcode: " + r43Var.f408722d + ", retmsg: " + r43Var.f408723e, null);
                if (r43Var.f408722d == 0) {
                    j0Var.f357373n = 0;
                    boolean z16 = r43Var.f408724f;
                    androidx.lifecycle.j0 j0Var2 = j0Var.f357381g;
                    if (z16) {
                        j0Var2.postValue(o0.f357408i);
                    } else {
                        j0Var2.postValue(o0.f357407h);
                    }
                    j0Var.f357374o = r43Var;
                    j0Var.f357378d.postValue(r43Var.f408727i);
                    j0Var.f357380f.postValue(j0Var.F3(r43Var, true));
                } else {
                    ret_msg = r43Var.f408723e;
                    kotlin.jvm.internal.o.f(ret_msg, "ret_msg");
                }
            } else {
                ret_msg = "";
            }
            o0 o0Var = o0.f357409m;
            o0Var.f357411d = ret_msg;
            j0Var.f357381g.postValue(o0Var);
        }
        return oh5.f0.f319900a;
    }
}
