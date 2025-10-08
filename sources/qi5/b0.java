package qi5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kk5.o0;
import kk5.z2;
import ph5.c1;
import ph5.n0;
import ti5.d1;
import wi5.z0;

/* loaded from: classes14.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f337484a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f337485b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f337486c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f337487d;

    static {
        a0[] a0VarArrValues = a0.values();
        ArrayList arrayList = new ArrayList(a0VarArrValues.length);
        for (a0 a0Var : a0VarArrValues) {
            arrayList.add(a0Var.f337480e);
        }
        f337484a = n0.V0(arrayList);
        z[] zVarArrValues = z.values();
        ArrayList arrayList2 = new ArrayList(zVarArrValues.length);
        for (z zVar : zVarArrValues) {
            arrayList2.add(zVar.f337578d);
        }
        n0.V0(arrayList2);
        f337485b = new HashMap();
        f337486c = new HashMap();
        c1.h(new oh5.l(z.f337573e, sj5.g.k("ubyteArrayOf")), new oh5.l(z.f337574f, sj5.g.k("ushortArrayOf")), new oh5.l(z.f337575g, sj5.g.k("uintArrayOf")), new oh5.l(z.f337576h, sj5.g.k("ulongArrayOf")));
        a0[] a0VarArrValues2 = a0.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (a0 a0Var2 : a0VarArrValues2) {
            linkedHashSet.add(a0Var2.f337481f.j());
        }
        f337487d = linkedHashSet;
        for (a0 a0Var3 : a0.values()) {
            HashMap map = f337485b;
            sj5.b bVar = a0Var3.f337481f;
            sj5.b bVar2 = a0Var3.f337479d;
            map.put(bVar, bVar2);
            f337486c.put(bVar2, a0Var3.f337481f);
        }
    }

    public static final boolean a(o0 type) {
        ti5.j jVarI;
        kotlin.jvm.internal.o.g(type, "type");
        if (z2.o(type) || (jVarI = type.w0().i()) == null) {
            return false;
        }
        ti5.m mVarE = jVarI.e();
        return (mVarE instanceof d1) && kotlin.jvm.internal.o.b(((z0) ((d1) mVarE)).f392461h, x.f337566k) && f337484a.contains(jVarI.getName());
    }
}
