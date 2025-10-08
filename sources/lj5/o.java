package lj5;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class o implements m0 {

    /* renamed from: a */
    public final /* synthetic */ m0 f298457a;

    /* renamed from: b */
    public final /* synthetic */ m0 f298458b;

    /* renamed from: c */
    public final /* synthetic */ r f298459c;

    /* renamed from: d */
    public final /* synthetic */ sj5.g f298460d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f298461e;

    public o(m0 m0Var, r rVar, sj5.g gVar, ArrayList arrayList) {
        this.f298458b = m0Var;
        this.f298459c = rVar;
        this.f298460d = gVar;
        this.f298461e = arrayList;
        this.f298457a = m0Var;
    }

    @Override // lj5.m0
    public void a() {
        this.f298458b.a();
        this.f298459c.g(this.f298460d, new yj5.a((ui5.c) ph5.n0.x0(this.f298461e)));
    }

    @Override // lj5.m0
    public void b(sj5.g gVar, Object obj) {
        this.f298457a.b(gVar, obj);
    }

    @Override // lj5.m0
    public void c(sj5.g gVar, sj5.b enumClassId, sj5.g enumEntryName) {
        kotlin.jvm.internal.o.g(enumClassId, "enumClassId");
        kotlin.jvm.internal.o.g(enumEntryName, "enumEntryName");
        this.f298457a.c(gVar, enumClassId, enumEntryName);
    }

    @Override // lj5.m0
    public n0 d(sj5.g gVar) {
        return this.f298457a.d(gVar);
    }

    @Override // lj5.m0
    public m0 e(sj5.g gVar, sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        return this.f298457a.e(gVar, classId);
    }

    @Override // lj5.m0
    public void f(sj5.g gVar, yj5.f value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f298457a.f(gVar, value);
    }
}
