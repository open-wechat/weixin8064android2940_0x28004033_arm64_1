package p23;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r0 f323787d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(r0 r0Var) {
        super(0);
        this.f323787d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323787d;
        m2.j(r0Var.f323899t, "cleanupByConnError", null);
        y33.i.Lb(y33.j.f429387e, r0Var.f323896q, "onConnException", "", null, 1.0E-4f, 8, null);
        r0Var.f323893n = 16;
        Iterator it = r0Var.f323886g.iterator();
        while (it.hasNext()) {
            ((j23.q) it.next()).S7();
        }
        r0Var.f323900u = null;
        r0.m(r0Var);
        return oh5.f0.f319900a;
    }
}
