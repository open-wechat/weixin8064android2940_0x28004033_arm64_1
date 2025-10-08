package ik5;

import gk5.b1;
import gk5.j1;
import gk5.t0;
import gk5.z0;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import nj5.h2;
import nj5.l1;
import nj5.o1;

/* loaded from: classes14.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f270708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var) {
        super(1);
        this.f270708d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        gk5.t tVar;
        l1 l1VarA;
        l1 l1VarA2;
        sj5.g it = (sj5.g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i0 i0Var = this.f270708d;
        byte[] bArr = (byte[]) ((LinkedHashMap) i0Var.f270719c).get(it);
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            l0 l0Var = i0Var.f270725i;
            o1 o1Var = (o1) ((uj5.d) o1.f312245v).c(byteArrayInputStream, l0Var.f270735b.f248040a.f248023p);
            if (o1Var != null) {
                gk5.s0 s0Var = l0Var.f270735b.f248048i;
                s0Var.getClass();
                List list = o1Var.f312255q;
                kotlin.jvm.internal.o.f(list, "getAnnotationList(...)");
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it5 = list.iterator();
                while (true) {
                    boolean zHasNext = it5.hasNext();
                    tVar = s0Var.f248038a;
                    if (!zHasNext) {
                        break;
                    }
                    nj5.k kVar = (nj5.k) it5.next();
                    kotlin.jvm.internal.o.d(kVar);
                    arrayList.add(s0Var.f248039b.a(kVar, tVar.f248041b));
                }
                p0 p0Var = new p0(tVar.f248040a.f248008a, tVar.f248042c, arrayList.isEmpty() ? ui5.i.f373303a : new ui5.l(arrayList), t0.b(tVar.f248041b, o1Var.f312249h), b1.a(z0.f248074a, (h2) pj5.f.f327807d.c(o1Var.f312248g)), o1Var, tVar.f248041b, tVar.f248043d, tVar.f248044e, tVar.f248046g);
                gk5.t tVar2 = s0Var.f248038a;
                List list2 = o1Var.f312250i;
                kotlin.jvm.internal.o.f(list2, "getTypeParameterList(...)");
                j1 j1Var = gk5.t.b(tVar2, p0Var, list2, null, null, null, null, 60, null).f248047h;
                List listB = j1Var.b();
                pj5.k typeTable = tVar.f248043d;
                kotlin.jvm.internal.o.g(typeTable, "typeTable");
                int i16 = o1Var.f312247f;
                if ((i16 & 4) == 4) {
                    l1VarA = o1Var.f312251m;
                    kotlin.jvm.internal.o.f(l1VarA, "getUnderlyingType(...)");
                } else {
                    if (!((i16 & 8) == 8)) {
                        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias".toString());
                    }
                    l1VarA = typeTable.a(o1Var.f312252n);
                }
                kk5.z0 z0VarD = j1Var.d(l1VarA, false);
                int i17 = o1Var.f312247f;
                if ((i17 & 16) == 16) {
                    l1VarA2 = o1Var.f312253o;
                    kotlin.jvm.internal.o.f(l1VarA2, "getExpandedType(...)");
                } else {
                    if (!((i17 & 32) == 32)) {
                        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias".toString());
                    }
                    l1VarA2 = typeTable.a(o1Var.f312254p);
                }
                p0Var.w0(listB, z0VarD, j1Var.d(l1VarA2, false));
                return p0Var;
            }
        }
        return null;
    }
}
