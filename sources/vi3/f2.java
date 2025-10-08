package vi3;

/* loaded from: classes3.dex */
public final class f2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ n2 f382536d;

    public f2(n2 n2Var) {
        this.f382536d = n2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((li3.b) obj).f298291a == 1) {
            n2 n2Var = this.f382536d;
            n2Var.f382645e.F3(1, new b2(n2Var));
            c2 c2Var = new c2(n2Var);
            li3.a aVar = n2Var.f382645e;
            aVar.F3(4, c2Var);
            aVar.F3(2, new d2(n2Var));
            aVar.F3(3, new e2(n2Var));
        }
    }
}
