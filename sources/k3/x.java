package k3;

import q2.y1;

/* loaded from: classes12.dex */
public final class x extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f285925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y1 y1Var) {
        super(2);
        this.f285925d = y1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int i16;
        q2.w set = (q2.w) obj;
        i3.s it = (i3.s) obj2;
        kotlin.jvm.internal.o.g(set, "$this$set");
        kotlin.jvm.internal.o.g(it, "it");
        Object obj3 = this.f285925d.f332523a;
        kotlin.jvm.internal.o.d(obj3);
        h0 h0Var = (h0) obj3;
        int iOrdinal = it.ordinal();
        if (iOrdinal != 0) {
            i16 = 1;
            if (iOrdinal != 1) {
                throw new oh5.j();
            }
        } else {
            i16 = 0;
        }
        h0Var.setLayoutDirection(i16);
        return oh5.f0.f319900a;
    }
}
