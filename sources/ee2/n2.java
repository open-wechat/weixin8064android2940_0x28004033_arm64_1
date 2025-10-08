package ee2;

import com.tencent.mm.plugin.finder.live.plugin.a80;
import md2.k4;
import zd2.c6;

/* loaded from: classes3.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(r2 r2Var) {
        super(1);
        this.f220665d = r2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a80 a80Var;
        uk2.h1 h1Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        r2 r2Var = this.f220665d;
        com.tencent.mm.sdk.platformtools.m2.j(r2Var.f220690g, "prepare shopping:" + zBooleanValue + ",list empty:" + ((c6) r2Var.c(c6.class)).f443652o.f15864a.isEmpty(), null);
        if (zBooleanValue) {
            if (((c6) r2Var.c(c6.class)).C3() && (a80Var = r2Var.f220716w) != null && (h1Var = a80Var.f105943r) != null) {
                h1Var.z();
            }
            uk2.e2.d(uk2.e2.f373655a, r2Var.f389186a, k4.f304092a.X(((c6) r2Var.c(c6.class)).f443651n), false, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
