package vj5;

import kk5.d3;
import kk5.l2;

/* loaded from: classes11.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f383644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(a0 a0Var) {
        super(1);
        this.f383644d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l2 it = (l2) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.a()) {
            return "*";
        }
        kk5.o0 type = it.getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        String strV = this.f383644d.v(type);
        if (it.b() == d3.f291134f) {
            return strV;
        }
        return it.b() + ' ' + strV;
    }
}
