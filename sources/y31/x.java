package y31;

import lb1.j2;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f429062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e65.b f429063e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(j2 j2Var, e65.b bVar) {
        super(0);
        this.f429062d = j2Var;
        this.f429063e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        j2 j2Var = this.f429062d;
        if (j2Var != null) {
            Long lValueOf = Long.valueOf(j2Var.f297173e);
            kotlin.jvm.internal.o.d(lValueOf);
            j2Var.f297173e = lValueOf.longValue() + 1;
        }
        this.f429063e.a("user deny");
        return oh5.f0.f319900a;
    }
}
