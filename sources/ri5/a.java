package ri5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jk5.b0;
import jk5.c0;
import ph5.r0;
import ti5.v0;
import wi5.o0;
import wk5.i0;
import wk5.n0;

/* loaded from: classes14.dex */
public final class a implements vi5.c {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f346413a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f346414b;

    public a(c0 storageManager, v0 module) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(module, "module");
        this.f346413a = storageManager;
        this.f346414b = module;
    }

    @Override // vi5.c
    public Collection a(sj5.c packageFqName) {
        kotlin.jvm.internal.o.g(packageFqName, "packageFqName");
        return r0.f327433d;
    }

    @Override // vi5.c
    public boolean b(sj5.c packageFqName, sj5.g name) {
        kotlin.jvm.internal.o.g(packageFqName, "packageFqName");
        kotlin.jvm.internal.o.g(name, "name");
        String strH = name.h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        if (!i0.w(strH, "Function", false) && !i0.w(strH, "KFunction", false) && !i0.w(strH, "SuspendFunction", false) && !i0.w(strH, "KSuspendFunction", false)) {
            return false;
        }
        o oVar = o.f346435b;
        return o.f346435b.a(packageFqName, strH) != null;
    }

    @Override // vi5.c
    public ti5.g c(sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        if (classId.f356866c || classId.k()) {
            return null;
        }
        String strB = classId.i().b();
        if (!n0.y(strB, "Function", false)) {
            return null;
        }
        sj5.c cVarH = classId.h();
        kotlin.jvm.internal.o.f(cVarH, "getPackageFqName(...)");
        n nVarA = o.f346435b.a(cVarH, strB);
        if (nVarA == null) {
            return null;
        }
        o0 o0Var = (o0) this.f346414b.T(cVarH);
        List list = (List) b0.a(o0Var.f392392h, o0Var, o0.f392389n[0]);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof qi5.d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        s.e.a(ph5.n0.X(arrayList2));
        return new c(this.f346413a, (qi5.d) ph5.n0.V(arrayList), nVarA.f346433a, nVarA.f346434b);
    }
}
