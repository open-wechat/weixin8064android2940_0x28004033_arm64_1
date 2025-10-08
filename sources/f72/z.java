package f72;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a0 f226341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var) {
        super(0);
        this.f226341d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        a0 a0Var = this.f226341d;
        arrayList.add(new q0(a0Var.f226217g, a0Var));
        y62.k kVar = a0Var.f226217g;
        arrayList.add(new p0(kVar, a0Var));
        arrayList.add(new v(kVar, a0Var));
        arrayList.add(new e0(kVar, a0Var));
        arrayList.add(new l0(kVar, a0Var));
        arrayList.add(new e(kVar, a0Var));
        arrayList.add(new j(kVar, a0Var));
        arrayList.add(new n(kVar, a0Var));
        arrayList.add(new r(kVar, a0Var));
        arrayList.add(new h0(kVar, a0Var));
        arrayList.add(new r0(kVar, a0Var));
        arrayList.add(new m0(kVar, a0Var));
        return arrayList;
    }
}
