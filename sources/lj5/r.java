package lj5;

import java.util.ArrayList;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class r implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f298470a;

    public r(t tVar) {
        this.f298470a = tVar;
    }

    @Override // lj5.m0
    public void b(sj5.g gVar, Object obj) {
        g(gVar, t.u(this.f298470a, gVar, obj));
    }

    @Override // lj5.m0
    public void c(sj5.g gVar, sj5.b enumClassId, sj5.g enumEntryName) {
        kotlin.jvm.internal.o.g(enumClassId, "enumClassId");
        kotlin.jvm.internal.o.g(enumEntryName, "enumEntryName");
        g(gVar, new yj5.k(enumClassId, enumEntryName));
    }

    @Override // lj5.m0
    public n0 d(sj5.g gVar) {
        return new q(this.f298470a, gVar, this);
    }

    @Override // lj5.m0
    public m0 e(sj5.g gVar, sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        ArrayList arrayList = new ArrayList();
        return new o(this.f298470a.q(classId, x1.f364928a, arrayList), this, gVar, arrayList);
    }

    @Override // lj5.m0
    public void f(sj5.g gVar, yj5.f value) {
        kotlin.jvm.internal.o.g(value, "value");
        g(gVar, new yj5.x(value));
    }

    public abstract void g(sj5.g gVar, yj5.g gVar2);
}
