package y31;

import lb1.j2;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f429064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e65.b f429065e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(j2 j2Var, e65.b bVar) {
        super(0);
        this.f429064d = j2Var;
        this.f429065e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        j2 j2Var = this.f429064d;
        if (j2Var != null) {
            Long lValueOf = Long.valueOf(j2Var.f297174f);
            kotlin.jvm.internal.o.d(lValueOf);
            j2Var.f297174f = lValueOf.longValue() + 1;
        }
        this.f429065e.a("user cancel");
        return oh5.f0.f319900a;
    }
}
