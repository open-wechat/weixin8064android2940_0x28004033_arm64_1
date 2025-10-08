package lj5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ti5.x1;
import wi5.t1;

/* loaded from: classes14.dex */
public final class q implements n0 {

    /* renamed from: a */
    public final ArrayList f298466a = new ArrayList();

    /* renamed from: b */
    public final /* synthetic */ t f298467b;

    /* renamed from: c */
    public final /* synthetic */ sj5.g f298468c;

    /* renamed from: d */
    public final /* synthetic */ r f298469d;

    public q(t tVar, sj5.g gVar, r rVar) {
        this.f298467b = tVar;
        this.f298468c = gVar;
        this.f298469d = rVar;
    }

    @Override // lj5.n0
    public void a() {
        ArrayList elements = this.f298466a;
        s sVar = (s) this.f298469d;
        sVar.getClass();
        kotlin.jvm.internal.o.g(elements, "elements");
        sj5.g gVar = this.f298468c;
        if (gVar == null) {
            return;
        }
        ti5.q qVarB = dj5.c.b(gVar, sVar.f298474d);
        if (qVarB != null) {
            HashMap map = sVar.f298472b;
            List listB = tk5.a.b(elements);
            kk5.o0 type = ((t1) qVarB).getType();
            kotlin.jvm.internal.o.f(type, "getType(...)");
            map.put(gVar, new yj5.d0(listB, type));
            return;
        }
        if (sVar.f298473c.p(sVar.f298475e) && kotlin.jvm.internal.o.b(gVar.h(), "value")) {
            ArrayList arrayList = new ArrayList();
            Iterator it = elements.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof yj5.a) {
                    arrayList.add(next);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                sVar.f298476f.add((ui5.c) ((yj5.a) it5.next()).f437457a);
            }
        }
    }

    @Override // lj5.n0
    public void b(sj5.b enumClassId, sj5.g enumEntryName) {
        kotlin.jvm.internal.o.g(enumClassId, "enumClassId");
        kotlin.jvm.internal.o.g(enumEntryName, "enumEntryName");
        this.f298466a.add(new yj5.k(enumClassId, enumEntryName));
    }

    @Override // lj5.n0
    public void c(Object obj) {
        this.f298466a.add(t.u(this.f298467b, this.f298468c, obj));
    }

    @Override // lj5.n0
    public m0 d(sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        ArrayList arrayList = new ArrayList();
        return new p(this.f298467b.q(classId, x1.f364928a, arrayList), this, arrayList);
    }

    @Override // lj5.n0
    public void e(yj5.f value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f298466a.add(new yj5.x(value));
    }
}
