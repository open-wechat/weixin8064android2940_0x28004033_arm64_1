package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class f0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f371338a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f371339b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(c1 c1Var, di5.l lVar) {
        super(c1Var);
        this.f371338a = c1Var;
        this.f371339b = lVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("pause fail");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.VideoCast.VideoCastController", sb6.toString(), null);
        this.f371339b.invoke(Boolean.FALSE);
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        m2.j("MicroMsg.VideoCast.VideoCastController", "pause success", null);
        this.f371338a.f371320e.b().f360321e.f360333a = t21.j.Paused;
        this.f371339b.invoke(Boolean.TRUE);
    }
}
