package ni5;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f311679d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k0 k0Var) {
        super(0);
        this.f311679d = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f311679d;
        List<ti5.e2> typeParameters = k0Var.l().getTypeParameters();
        kotlin.jvm.internal.o.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(typeParameters, 10));
        for (ti5.e2 e2Var : typeParameters) {
            kotlin.jvm.internal.o.d(e2Var);
            arrayList.add(new y3(k0Var, e2Var));
        }
        return arrayList;
    }
}
