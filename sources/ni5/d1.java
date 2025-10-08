package ni5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f311640d;

    /* renamed from: e */
    public final /* synthetic */ k1 f311641e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f1 f1Var, k1 k1Var) {
        super(0);
        this.f311640d = f1Var;
        this.f311641e = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f311640d;
        Collection<kk5.o0> collectionA = f1Var.a().g().a();
        kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList(collectionA.size());
        for (kk5.o0 o0Var : collectionA) {
            kotlin.jvm.internal.o.d(o0Var);
            arrayList.add(new w3(o0Var, new b1(o0Var, f1Var, this.f311641e)));
        }
        if (!qi5.o.I(f1Var.a())) {
            boolean z16 = true;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ti5.h hVarJ = wj5.i.c(((w3) it.next()).f311800d).j();
                    kotlin.jvm.internal.o.f(hVarJ, "getKind(...)");
                    if (!(hVarJ == ti5.h.f364885e || hVarJ == ti5.h.f364888h)) {
                        z16 = false;
                        break;
                    }
                }
            }
            if (z16) {
                kk5.z0 z0VarF = ak5.f.e(f1Var.a()).f();
                kotlin.jvm.internal.o.f(z0VarF, "getAnyType(...)");
                arrayList.add(new w3(z0VarF, c1.f311632d));
            }
        }
        return tk5.a.b(arrayList);
    }
}
