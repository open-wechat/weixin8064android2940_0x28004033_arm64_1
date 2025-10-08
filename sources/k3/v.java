package k3;

import q2.y1;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f285923d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y1 y1Var) {
        super(2);
        this.f285923d = y1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q2.w set = (q2.w) obj;
        h5.f it = (h5.f) obj2;
        kotlin.jvm.internal.o.g(set, "$this$set");
        kotlin.jvm.internal.o.g(it, "it");
        Object obj3 = this.f285923d.f332523a;
        kotlin.jvm.internal.o.d(obj3);
        ((h0) obj3).setSavedStateRegistryOwner(it);
        return oh5.f0.f319900a;
    }
}
