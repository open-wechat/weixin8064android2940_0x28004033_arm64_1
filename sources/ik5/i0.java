package ik5;

import gk5.t0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nj5.o1;
import nj5.u0;
import ph5.b1;

/* loaded from: classes14.dex */
public final class i0 implements b0 {

    /* renamed from: j */
    public static final /* synthetic */ ki5.v[] f270716j = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(i0.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(i0.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

    /* renamed from: a */
    public final Map f270717a;

    /* renamed from: b */
    public final Map f270718b;

    /* renamed from: c */
    public final Map f270719c;

    /* renamed from: d */
    public final jk5.v f270720d;

    /* renamed from: e */
    public final jk5.v f270721e;

    /* renamed from: f */
    public final jk5.w f270722f;

    /* renamed from: g */
    public final jk5.x f270723g;

    /* renamed from: h */
    public final jk5.x f270724h;

    /* renamed from: i */
    public final /* synthetic */ l0 f270725i;

    public i0(l0 l0Var, List functionList, List propertyList, List typeAliasList) {
        kotlin.jvm.internal.o.g(functionList, "functionList");
        kotlin.jvm.internal.o.g(propertyList, "propertyList");
        kotlin.jvm.internal.o.g(typeAliasList, "typeAliasList");
        this.f270725i = l0Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : functionList) {
            sj5.g gVarB = t0.b(l0Var.f270735b.f248041b, ((nj5.j0) ((uj5.h0) obj)).f312103i);
            Object arrayList = linkedHashMap.get(gVarB);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(gVarB, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f270717a = c(linkedHashMap);
        l0 l0Var2 = this.f270725i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : propertyList) {
            sj5.g gVarB2 = t0.b(l0Var2.f270735b.f248041b, ((u0) ((uj5.h0) obj2)).f312339i);
            Object arrayList2 = linkedHashMap2.get(gVarB2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(gVarB2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        this.f270718b = c(linkedHashMap2);
        this.f270725i.f270735b.f248040a.f248010c.getClass();
        l0 l0Var3 = this.f270725i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj3 : typeAliasList) {
            sj5.g gVarB3 = t0.b(l0Var3.f270735b.f248041b, ((o1) ((uj5.h0) obj3)).f312249h);
            Object arrayList3 = linkedHashMap3.get(gVarB3);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap3.put(gVarB3, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        this.f270719c = c(linkedHashMap3);
        this.f270720d = ((jk5.u) this.f270725i.f270735b.f248040a.f248008a).c(new e0(this));
        this.f270721e = ((jk5.u) this.f270725i.f270735b.f248040a.f248008a).c(new f0(this));
        this.f270722f = ((jk5.u) this.f270725i.f270735b.f248040a.f248008a).d(new g0(this));
        l0 l0Var4 = this.f270725i;
        this.f270723g = ((jk5.u) l0Var4.f270735b.f248040a.f248008a).b(new d0(this, l0Var4));
        l0 l0Var5 = this.f270725i;
        this.f270724h = ((jk5.u) l0Var5.f270735b.f248040a.f248008a).b(new h0(this, l0Var5));
    }

    public Collection a(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return !((Set) jk5.b0.a(this.f270723g, this, f270716j[0])).contains(name) ? ph5.p0.f327427d : (Collection) ((jk5.r) this.f270720d).invoke(name);
    }

    public Collection b(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return !((Set) jk5.b0.a(this.f270724h, this, f270716j[1])).contains(name) ? ph5.p0.f327427d : (Collection) ((jk5.r) this.f270721e).invoke(name);
    }

    public final Map c(Map map) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap(b1.c(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<uj5.c> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
            for (uj5.c cVar : iterable) {
                int serializedSize = cVar.getSerializedSize();
                int iF = uj5.j.f(serializedSize) + serializedSize;
                if (iF > 4096) {
                    iF = 4096;
                }
                uj5.j jVarJ = uj5.j.j(byteArrayOutputStream, iF);
                jVarJ.v(serializedSize);
                cVar.a(jVarJ);
                jVarJ.i();
                arrayList.add(oh5.f0.f319900a);
            }
            linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap;
    }
}
