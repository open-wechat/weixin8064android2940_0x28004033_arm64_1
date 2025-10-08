package ni5;

import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes11.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f311826d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(f1 f1Var) {
        super(0);
        this.f311826d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Collection<ti5.g> collectionR = this.f311826d.a().R();
        kotlin.jvm.internal.o.f(collectionR, "getSealedSubclasses(...)");
        ArrayList arrayList = new ArrayList();
        for (ti5.g gVar : collectionR) {
            kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class clsK = o4.k(gVar);
            k1 k1Var = clsK != null ? new k1(clsK) : null;
            if (k1Var != null) {
                arrayList.add(k1Var);
            }
        }
        return arrayList;
    }
}
