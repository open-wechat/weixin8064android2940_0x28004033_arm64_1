package kj5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f290707a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f290708b;

    public a1(b1 b1Var, String className) {
        kotlin.jvm.internal.o.g(className, "className");
        this.f290708b = b1Var;
        this.f290707a = className;
    }

    public final void a(String name, di5.l block) {
        String str;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(block, "block");
        Map map = this.f290708b.f290712a;
        z0 z0Var = new z0(this, name);
        block.invoke(z0Var);
        String internalName = z0Var.f290798d.f290707a;
        List list = z0Var.f290796b;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        ArrayList arrayList2 = (ArrayList) list;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((oh5.l) it.next()).f319907d);
        }
        String ret = (String) z0Var.f290797c.f319907d;
        String name2 = z0Var.f290795a;
        kotlin.jvm.internal.o.g(name2, "name");
        kotlin.jvm.internal.o.g(ret, "ret");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(name2);
        sb6.append('(');
        sb6.append(ph5.n0.e0(arrayList, "", null, null, 0, null, lj5.z0.f298495d, 30, null));
        sb6.append(')');
        if (ret.length() > 1) {
            str = "L" + ret + ';';
        } else {
            str = ret;
        }
        sb6.append(str);
        String jvmDescriptor = sb6.toString();
        kotlin.jvm.internal.o.g(internalName, "internalName");
        kotlin.jvm.internal.o.g(jvmDescriptor, "jvmDescriptor");
        String str2 = internalName + '.' + jvmDescriptor;
        e1 e1Var = (e1) z0Var.f290797c.f319908e;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList3.add((e1) ((oh5.l) it5.next()).f319908e);
        }
        map.put(str2, new s0(e1Var, arrayList3));
    }
}
