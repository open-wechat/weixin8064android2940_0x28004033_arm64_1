package et1;

import gf5.d6;
import gf5.e6;

/* loaded from: classes12.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f223814d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(b0 b0Var) {
        super(2);
        this.f223814d = b0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e6 type = (e6) obj;
        d6 info = (d6) obj2;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(info, "info");
        this.f223814d.S0(type, info);
        return oh5.f0.f319900a;
    }
}
