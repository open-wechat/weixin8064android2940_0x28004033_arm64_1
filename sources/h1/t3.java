package h1;

/* loaded from: classes12.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f257710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f257711e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(boolean z16, String str) {
        super(1);
        this.f257710d = z16;
        this.f257711e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        if (this.f257710d) {
            ki5.v[] vVarArr = u2.l0.f369072a;
            String description = this.f257711e;
            kotlin.jvm.internal.o.g(description, "description");
            ((u2.k) semantics).g(u2.h0.f369045y, description);
        }
        return oh5.f0.f319900a;
    }
}
