package k72;

import od2.x4;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f286880d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f286881e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f286882f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x4 x4Var, kotlin.jvm.internal.f0 f0Var, di5.a aVar) {
        super(2);
        this.f286880d = x4Var;
        this.f286881e = f0Var;
        this.f286882f = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        this.f286880d.f318692k = (this.f286881e.f292775d + ((int) ((((Number) obj2).longValue() / ((Number) obj).longValue()) * 100))) / 2;
        ah0.v.V(new r(this.f286882f));
        return oh5.f0.f319900a;
    }
}
