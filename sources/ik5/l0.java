package ik5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import ti5.d2;
import ti5.v1;

/* loaded from: classes14.dex */
public abstract class l0 extends dk5.t {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f270734f = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(l0.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(l0.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};

    /* renamed from: b, reason: collision with root package name */
    public final gk5.t f270735b;

    /* renamed from: c, reason: collision with root package name */
    public final b0 f270736c;

    /* renamed from: d, reason: collision with root package name */
    public final jk5.x f270737d;

    /* renamed from: e, reason: collision with root package name */
    public final jk5.y f270738e;

    public l0(gk5.t c16, List functionList, List propertyList, List typeAliasList, di5.a classNames) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(functionList, "functionList");
        kotlin.jvm.internal.o.g(propertyList, "propertyList");
        kotlin.jvm.internal.o.g(typeAliasList, "typeAliasList");
        kotlin.jvm.internal.o.g(classNames, "classNames");
        this.f270735b = c16;
        gk5.q qVar = c16.f248040a;
        qVar.f248010c.getClass();
        this.f270736c = new i0(this, functionList, propertyList, typeAliasList);
        this.f270737d = ((jk5.u) qVar.f248008a).b(new j0(classNames));
        this.f270738e = ((jk5.u) qVar.f248008a).e(new k0(this));
    }

    @Override // dk5.t, dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        if (q(name)) {
            return this.f270735b.f248040a.b(l(name));
        }
        i0 i0Var = (i0) this.f270736c;
        if (!((LinkedHashMap) i0Var.f270719c).keySet().contains(name)) {
            return null;
        }
        i0Var.getClass();
        return (d2) ((jk5.q) i0Var.f270722f).invoke(name);
    }

    @Override // dk5.t, dk5.s
    public Set b() {
        i0 i0Var = (i0) this.f270736c;
        return (Set) jk5.b0.a(i0Var.f270723g, i0Var, i0.f270716j[0]);
    }

    @Override // dk5.t, dk5.s
    public Set c() {
        jk5.y yVar = this.f270738e;
        ki5.v p16 = f270734f[1];
        kotlin.jvm.internal.o.g(yVar, "<this>");
        kotlin.jvm.internal.o.g(p16, "p");
        return (Set) ((jk5.m) yVar).invoke();
    }

    @Override // dk5.t, dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return ((i0) this.f270736c).a(name, location);
    }

    @Override // dk5.t, dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return ((i0) this.f270736c).b(name, location);
    }

    @Override // dk5.t, dk5.s
    public Set g() {
        i0 i0Var = (i0) this.f270736c;
        return (Set) jk5.b0.a(i0Var.f270724h, i0Var, i0.f270716j[1]);
    }

    public abstract void h(Collection collection, di5.l lVar);

    public final Collection i(dk5.i kindFilter, di5.l nameFilter, bj5.a location) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        kotlin.jvm.internal.o.g(location, "location");
        ArrayList arrayList = new ArrayList(0);
        if (kindFilter.a(dk5.i.f212229f)) {
            h(arrayList, nameFilter);
        }
        i0 i0Var = (i0) this.f270736c;
        i0Var.getClass();
        boolean zA = kindFilter.a(dk5.i.f212233j);
        wj5.n nVar = wj5.n.f392530d;
        if (zA) {
            Set<sj5.g> set = (Set) jk5.b0.a(i0Var.f270724h, i0Var, i0.f270716j[1]);
            ArrayList arrayList2 = new ArrayList();
            for (sj5.g gVar : set) {
                if (((Boolean) nameFilter.invoke(gVar)).booleanValue()) {
                    arrayList2.addAll(i0Var.b(gVar, location));
                }
            }
            ph5.g0.t(arrayList2, nVar);
            arrayList.addAll(arrayList2);
        }
        if (kindFilter.a(dk5.i.f212232i)) {
            Set<sj5.g> set2 = (Set) jk5.b0.a(i0Var.f270723g, i0Var, i0.f270716j[0]);
            ArrayList arrayList3 = new ArrayList();
            for (sj5.g gVar2 : set2) {
                if (((Boolean) nameFilter.invoke(gVar2)).booleanValue()) {
                    arrayList3.addAll(i0Var.a(gVar2, location));
                }
            }
            ph5.g0.t(arrayList3, nVar);
            arrayList.addAll(arrayList3);
        }
        if (kindFilter.a(dk5.i.f212235l)) {
            for (sj5.g gVar3 : m()) {
                if (((Boolean) nameFilter.invoke(gVar3)).booleanValue()) {
                    tk5.a.a(arrayList, this.f270735b.f248040a.b(l(gVar3)));
                }
            }
        }
        if (kindFilter.a(dk5.i.f212230g)) {
            for (Object name : ((LinkedHashMap) i0Var.f270719c).keySet()) {
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    i0Var.getClass();
                    kotlin.jvm.internal.o.g(name, "name");
                    tk5.a.a(arrayList, (d2) ((jk5.q) i0Var.f270722f).invoke(name));
                }
            }
        }
        return tk5.a.b(arrayList);
    }

    public void j(sj5.g name, List functions) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(functions, "functions");
    }

    public void k(sj5.g name, List descriptors) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(descriptors, "descriptors");
    }

    public abstract sj5.b l(sj5.g gVar);

    public final Set m() {
        return (Set) jk5.b0.a(this.f270737d, this, f270734f[0]);
    }

    public abstract Set n();

    public abstract Set o();

    public abstract Set p();

    public boolean q(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        return m().contains(name);
    }

    public boolean r(v1 function) {
        kotlin.jvm.internal.o.g(function, "function");
        return true;
    }
}
