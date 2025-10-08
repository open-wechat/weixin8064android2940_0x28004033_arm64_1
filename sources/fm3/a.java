package fm3;

import c8.h0;
import oh5.f0;

/* loaded from: classes15.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f231797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cm3.c f231798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(j jVar, cm3.c cVar) {
        super(0);
        this.f231797d = jVar;
        this.f231798e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f231797d;
        h0 h0Var = new h0(jVar.f231818c, jVar.f231819d, new c8.c(new h9.o(true, 65536), 15000, 30000, 2500L, 5000L));
        jVar.f231821f = h0Var;
        h0Var.i(this.f231798e.f25263b);
        return f0.f319900a;
    }
}
