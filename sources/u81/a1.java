package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a1 extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f371310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f371311b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var, di5.l lVar) {
        super(c1Var);
        this.f371310a = c1Var;
        this.f371311b = lVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("stop fail");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.VideoCast.VideoCastController", sb6.toString(), null);
        this.f371311b.invoke(Boolean.FALSE);
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.VideoCast.VideoCastController", "stop success", null);
        c1 c1Var = this.f371310a;
        c1Var.f371320e.b().f360321e.f360333a = t21.j.Stopped;
        k1 k1Var = c1Var.f371320e;
        k1Var.b().h();
        k1Var.b().i();
        k1Var.b().f360324h = null;
        c1Var.f371329n.d();
        this.f371311b.invoke(Boolean.TRUE);
    }
}
