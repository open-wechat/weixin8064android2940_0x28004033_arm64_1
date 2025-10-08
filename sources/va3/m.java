package va3;

import b94.x2;
import com.tencent.unit_rc.BaseObject;
import rd5.t0;
import rd5.u0;

/* loaded from: classes9.dex */
public final class m extends BaseObject implements x2 {

    /* renamed from: d */
    public final /* synthetic */ p f380657d;

    public m(p pVar) {
        this.f380657d = pVar;
    }

    @Override // b94.x2
    public void Q(byte[] item, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // b94.x2
    public void e(byte[] item, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (i16 == 3) {
            p pVar = this.f380657d;
            if (pVar.f380674s) {
                return;
            }
            pVar.f380674s = true;
            u0 u0Var = t0.f344539d;
            o oVar = new o(pVar);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            pVar.f380675t = t0Var.z(oVar, 5000L, false);
        }
    }

    @Override // b94.x2
    public void m(long j16, long j17, long j18) {
        ah0.v.V(new l(this.f380657d, j16));
    }
}
