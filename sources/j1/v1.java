package j1;

import java.util.HashSet;

/* loaded from: classes7.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w1 f275820d;

    /* renamed from: e */
    public final /* synthetic */ HashSet f275821e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(w1 w1Var, HashSet hashSet) {
        super(1);
        this.f275820d = w1Var;
        this.f275821e = hashSet;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it == this.f275820d) {
            throw new IllegalStateException("A derived state calculation cannot read itself".toString());
        }
        if (it instanceof t1.z0) {
            this.f275821e.add(it);
        }
        return oh5.f0.f319900a;
    }
}
