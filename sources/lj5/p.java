package lj5;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class p implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f298462a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f298463b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f298464c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f298465d;

    public p(m0 m0Var, q qVar, ArrayList arrayList) {
        this.f298463b = m0Var;
        this.f298464c = qVar;
        this.f298465d = arrayList;
        this.f298462a = m0Var;
    }

    @Override // lj5.m0
    public void a() {
        this.f298463b.a();
        this.f298464c.f298466a.add(new yj5.a((ui5.c) ph5.n0.x0(this.f298465d)));
    }

    @Override // lj5.m0
    public void b(sj5.g gVar, Object obj) {
        this.f298462a.b(gVar, obj);
    }

    @Override // lj5.m0
    public void c(sj5.g gVar, sj5.b enumClassId, sj5.g enumEntryName) {
        kotlin.jvm.internal.o.g(enumClassId, "enumClassId");
        kotlin.jvm.internal.o.g(enumEntryName, "enumEntryName");
        this.f298462a.c(gVar, enumClassId, enumEntryName);
    }

    @Override // lj5.m0
    public n0 d(sj5.g gVar) {
        return this.f298462a.d(gVar);
    }

    @Override // lj5.m0
    public m0 e(sj5.g gVar, sj5.b classId) {
        kotlin.jvm.internal.o.g(classId, "classId");
        return this.f298462a.e(gVar, classId);
    }

    @Override // lj5.m0
    public void f(sj5.g gVar, yj5.f value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f298462a.f(gVar, value);
    }
}
