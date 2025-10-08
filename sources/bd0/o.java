package bd0;

/* loaded from: classes11.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f14359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f14360e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q1 q1Var, di5.l lVar) {
        super(1);
        this.f14359d = q1Var;
        this.f14360e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z0 it = (z0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        q1 q1Var = this.f14359d;
        sb6.append(q1Var.f14412a);
        sb6.append('/');
        sb6.append(q1Var.f14414c);
        it.f14457e = sb6.toString();
        di5.l lVar = this.f14360e;
        if (lVar != null) {
            lVar.invoke(it);
        }
        r.f14420a.h(it);
        return oh5.f0.f319900a;
    }
}
