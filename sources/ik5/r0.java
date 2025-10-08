package ik5;

import gk5.j1;
import gk5.t0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.d3;
import nj5.l1;
import nj5.r1;
import nj5.s1;
import ti5.b2;
import ti5.x1;

/* loaded from: classes14.dex */
public final class r0 extends wi5.f {

    /* renamed from: q */
    public final gk5.t f270760q;

    /* renamed from: r */
    public final s1 f270761r;

    /* renamed from: s */
    public final a f270762s;

    /* JADX WARN: Illegal instructions before constructor call */
    public r0(gk5.t c16, s1 proto, int i16) {
        d3 d3Var;
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(proto, "proto");
        gk5.q qVar = c16.f248040a;
        jk5.c0 c0Var = qVar.f248008a;
        ti5.m mVar = c16.f248042c;
        int i17 = ui5.k.Z0;
        ui5.k kVar = ui5.i.f373303a;
        sj5.g gVarB = t0.b(c16.f248041b, proto.f312304h);
        r1 r1Var = proto.f312306m;
        kotlin.jvm.internal.o.f(r1Var, "getVariance(...)");
        int iOrdinal = r1Var.ordinal();
        if (iOrdinal == 0) {
            d3Var = d3.f291135g;
        } else if (iOrdinal == 1) {
            d3Var = d3.f291136h;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            d3Var = d3.f291134f;
        }
        super(c0Var, mVar, kVar, gVarB, d3Var, proto.f312305i, i16, x1.f364928a, b2.f364852a);
        this.f270760q = c16;
        this.f270761r = proto;
        this.f270762s = new a(qVar.f248008a, new q0(this));
    }

    @Override // ui5.b, ui5.a
    public ui5.k getAnnotations() {
        return this.f270762s;
    }

    @Override // wi5.q
    public List u0() {
        gk5.t tVar = this.f270760q;
        pj5.k typeTable = tVar.f248043d;
        s1 s1Var = this.f270761r;
        kotlin.jvm.internal.o.g(s1Var, "<this>");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        List list = s1Var.f312307n;
        if (!(!list.isEmpty())) {
            list = null;
        }
        if (list == null) {
            List<Integer> list2 = s1Var.f312308o;
            kotlin.jvm.internal.o.f(list2, "getUpperBoundIdList(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
            for (Integer num : list2) {
                kotlin.jvm.internal.o.d(num);
                arrayList.add(typeTable.a(num.intValue()));
            }
            list = arrayList;
        }
        if (list.isEmpty()) {
            return ph5.b0.c(ak5.f.e(this).n());
        }
        j1 j1Var = tVar.f248047h;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(j1Var.g((l1) it.next()));
        }
        return arrayList2;
    }
}
