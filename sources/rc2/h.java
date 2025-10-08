package rc2;

import org.json.JSONException;
import wq4.lx1;
import wq4.rv1;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(f0 f0Var) {
        super(1);
        this.f344204d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        rv1 info = (rv1) obj;
        kotlin.jvm.internal.o.g(info, "info");
        f0 f0Var = this.f344204d;
        yk2.a aVar = f0Var.I;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        lx1 lx1Var = new lx1();
        lx1Var.set(0, 1);
        lx1Var.set(1, 1);
        lx1Var.set(2, new com.tencent.mm.protobuf.g(info.toByteArray()));
        yk2.a.p(aVar, lx1Var, null, 2, null);
        yk2.a aVar2 = f0Var.I;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        tb2.e eVarU2 = aVar2.U2();
        if (eVarU2 != null) {
            w62.c.b(w62.c.f389175a, eVarU2, 3, 1, null, 0, 24, null);
        }
        return oh5.f0.f319900a;
    }
}
