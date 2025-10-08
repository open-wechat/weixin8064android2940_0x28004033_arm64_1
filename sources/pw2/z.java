package pw2;

import java.util.List;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f331351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(f0 f0Var) {
        super(2);
        this.f331351d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List list = (List) obj2;
        kotlin.jvm.internal.o.g(list, "list");
        if (zBooleanValue) {
            f0 f0Var = this.f331351d;
            j jVar = f0Var.f331273b;
            jVar.getClass();
            ah0.v.V(new g(jVar, list));
            ah0.v.V(new t(f0Var));
        }
        return oh5.f0.f319900a;
    }
}
