package ik5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import nj5.g2;
import nj5.v1;
import ti5.d1;
import wi5.z0;

/* loaded from: classes14.dex */
public class m0 extends l0 {

    /* renamed from: g */
    public final d1 f270740g;

    /* renamed from: h */
    public final String f270741h;

    /* renamed from: i */
    public final sj5.c f270742i;

    public m0(d1 packageDescriptor, nj5.o0 proto, pj5.g nameResolver, pj5.a metadataVersion, z zVar, gk5.q components, String debugName, di5.a classNames) {
        kotlin.jvm.internal.o.g(packageDescriptor, "packageDescriptor");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.o.g(components, "components");
        kotlin.jvm.internal.o.g(debugName, "debugName");
        kotlin.jvm.internal.o.g(classNames, "classNames");
        v1 v1Var = proto.f312240m;
        kotlin.jvm.internal.o.f(v1Var, "getTypeTable(...)");
        pj5.k kVar = new pj5.k(v1Var);
        pj5.l lVar = pj5.m.f327833a;
        g2 g2Var = proto.f312241n;
        kotlin.jvm.internal.o.f(g2Var, "getVersionRequirementTable(...)");
        gk5.t tVarA = components.a(packageDescriptor, nameResolver, kVar, lVar.a(g2Var), metadataVersion, zVar);
        List list = proto.f312237g;
        kotlin.jvm.internal.o.f(list, "getFunctionList(...)");
        List list2 = proto.f312238h;
        kotlin.jvm.internal.o.f(list2, "getPropertyList(...)");
        List list3 = proto.f312239i;
        kotlin.jvm.internal.o.f(list3, "getTypeAliasList(...)");
        super(tVarA, list, list2, list3, classNames);
        this.f270740g = packageDescriptor;
        this.f270741h = debugName;
        this.f270742i = ((z0) packageDescriptor).f392461h;
    }

    @Override // ik5.l0, dk5.t, dk5.w
    public ti5.j a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        aj5.a.a(this.f270735b.f248040a.f248016i, location, this.f270740g, name);
        return super.a(name, location);
    }

    @Override // dk5.t, dk5.w
    public Collection f(dk5.i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        Collection collectionI = i(kindFilter, nameFilter, bj5.d.f16554g);
        Iterable iterable = this.f270735b.f248040a.f248018k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ph5.h0.u(arrayList, ((vi5.c) it.next()).a(this.f270742i));
        }
        return ph5.n0.r0(collectionI, arrayList);
    }

    @Override // ik5.l0
    public void h(Collection result, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
    }

    @Override // ik5.l0
    public sj5.b l(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        return new sj5.b(this.f270742i, name);
    }

    @Override // ik5.l0
    public Set n() {
        return ph5.r0.f327433d;
    }

    @Override // ik5.l0
    public Set o() {
        return ph5.r0.f327433d;
    }

    @Override // ik5.l0
    public Set p() {
        return ph5.r0.f327433d;
    }

    @Override // ik5.l0
    public boolean q(sj5.g name) {
        boolean z16;
        kotlin.jvm.internal.o.g(name, "name");
        if (super.q(name)) {
            return true;
        }
        Iterable iterable = this.f270735b.f248040a.f248018k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z16 = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((vi5.c) it.next()).b(this.f270742i, name)) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        return z16;
    }

    public String toString() {
        return this.f270741h;
    }
}
