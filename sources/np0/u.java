package np0;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f313218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f313219e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(kotlinx.coroutines.x0 x0Var, ArrayList arrayList) {
        super(1);
        this.f313218d = x0Var;
        this.f313219e = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pq0.q vm6 = (pq0.q) obj;
        kotlin.jvm.internal.o.g(vm6, "vm");
        if (!(!(vm6.f329844s.length == 0))) {
            this.f313219e.add(kotlinx.coroutines.l.b(this.f313218d, null, null, new t(vm6, null), 3, null));
        }
        return oh5.f0.f319900a;
    }
}
