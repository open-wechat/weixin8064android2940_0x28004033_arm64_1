package ls0;

import java.util.List;

/* loaded from: classes15.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f299781e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(f2 f2Var, List list) {
        super(1);
        this.f299780d = f2Var;
        this.f299781e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.p it = (di5.p) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f299780d.f299567e.q(this.f299781e, null, new k1(it));
        return oh5.f0.f319900a;
    }
}
