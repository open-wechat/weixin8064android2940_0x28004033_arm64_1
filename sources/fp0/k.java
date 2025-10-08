package fp0;

import oh5.f0;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f232540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(u uVar) {
        super(2);
        this.f232540d = uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        gp0.k filter = (gp0.k) obj2;
        kotlin.jvm.internal.o.g(filter, "filter");
        u.L(this.f232540d, iIntValue, filter);
        return f0.f319900a;
    }
}
