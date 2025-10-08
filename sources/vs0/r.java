package vs0;

import j1.u2;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f385845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f385846e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f385847f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(di5.l lVar, u2 u2Var, u2 u2Var2) {
        super(0);
        this.f385845d = lVar;
        this.f385846e = u2Var;
        this.f385847f = u2Var2;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = a.f385691i;
        int i16 = k1.f385814a;
        u2 u2Var = this.f385846e;
        u2Var.setValue(aVar);
        this.f385847f.setValue(Boolean.TRUE);
        this.f385845d.invoke((a) u2Var.getValue());
        return oh5.f0.f319900a;
    }
}
