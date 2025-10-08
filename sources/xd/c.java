package xd;

/* loaded from: classes8.dex */
public final class c implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.f0 f422523d;

    /* renamed from: e */
    public final /* synthetic */ g f422524e;

    public c(com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var, g gVar) {
        this.f422523d = f0Var;
        this.f422524e = gVar;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.SUSPEND == bVar) {
            this.f422523d.j(new b(this.f422524e), true);
        }
    }
}
