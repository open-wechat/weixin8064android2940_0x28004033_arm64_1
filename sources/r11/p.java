package r11;

/* loaded from: classes8.dex */
public class p extends n0 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f341436h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(f0 f0Var, long j16, Boolean bool) {
        super(j16, bool);
        this.f341436h = f0Var;
    }

    @Override // r11.n0
    public Object b() {
        gt4.a aVarD = this.f341436h.d();
        f0 f0Var = this.f341436h;
        x xVar = f0Var.f341396m;
        if (aVarD == xVar) {
            return Boolean.valueOf((xVar.f341419f & 1) > 0);
        }
        gt4.j jVar = f0Var.f255857e;
        if (jVar != null) {
            u uVar = u.NONE;
            if (jVar.hasMessages(23)) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
