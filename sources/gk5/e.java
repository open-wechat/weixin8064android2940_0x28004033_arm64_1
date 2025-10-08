package gk5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nj5.l1;
import nj5.s1;
import nj5.y1;

/* loaded from: classes14.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final fk5.a f247951a;

    /* renamed from: b, reason: collision with root package name */
    public final g f247952b;

    public e(ti5.v0 module, ti5.c1 notFoundClasses, fk5.a protocol) {
        kotlin.jvm.internal.o.g(module, "module");
        kotlin.jvm.internal.o.g(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.o.g(protocol, "protocol");
        this.f247951a = protocol;
        this.f247952b = new g(module, notFoundClasses);
    }

    @Override // gk5.h
    public List a(x0 container, uj5.h0 proto, c kind) {
        List list;
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(kind, "kind");
        boolean z16 = proto instanceof nj5.r;
        fk5.a aVar = this.f247951a;
        if (z16) {
            list = (List) ((nj5.r) proto).f(aVar.f230725b);
        } else if (proto instanceof nj5.j0) {
            list = (List) ((nj5.j0) proto).f(aVar.f230727d);
        } else {
            if (!(proto instanceof nj5.u0)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int iOrdinal = kind.ordinal();
            if (iOrdinal == 1) {
                list = (List) ((nj5.u0) proto).f(aVar.f230729f);
            } else if (iOrdinal == 2) {
                list = (List) ((nj5.u0) proto).f(aVar.f230730g);
            } else {
                if (iOrdinal != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto".toString());
                }
                list = (List) ((nj5.u0) proto).f(aVar.f230731h);
            }
        }
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f247952b.a((nj5.k) it.next(), container.f248062a));
        }
        return arrayList;
    }

    @Override // gk5.h
    public List b(x0 container, uj5.h0 callableProto, c kind, int i16, y1 proto) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(callableProto, "callableProto");
        kotlin.jvm.internal.o.g(kind, "kind");
        kotlin.jvm.internal.o.g(proto, "proto");
        Iterable iterable = (List) proto.f(this.f247951a.f230737n);
        if (iterable == null) {
            iterable = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f247952b.a((nj5.k) it.next(), container.f248062a));
        }
        return arrayList;
    }

    @Override // gk5.d
    public Object c(x0 container, nj5.u0 proto, kk5.o0 expectedType) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(expectedType, "expectedType");
        nj5.h hVar = (nj5.h) pj5.i.a(proto, this.f247951a.f230736m);
        if (hVar == null) {
            return null;
        }
        return this.f247952b.c(expectedType, hVar, container.f248062a);
    }

    @Override // gk5.h
    public List d(x0 container, uj5.h0 proto, c kind) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(kind, "kind");
        boolean z16 = proto instanceof nj5.j0;
        List list = null;
        fk5.a aVar = this.f247951a;
        if (z16) {
            uj5.u uVar = aVar.f230728e;
            if (uVar != null) {
                list = (List) ((nj5.j0) proto).f(uVar);
            }
        } else {
            if (!(proto instanceof nj5.u0)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int iOrdinal = kind.ordinal();
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            uj5.u uVar2 = aVar.f230732i;
            if (uVar2 != null) {
                list = (List) ((nj5.u0) proto).f(uVar2);
            }
        }
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f247952b.a((nj5.k) it.next(), container.f248062a));
        }
        return arrayList;
    }

    @Override // gk5.h
    public List e(x0 container, nj5.u0 proto) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        uj5.u uVar = this.f247951a.f230734k;
        List list = uVar != null ? (List) proto.f(uVar) : null;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f247952b.a((nj5.k) it.next(), container.f248062a));
        }
        return arrayList;
    }

    @Override // gk5.h
    public List f(x0 container, nj5.c0 proto) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        Iterable iterable = (List) proto.f(this.f247951a.f230735l);
        if (iterable == null) {
            iterable = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f247952b.a((nj5.k) it.next(), container.f248062a));
        }
        return arrayList;
    }

    @Override // gk5.h
    public List g(l1 proto, pj5.g nameResolver) {
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.f(this.f247951a.f230738o);
        if (iterable == null) {
            iterable = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f247952b.a((nj5.k) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // gk5.h
    public List h(v0 container) {
        kotlin.jvm.internal.o.g(container, "container");
        Iterable iterable = (List) container.f248054d.f(this.f247951a.f230726c);
        if (iterable == null) {
            iterable = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f247952b.a((nj5.k) it.next(), container.f248062a));
        }
        return arrayList;
    }

    @Override // gk5.h
    public List i(x0 container, nj5.u0 proto) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        uj5.u uVar = this.f247951a.f230733j;
        List list = uVar != null ? (List) proto.f(uVar) : null;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f247952b.a((nj5.k) it.next(), container.f248062a));
        }
        return arrayList;
    }

    @Override // gk5.d
    public Object j(x0 container, nj5.u0 proto, kk5.o0 expectedType) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(expectedType, "expectedType");
        return null;
    }

    @Override // gk5.h
    public List k(s1 proto, pj5.g nameResolver) {
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.f(this.f247951a.f230739p);
        if (iterable == null) {
            iterable = ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f247952b.a((nj5.k) it.next(), nameResolver));
        }
        return arrayList;
    }
}
