package az0;

import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import yo.u0;

/* loaded from: classes10.dex */
public final class c extends x {

    /* renamed from: f, reason: collision with root package name */
    public bz0.c f10388f;

    /* renamed from: g, reason: collision with root package name */
    public q2 f10389g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10390h;

    /* renamed from: i, reason: collision with root package name */
    public u0 f10391i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(zy0.a pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    @Override // az0.x
    public String c() {
        return "MicroMsg.LivePhotoLocalSourcePc";
    }

    @Override // az0.x
    public void d(bz0.a config) {
        kotlin.jvm.internal.o.g(config, "config");
        super.d(config);
        bz0.c cVar = config.f18680b;
        this.f10388f = cVar;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("sourceConfig");
            throw null;
        }
        this.f10390h = cVar.f18682b;
        StringBuilder sb6 = new StringBuilder("isParsed: ");
        bz0.c cVar2 = this.f10388f;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("sourceConfig");
            throw null;
        }
        sb6.append(cVar2.f18682b);
        sb6.append(" mediaId: ");
        bz0.c cVar3 = this.f10388f;
        if (cVar3 == null) {
            kotlin.jvm.internal.o.o("sourceConfig");
            throw null;
        }
        sb6.append(cVar3.f18684d);
        f(sb6.toString());
    }

    @Override // az0.x
    public void j() {
        q2 q2Var = this.f10389g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        super.j();
    }
}
