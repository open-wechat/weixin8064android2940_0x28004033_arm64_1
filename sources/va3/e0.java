package va3;

import b94.x2;
import com.tencent.unit_rc.BaseObject;
import rd5.t0;
import rd5.u0;

/* loaded from: classes9.dex */
public final class e0 extends BaseObject implements x2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f380622d;

    public e0(g0 g0Var) {
        this.f380622d = g0Var;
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
            g0 g0Var = this.f380622d;
            if (g0Var.f380635r) {
                return;
            }
            g0Var.f380635r = true;
            u0 u0Var = t0.f344539d;
            f0 f0Var = new f0(g0Var);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            g0Var.f380636s = t0Var.z(f0Var, 5000L, false);
        }
    }

    @Override // b94.x2
    public void m(long j16, long j17, long j18) {
        ah0.v.V(new d0(this.f380622d, j16));
    }
}
