package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class g0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f371341a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f371342b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f371343c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(c1 c1Var, int i16, int i17) {
        super(c1Var);
        this.f371341a = c1Var;
        this.f371342b = i16;
        this.f371343c = i17;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        m2.e("MicroMsg.VideoCast.VideoCastController", "play fail", null);
        x xVar = new x(a.f371307m);
        xVar.f371436b = Integer.valueOf(this.f371343c);
        c1.a(this.f371341a, xVar);
    }

    @Override // v21.a
    public void b(w21.e response) {
        kotlin.jvm.internal.o.g(response, "response");
        c1 c1Var = this.f371341a;
        m2.j("MicroMsg.VideoCast.VideoCastController", "play success, url = [%s]", c1Var.f371318c.f362329e);
        int i16 = this.f371342b;
        if (i16 <= 0) {
            return;
        }
        c1Var.f371327l = new k0(c1Var, i16);
    }
}
