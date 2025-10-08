package gj5;

import java.util.Collection;
import java.util.Set;

/* loaded from: classes14.dex */
public final class l1 extends tk5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ti5.g f247651a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f247652b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f247653c;

    public l1(ti5.g gVar, Set set, di5.l lVar) {
        this.f247651a = gVar;
        this.f247652b = set;
        this.f247653c = lVar;
    }

    @Override // tk5.e
    public /* bridge */ /* synthetic */ Object a() {
        return oh5.f0.f319900a;
    }

    @Override // tk5.e
    public boolean b(Object obj) {
        ti5.g current = (ti5.g) obj;
        kotlin.jvm.internal.o.g(current, "current");
        if (current == this.f247651a) {
            return true;
        }
        dk5.s sVarM0 = current.m0();
        kotlin.jvm.internal.o.f(sVarM0, "getStaticScope(...)");
        if (!(sVarM0 instanceof n1)) {
            return true;
        }
        this.f247652b.addAll((Collection) this.f247653c.invoke(sVarM0));
        return false;
    }
}
