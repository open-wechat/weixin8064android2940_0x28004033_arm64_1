package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class j0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f371358a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f371359b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f371360c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(c1 c1Var, int i16, int i17) {
        super(c1Var);
        this.f371358a = c1Var;
        this.f371359b = i16;
        this.f371360c = i17;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("stop fail before play new");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.VideoCast.VideoCastController", sb6.toString(), null);
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.VideoCast.VideoCastController", "playNew: stop success", null);
        c1 c1Var = this.f371358a;
        c1Var.f371320e.b().f360321e.f360333a = t21.j.Stopped;
        c1Var.f371320e.b().d(c1Var.f371318c.f362329e, new i0(c1Var, this.f371359b, this.f371360c));
    }
}
