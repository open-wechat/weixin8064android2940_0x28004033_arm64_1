package ki5;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ni5.y3;

/* loaded from: classes11.dex */
public final class e0 implements TypeVariable, Type {

    /* renamed from: d */
    public final x f290491d;

    public e0(x typeParameter) {
        kotlin.jvm.internal.o.g(typeParameter, "typeParameter");
        this.f290491d = typeParameter;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !kotlin.jvm.internal.o.b(getName(), ((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public Type[] getBounds() {
        y3 y3Var = (y3) this.f290491d;
        y3Var.getClass();
        v vVar = y3.f311821g[0];
        Object objInvoke = y3Var.f311823e.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        List list = (List) objInvoke;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(h0.b((w) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public GenericDeclaration getGenericDeclaration() {
        throw new oh5.k("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f290491d));
    }

    @Override // java.lang.reflect.TypeVariable
    public String getName() {
        return ((y3) this.f290491d).b();
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        getName();
        getGenericDeclaration();
        throw null;
    }

    public String toString() {
        return getName();
    }
}
