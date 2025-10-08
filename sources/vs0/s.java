package vs0;

import j1.u2;

/* loaded from: classes6.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f385851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f385852e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f385853f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(di5.l lVar, u2 u2Var, u2 u2Var2) {
        super(1);
        this.f385851d = lVar;
        this.f385852e = u2Var;
        this.f385853f = u2Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String templateId = (String) obj;
        kotlin.jvm.internal.o.g(templateId, "templateId");
        a aVar = a.f385693n;
        int i16 = k1.f385814a;
        u2 u2Var = this.f385852e;
        u2Var.setValue(aVar);
        this.f385853f.setValue(Boolean.TRUE);
        this.f385851d.invoke((a) u2Var.getValue());
        return oh5.f0.f319900a;
    }
}
