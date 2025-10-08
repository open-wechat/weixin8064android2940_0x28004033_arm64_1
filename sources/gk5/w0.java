package gk5;

import ti5.x1;

/* loaded from: classes14.dex */
public final class w0 extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final sj5.c f248060d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(sj5.c fqName, pj5.g nameResolver, pj5.k typeTable, x1 x1Var) {
        super(nameResolver, typeTable, x1Var, null);
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(typeTable, "typeTable");
        this.f248060d = fqName;
    }

    @Override // gk5.x0
    public sj5.c a() {
        return this.f248060d;
    }
}
