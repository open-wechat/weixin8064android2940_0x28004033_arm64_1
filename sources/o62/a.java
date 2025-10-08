package o62;

import bv4.n0;
import oh5.f0;
import yc2.p0;

/* loaded from: classes3.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f316801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yd2.c f316802e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, yd2.c cVar) {
        super(0);
        this.f316801d = dVar;
        this.f316802e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = u.f316865a;
        d dVar = this.f316801d;
        String str = dVar.f316817c;
        tb2.e eVarS0 = dVar.f316816b.S0();
        yd2.c cVar = this.f316802e;
        uVar.h(str, eVarS0, cVar);
        ((p0) n0.c(p0.class)).Mb(14, 1, cVar.a(), cVar.j());
        return f0.f319900a;
    }
}
