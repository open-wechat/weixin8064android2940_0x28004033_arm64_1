package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class h0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f371345a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f371346b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f371347c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(c1 c1Var, int i16, int i17) {
        super(c1Var);
        this.f371345a = c1Var;
        this.f371346b = i16;
        this.f371347c = i17;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("play new fail");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.VideoCast.VideoCastController", sb6.toString(), null);
        x xVar = new x(a.f371307m);
        xVar.f371436b = Integer.valueOf(this.f371347c);
        c1.a(this.f371345a, xVar);
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.VideoCast.VideoCastController", "play new success", null);
        c1 c1Var = this.f371345a;
        c1Var.f371320e.b().f360324h = c1Var.f371328m;
        k1 k1Var = c1Var.f371320e;
        k1Var.b().f360321e.f360333a = t21.j.Playing;
        k1Var.b().f();
        k1Var.b().g();
        int i16 = this.f371346b;
        if (i16 <= 0) {
            return;
        }
        c1Var.f371327l = new k0(c1Var, i16);
    }
}
