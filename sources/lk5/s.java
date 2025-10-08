package lk5;

import java.util.Collection;
import java.util.List;
import kk5.l2;
import kk5.o0;
import ph5.p0;
import ti5.e2;

/* loaded from: classes14.dex */
public final class s implements xj5.b {

    /* renamed from: a, reason: collision with root package name */
    public final l2 f298632a;

    /* renamed from: b, reason: collision with root package name */
    public di5.a f298633b;

    /* renamed from: c, reason: collision with root package name */
    public final s f298634c;

    /* renamed from: d, reason: collision with root package name */
    public final e2 f298635d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f298636e;

    public s(l2 projection, di5.a aVar, s sVar, e2 e2Var) {
        kotlin.jvm.internal.o.g(projection, "projection");
        this.f298632a = projection;
        this.f298633b = aVar;
        this.f298634c = sVar;
        this.f298635d = e2Var;
        this.f298636e = oh5.h.b(oh5.i.f319904e, new p(this));
    }

    @Override // kk5.c2
    public Collection a() {
        List list = (List) this.f298636e.getValue();
        return list == null ? p0.f327427d : list;
    }

    public s b(l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        l2 l2VarC = this.f298632a.c(kotlinTypeRefiner);
        kotlin.jvm.internal.o.f(l2VarC, "refine(...)");
        r rVar = this.f298633b != null ? new r(this, kotlinTypeRefiner) : null;
        s sVar = this.f298634c;
        if (sVar == null) {
            sVar = this;
        }
        return new s(l2VarC, rVar, sVar, this.f298635d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(s.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        s sVar = (s) obj;
        s sVar2 = this.f298634c;
        if (sVar2 == null) {
            sVar2 = this;
        }
        s sVar3 = sVar.f298634c;
        if (sVar3 != null) {
            sVar = sVar3;
        }
        return sVar2 == sVar;
    }

    @Override // kk5.c2
    public List getParameters() {
        return p0.f327427d;
    }

    @Override // xj5.b
    public l2 getProjection() {
        return this.f298632a;
    }

    @Override // kk5.c2
    public qi5.o h() {
        o0 type = this.f298632a.getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        return ok5.c.e(type);
    }

    public int hashCode() {
        s sVar = this.f298634c;
        return sVar != null ? sVar.hashCode() : super.hashCode();
    }

    @Override // kk5.c2
    public ti5.j i() {
        return null;
    }

    @Override // kk5.c2
    public boolean j() {
        return false;
    }

    public String toString() {
        return "CapturedType(" + this.f298632a + ')';
    }

    public /* synthetic */ s(l2 l2Var, di5.a aVar, s sVar, e2 e2Var, int i16, kotlin.jvm.internal.i iVar) {
        this(l2Var, (i16 & 2) != 0 ? null : aVar, (i16 & 4) != 0 ? null : sVar, (i16 & 8) != 0 ? null : e2Var);
    }
}
