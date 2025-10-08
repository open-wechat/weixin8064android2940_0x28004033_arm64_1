package pw2;

import java.util.List;

/* loaded from: classes9.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f331281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f331282e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, List list) {
        super(0);
        this.f331281d = jVar;
        this.f331282e = list;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f331281d;
        int size = jVar.f331296g.size();
        jVar.f331296g.clear();
        jVar.notifyItemRangeRemoved(0, size);
        List data = this.f331282e;
        kotlin.jvm.internal.o.g(data, "data");
        ah0.v.V(new i(jVar, data));
        return oh5.f0.f319900a;
    }
}
