package gk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ti5.l2;
import ti5.x1;
import wi5.t1;

/* loaded from: classes14.dex */
public final class g {

    /* renamed from: a */
    public final ti5.v0 f247963a;

    /* renamed from: b */
    public final ti5.c1 f247964b;

    public g(ti5.v0 module, ti5.c1 notFoundClasses) {
        kotlin.jvm.internal.o.g(module, "module");
        kotlin.jvm.internal.o.g(notFoundClasses, "notFoundClasses");
        this.f247963a = module;
        this.f247964b = notFoundClasses;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [oh5.l] */
    public final ui5.c a(nj5.k proto, pj5.g nameResolver) {
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        ti5.g gVarC = ti5.l0.c(this.f247963a, t0.a(nameResolver, proto.f312131f), this.f247964b);
        Map mapO = ph5.q0.f327432d;
        if (proto.f312132g.size() != 0 && !mk5.m.f(gVarC)) {
            int i16 = wj5.i.f392520a;
            if (wj5.i.o(gVarC, ti5.h.f364888h)) {
                Collection collectionP = gVarC.P();
                kotlin.jvm.internal.o.f(collectionP, "getConstructors(...)");
                ti5.n0 n0Var = (ti5.f) ph5.n0.y0(collectionP);
                if (n0Var != null) {
                    List listV = ((wi5.j0) n0Var).V();
                    kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
                    int iC = ph5.b1.c(ph5.d0.q(listV, 10));
                    if (iC < 16) {
                        iC = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                    for (Object obj : listV) {
                        linkedHashMap.put(((wi5.v) ((l2) obj)).getName(), obj);
                    }
                    List<nj5.i> list = proto.f312132g;
                    kotlin.jvm.internal.o.f(list, "getArgumentList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (nj5.i iVar : list) {
                        kotlin.jvm.internal.o.d(iVar);
                        ti5.q qVar = (l2) linkedHashMap.get(t0.b(nameResolver, iVar.f312071f));
                        if (qVar != null) {
                            sj5.g gVarB = t0.b(nameResolver, iVar.f312071f);
                            kk5.o0 type = ((t1) qVar).getType();
                            kotlin.jvm.internal.o.f(type, "getType(...)");
                            nj5.h hVar = iVar.f312072g;
                            kotlin.jvm.internal.o.f(hVar, "getValue(...)");
                            yj5.g gVarC2 = c(type, hVar, nameResolver);
                            lVar = b(gVarC2, type, hVar) ? gVarC2 : null;
                            if (lVar == null) {
                                String message = "Unexpected argument value: actual type " + hVar.f312048f + " != expected type " + type;
                                kotlin.jvm.internal.o.g(message, "message");
                                lVar = new yj5.l(message);
                            }
                            lVar = new oh5.l(gVarB, lVar);
                        }
                        if (lVar != null) {
                            arrayList.add(lVar);
                        }
                    }
                    mapO = ph5.c1.o(arrayList);
                }
            }
        }
        return new ui5.d(gVarC.k(), mapO, x1.f364928a);
    }

    public final boolean b(yj5.g gVar, kk5.o0 o0Var, nj5.h hVar) {
        nj5.g gVar2 = hVar.f312048f;
        int i16 = gVar2 == null ? -1 : f.f247955a[gVar2.ordinal()];
        if (i16 != 10) {
            ti5.v0 v0Var = this.f247963a;
            if (i16 != 13) {
                return kotlin.jvm.internal.o.b(gVar.a(v0Var), o0Var);
            }
            if (!((gVar instanceof yj5.b) && ((List) ((yj5.b) gVar).f437457a).size() == hVar.f312056q.size())) {
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
            }
            kk5.o0 o0VarG = v0Var.h().g(o0Var);
            kotlin.jvm.internal.o.f(o0VarG, "getArrayElementType(...)");
            yj5.b bVar = (yj5.b) gVar;
            Iterable iterableG = ph5.c0.g((Collection) bVar.f437457a);
            if (!(iterableG instanceof Collection) || !((Collection) iterableG).isEmpty()) {
                ph5.x0 it = iterableG.iterator();
                while (((ji5.j) it).f280347f) {
                    int iB = it.b();
                    yj5.g gVar3 = (yj5.g) ((List) bVar.f437457a).get(iB);
                    nj5.h hVar2 = (nj5.h) hVar.f312056q.get(iB);
                    kotlin.jvm.internal.o.f(hVar2, "getArrayElement(...)");
                    if (!b(gVar3, o0VarG, hVar2)) {
                        return false;
                    }
                }
            }
        } else {
            ti5.j jVarI = o0Var.w0().i();
            ti5.g gVar4 = jVarI instanceof ti5.g ? (ti5.g) jVarI : null;
            if (gVar4 != null) {
                sj5.g gVar5 = qi5.o.f337498e;
                if (!qi5.o.c(gVar4, qi5.w.Q)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final yj5.g c(kk5.o0 expectedType, nj5.h value, pj5.g nameResolver) {
        yj5.g eVar;
        kotlin.jvm.internal.o.g(expectedType, "expectedType");
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        Boolean boolC = pj5.f.N.c(value.f312058s);
        kotlin.jvm.internal.o.f(boolC, "get(...)");
        boolean zBooleanValue = boolC.booleanValue();
        nj5.g gVar = value.f312048f;
        switch (gVar == null ? -1 : f.f247955a[gVar.ordinal()]) {
            case 1:
                byte b16 = (byte) value.f312049g;
                return zBooleanValue ? new yj5.e0(b16) : new yj5.d(b16);
            case 2:
                eVar = new yj5.e((char) value.f312049g);
                break;
            case 3:
                short s16 = (short) value.f312049g;
                return zBooleanValue ? new yj5.h0(s16) : new yj5.a0(s16);
            case 4:
                int i16 = (int) value.f312049g;
                return zBooleanValue ? new yj5.f0(i16) : new yj5.o(i16);
            case 5:
                long j16 = value.f312049g;
                return zBooleanValue ? new yj5.g0(j16) : new yj5.y(j16);
            case 6:
                eVar = new yj5.n(value.f312050h);
                break;
            case 7:
                eVar = new yj5.j(value.f312051i);
                break;
            case 8:
                eVar = new yj5.c(value.f312049g != 0);
                break;
            case 9:
                eVar = new yj5.b0(nameResolver.getString(value.f312052m));
                break;
            case 10:
                eVar = new yj5.x(t0.a(nameResolver, value.f312053n), value.f312057r);
                break;
            case 11:
                eVar = new yj5.k(t0.a(nameResolver, value.f312053n), t0.b(nameResolver, value.f312054o));
                break;
            case 12:
                nj5.k kVar = value.f312055p;
                kotlin.jvm.internal.o.f(kVar, "getAnnotation(...)");
                eVar = new yj5.a(a(kVar, nameResolver));
                break;
            case 13:
                List<nj5.h> list = value.f312056q;
                kotlin.jvm.internal.o.f(list, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                for (nj5.h hVar : list) {
                    kk5.z0 z0VarF = this.f247963a.h().f();
                    kotlin.jvm.internal.o.d(hVar);
                    arrayList.add(c(z0VarF, hVar, nameResolver));
                }
                return new yj5.d0(arrayList, expectedType);
            default:
                StringBuilder sb6 = new StringBuilder("Unsupported annotation argument type: ");
                sb6.append(value.f312048f);
                sb6.append(" (expected ");
                sb6.append(expectedType);
                sb6.append(')');
                throw new IllegalStateException(sb6.toString().toString());
        }
        return eVar;
    }
}
