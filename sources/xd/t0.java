package xd;

/* loaded from: classes8.dex */
public class t0 implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.f0 f422574d;

    /* renamed from: e */
    public final /* synthetic */ x0 f422575e;

    public t0(x0 x0Var, com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var) {
        this.f422575e = x0Var;
        this.f422574d = f0Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.SUSPEND != bVar || this.f422575e.f422592h == null) {
            return;
        }
        this.f422574d.j(new s0(this), true);
    }
}
