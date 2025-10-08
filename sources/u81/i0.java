package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class i0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f371353a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f371354b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f371355c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(c1 c1Var, int i16, int i17) {
        super(c1Var);
        this.f371353a = c1Var;
        this.f371354b = i16;
        this.f371355c = i17;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("set AVTransportURI fail");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.VideoCast.VideoCastController", sb6.toString(), null);
        x xVar = new x(a.f371307m);
        xVar.f371436b = Integer.valueOf(this.f371355c);
        c1.a(this.f371353a, xVar);
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.VideoCast.VideoCastController", "playNew: setAvTransUrl success", null);
        c1 c1Var = this.f371353a;
        c1Var.f371320e.b().f360321e.f360333a = t21.j.Transitioning;
        c1Var.f371320e.b().c(new h0(c1Var, this.f371354b, this.f371355c));
    }
}
