package fh1;

import java.util.List;

/* loaded from: classes12.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f229241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f229242e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(List list, di5.p pVar) {
        super(1);
        this.f229241d = list;
        this.f229242e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1.u0 LazyColumn = (a1.u0) obj;
        kotlin.jvm.internal.o.g(LazyColumn, "$this$LazyColumn");
        a0 a0Var = a0.f229233d;
        List list = this.f229241d;
        ((a1.y0) LazyColumn).b(list.size(), null, new b0(a0Var, list), q1.i.c(-632812321, true, new c0(list, this.f229242e)));
        return oh5.f0.f319900a;
    }
}
