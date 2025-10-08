package k72;

import od2.x4;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f286884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f286885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f286886f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(kotlin.jvm.internal.f0 f0Var, x4 x4Var, di5.a aVar) {
        super(2);
        this.f286884d = f0Var;
        this.f286885e = x4Var;
        this.f286886f = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iLongValue = (int) ((((Number) obj2).longValue() / ((Number) obj).longValue()) * 100);
        this.f286884d.f292775d = iLongValue;
        this.f286885e.f318692k = iLongValue / 2;
        ah0.v.V(new t(this.f286886f));
        return oh5.f0.f319900a;
    }
}
