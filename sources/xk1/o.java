package xk1;

import com.tencent.mm.sdk.platformtools.m2;
import wk5.n0;
import wq4.m96;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f424392d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(d0 d0Var) {
        super(1);
        this.f424392d = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String value = (String) obj;
        kotlin.jvm.internal.o.g(value, "value");
        d0 d0Var = this.f424392d;
        m2.j(d0Var.B1(), "load pageFrame : ".concat(value), null);
        d0Var.U.a("onTmplLoadEnd", System.currentTimeMillis());
        boolean zY = n0.y(value, "ok", false);
        boolean z16 = d0Var.W1;
        m96 m96Var = d0Var.K1;
        if (!z16) {
            d0Var.W1 = true;
            uk1.l.f373586a.k(m96Var, zY);
        }
        if (zY) {
            d0Var.J(-102);
            tj4.a.b(m96Var.f404791o, 114, 1, true);
        } else {
            d0Var.J(-103);
            tj4.a.b(m96Var.f404791o, 115, 1, true);
        }
        return oh5.f0.f319900a;
    }
}
