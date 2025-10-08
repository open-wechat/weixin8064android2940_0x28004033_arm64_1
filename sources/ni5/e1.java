package ni5;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f311645d;

    /* renamed from: e */
    public final /* synthetic */ k1 f311646e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, k1 k1Var) {
        super(0);
        this.f311645d = f1Var;
        this.f311646e = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        List<ti5.e2> listL = this.f311645d.a().l();
        kotlin.jvm.internal.o.f(listL, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(listL, 10));
        for (ti5.e2 e2Var : listL) {
            kotlin.jvm.internal.o.d(e2Var);
            arrayList.add(new y3(this.f311646e, e2Var));
        }
        return arrayList;
    }
}
