package xk1;

import java.util.List;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f424399d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(d0 d0Var) {
        super(3);
        this.f424399d = d0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String titles = (String) obj;
        String data = (String) obj2;
        List performance = (List) obj3;
        kotlin.jvm.internal.o.g(titles, "titles");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(performance, "performance");
        d0 d0Var = this.f424399d;
        d0Var.U.c(titles, data, d0Var.f171880a, performance);
        return oh5.f0.f319900a;
    }
}
